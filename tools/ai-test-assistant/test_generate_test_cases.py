import unittest

from generate_test_cases import build_payload, extract_json, render_markdown


class GenerateTestCasesTests(unittest.TestCase):
    def test_payload_contains_requirement_and_model(self):
        payload = build_payload("Users can reset passwords.", "test-model")
        self.assertEqual(payload["model"], "test-model")
        self.assertIn("Users can reset passwords.", payload["messages"][1]["content"])

    def test_extract_json_accepts_fenced_json(self):
        result = extract_json('''```json
        {"feature":"Login","test_cases":[{"title":"Valid login","steps":["Enter valid credentials"],"expected_result":"Dashboard opens"}]}
        ```''')
        self.assertEqual(len(result["test_cases"]), 1)

    def test_extract_json_rejects_missing_expected_result(self):
        with self.assertRaises(ValueError):
            extract_json('{"test_cases":[{"title":"Login","steps":["Submit"]}]}')

    def test_render_markdown_includes_case_details(self):
        content = render_markdown({
            "feature": "Login",
            "assumptions": ["User account exists"],
            "test_cases": [{
                "id": "TC-001", "title": "Valid login", "type": "Positive",
                "priority": "High", "preconditions": ["Account is active"],
                "steps": ["Open login page", "Submit valid credentials"],
                "expected_result": "Dashboard is displayed"
            }]
        })
        self.assertIn("TC-001", content)
        self.assertIn("Dashboard is displayed", content)
        self.assertIn("Review requirements", content)


if __name__ == "__main__":
    unittest.main()
