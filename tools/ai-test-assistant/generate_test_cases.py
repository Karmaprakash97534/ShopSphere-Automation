#!/usr/bin/env python3
"""Generate reviewable QA test cases with an OpenAI-compatible local or hosted model.

No third-party Python packages are required. The tool never executes generated tests.
"""
from __future__ import annotations

import argparse
import json
import os
import re
import sys
import urllib.error
import urllib.request
from pathlib import Path
from typing import Any

DEFAULT_BASE_URL = "http://localhost:11434/v1"
DEFAULT_MODEL = "llama3.2"


def build_payload(requirement: str, model: str) -> dict[str, Any]:
    prompt = (
        "Act as a senior QA engineer. Create practical test cases for the requirement below. "
        "Return ONLY valid JSON with this shape: "
        '{"feature":"...","assumptions":["..."],"test_cases":['
        '{"id":"TC-001","title":"...","type":"Positive|Negative|Boundary|Security|Usability",'
        '"priority":"High|Medium|Low","preconditions":["..."],'
        '"steps":["..."],"expected_result":"..."}]}. '
        "Include positive, negative, boundary and relevant security cases. "
        "Do not invent product behavior; list uncertainty under assumptions. "
        "Use concise, independently executable steps.\n\nRequirement:\n"
        + requirement
    )
    return {
        "model": model,
        "temperature": 0.2,
        "messages": [
            {"role": "system", "content": "You produce precise, structured software QA test designs."},
            {"role": "user", "content": prompt},
        ],
    }


def extract_json(content: str) -> dict[str, Any]:
    text = content.strip()
    if text.startswith("```"):
        lines = text.splitlines()
        if lines and lines[0].strip().lower() in ("```", "```json"):
            lines = lines[1:]
        if lines and lines[-1].strip() == "```":
            lines = lines[:-1]
        text = "\n".join(lines).strip()
    start, end = text.find("{"), text.rfind("}")
    if start < 0 or end <= start:
        raise ValueError("The model response did not contain a JSON object.")
    data = json.loads(text[start : end + 1])
    if not isinstance(data, dict) or not isinstance(data.get("test_cases"), list):
        raise ValueError("JSON must contain a test_cases array.")
    for index, case in enumerate(data["test_cases"], start=1):
        if not isinstance(case, dict):
            raise ValueError(f"Test case {index} must be a JSON object.")
        for field in ("title", "steps", "expected_result"):
            if not case.get(field):
                raise ValueError(f"Test case {index} is missing required field: {field}.")
    return data


def render_markdown(data: dict[str, Any]) -> str:
    lines = ["# AI-Generated QA Test Cases", "", f"**Feature:** {data.get('feature', 'Not specified')}", ""]
    assumptions = data.get("assumptions", [])
    if assumptions:
        lines += ["## Assumptions"] + [f"- {item}" for item in assumptions] + [""]
    lines += ["## Test cases", ""]
    for case in data["test_cases"]:
        lines += [
            f"### {case.get('id', 'TC')} — {case['title']}",
            f"- **Type:** {case.get('type', 'Not specified')}",
            f"- **Priority:** {case.get('priority', 'Not specified')}",
        ]
        if case.get("preconditions"):
            lines += ["- **Preconditions:**"] + [f"  - {item}" for item in case["preconditions"]]
        lines += ["- **Steps:**"] + [f"  {number}. {step}" for number, step in enumerate(case["steps"], 1)]
        lines += [f"- **Expected result:** {case['expected_result']}", ""]
    lines += ["---", "*Draft generated with AI. Review requirements, data, and expected results before execution.*", ""]
    return "\n".join(lines)


def call_model(requirement: str, base_url: str, model: str, api_key: str, timeout: int) -> dict[str, Any]:
    url = base_url.rstrip("/") + "/chat/completions"
    body = json.dumps(build_payload(requirement, model)).encode("utf-8")
    headers = {"Content-Type": "application/json"}
    if api_key:
        headers["Authorization"] = f"Bearer {api_key}"
    request = urllib.request.Request(url, data=body, headers=headers, method="POST")
    try:
        with urllib.request.urlopen(request, timeout=timeout) as response:
            payload = json.loads(response.read().decode("utf-8"))
    except urllib.error.HTTPError as exc:
        detail = exc.read().decode("utf-8", errors="replace")[:1000]
        raise RuntimeError(f"AI endpoint returned HTTP {exc.code}: {detail}") from exc
    except urllib.error.URLError as exc:
        raise RuntimeError(f"Could not reach AI endpoint {url}: {exc.reason}") from exc
    try:
        content = payload["choices"][0]["message"]["content"]
    except (KeyError, IndexError, TypeError) as exc:
        raise RuntimeError("AI endpoint response did not contain choices[0].message.content.") from exc
    return extract_json(content)


def main() -> int:
    parser = argparse.ArgumentParser(description="Generate QA test cases from a requirement using an AI model.")
    source = parser.add_mutually_exclusive_group(required=True)
    source.add_argument("--requirement", help="Requirement text in quotes.")
    source.add_argument("--input-file", type=Path, help="UTF-8 text file containing the requirement.")
    parser.add_argument("--output", type=Path, default=Path("test-cases/generated-test-cases.md"))
    parser.add_argument("--base-url", default=os.getenv("AI_BASE_URL", DEFAULT_BASE_URL))
    parser.add_argument("--model", default=os.getenv("AI_MODEL", DEFAULT_MODEL))
    parser.add_argument("--timeout", type=int, default=90)
    args = parser.parse_args()

    requirement = args.requirement if args.requirement is not None else args.input_file.read_text(encoding="utf-8")
    if not requirement.strip():
        parser.error("Requirement must not be empty.")
    api_key = os.getenv("AI_API_KEY", "")
    try:
        data = call_model(requirement.strip(), args.base_url, args.model, api_key, args.timeout)
        args.output.parent.mkdir(parents=True, exist_ok=True)
        args.output.write_text(render_markdown(data), encoding="utf-8")
    except (OSError, ValueError, RuntimeError, json.JSONDecodeError) as exc:
        print(f"ERROR: {exc}", file=sys.stderr)
        return 1
    print(f"Generated {len(data['test_cases'])} test cases: {args.output}")
    print("Review the draft before using it; AI output can be incomplete or incorrect.")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
