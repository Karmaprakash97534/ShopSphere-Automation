# ShopSphere AI Test Case Assistant

A review-first AI helper that turns written requirements into test cases and analyzes failed Playwright results. It uses Python's standard library only.

## Features

- Generates positive, negative, boundary, and relevant security test ideas from requirements.
- Parses Playwright JSON reports and lists failed, timed-out, and interrupted test results.
- Optionally asks a local Ollama model for likely causes and debugging steps.
- Produces Markdown reports for human review.
- Does **not** execute tests, change application code, or access credentials.

## Requirements

- Python 3.10+
- For AI features, an OpenAI-compatible model endpoint. The default is local Ollama at `http://localhost:11434/v1` with model `llama3.2`.

For Ollama:

```bash
ollama pull llama3.2
ollama serve
```

## Generate test cases

From the repository root:

```bash
python tools/ai-test-assistant/generate_test_cases.py --requirement "A registered customer can log in using email and password."
```

## Analyze Playwright failures

Configure Playwright to emit JSON:

```bash
npx playwright test --reporter=json > playwright-report.json
```

Run AI-assisted analysis:

```bash
python tools/ai-test-assistant/analyze_playwright_failures.py --report playwright-report.json
```

Create a deterministic report without contacting an AI endpoint:

```bash
python tools/ai-test-assistant/analyze_playwright_failures.py --report playwright-report.json --no-ai
```

Default output: `test-results/playwright-failure-analysis.md`.

## Configuration

Environment variables:

| Variable | Default | Purpose |
|---|---|---|
| `AI_BASE_URL` | `http://localhost:11434/v1` | OpenAI-compatible API base URL |
| `AI_MODEL` | `llama3.2` | Model name served by the endpoint |
| `AI_API_KEY` | empty | Optional key for hosted endpoints |

PowerShell:

```powershell
$env:AI_BASE_URL = "http://localhost:11434/v1"
$env:AI_MODEL = "llama3.2"
```

## Run unit tests

```bash
python -m unittest discover -s tools/ai-test-assistant -p "test_*.py" -v
```

## Responsible use

AI output is a suggestion, not a proven root cause. Inspect the test, application logs, and Playwright trace, then rerun the relevant tests. Review generated test cases before execution. Never commit API keys, passwords, customer information, or private production data.
