import unittest

from analyze_playwright_failures import build_prompt, extract_failures, render_report


class AnalyzePlaywrightFailuresTests(unittest.TestCase):
    def setUp(self):
        self.report = {
            "suites": [{
                "title": "Checkout",
                "specs": [{
                    "title": "submits an order",
                    "file": "tests/checkout.spec.ts",
                    "line": 24,
                    "tests": [{
                        "title": "chromium",
                        "results": [
                            {"status": "passed", "duration": 120},
                            {"status": "failed", "duration": 450, "errors": [{"message": "Expected 200, received 500"}]},
                        ],
                    }],
                }],
            }],
        }

    def test_extracts_only_failed_results(self):
        failures = extract_failures(self.report)
        self.assertEqual(len(failures), 1)
        self.assertEqual(failures[0]["status"], "failed")
        self.assertIn("received 500", failures[0]["error"])
        self.assertEqual(failures[0]["file"], "tests/checkout.spec.ts")

    def test_handles_nested_suites_and_empty_failures(self):
        self.assertEqual(extract_failures({"suites": []}), [])
        nested = {"suites": [{"title": "outer", "suites": self.report["suites"]}]}
        self.assertEqual(len(extract_failures(nested)), 1)

    def test_prompt_and_report_include_failure_evidence(self):
        failures = extract_failures(self.report)
        prompt = build_prompt(failures)
        self.assertIn("Expected 200", prompt)
        self.assertIn("untrusted test output", prompt)
        output = render_report(failures, "Check the API response and server logs.")
        self.assertIn("Playwright Failure Analysis", output)
        self.assertIn("Check the API response", output)
        self.assertIn("hypotheses", output.lower())


if __name__ == "__main__":
    unittest.main()
