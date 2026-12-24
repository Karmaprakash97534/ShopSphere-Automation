# ShopSphere AI Test Case Assistant

A small, review-first AI helper that turns a written feature requirement into structured QA test cases. It uses an OpenAI-compatible Chat Completions endpoint and Python's standard library only.

## Features

- Generates positive, negative, boundary, and relevant security test ideas.
- Produces IDs, priorities, preconditions, steps, expected results, and assumptions.
- Saves a readable Markdown draft for review.
- Works with local Ollama or another compatible endpoint.
- Does **not** execute tests, access your application, or send credentials/test data automatically.

## Requirements

- Python 3.10+
- An OpenAI-compatible model endpoint. The default is local Ollama at `http://localhost:11434/v1` with model `llama3.2`.

For Ollama, start the service and make sure the model is available:

```bash
ollama pull llama3.2
ollama serve
```

## Run

From the repository root:

```bash
python tools/ai-test-assistant/generate_test_cases.py --requirement "A registered customer can log in using an email address and password."
```

Or provide a UTF-8 requirement file:

```bash
python tools/ai-test-assistant/generate_test_cases.py --input-file requirements/login.txt --output test-cases/login-cases.md
```

## Configuration

Environment variables override the defaults:

| Variable | Default | Purpose |
|---|---|---|
| `AI_BASE_URL` | `http://localhost:11434/v1` | OpenAI-compatible API base URL |
| `AI_MODEL` | `llama3.2` | Model name served by the endpoint |
| `AI_API_KEY` | empty | Optional API key for hosted endpoints |

PowerShell example:

```powershell
$env:AI_BASE_URL = "http://localhost:11434/v1"
$env:AI_MODEL = "llama3.2"
python tools/ai-test-assistant/generate_test_cases.py --requirement "A customer can add an item to the cart."
```

For a hosted endpoint, set `AI_API_KEY` in your local shell or secret manager. Never commit API keys, passwords, customer information, or private production data.

## Run unit tests

```bash
python -m unittest discover -s tools/ai-test-assistant -p "test_*.py" -v
```

## Responsible use

AI output is a draft, not proof of coverage or correctness. A QA engineer must validate assumptions, expected behavior, priorities, privacy, and test data before execution. Do not paste secrets or personal data into an external model. Keep generated output out of source control unless it has been reviewed.
