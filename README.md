# SQA Automation Logic Test — Katalon

This repository contains **Bundle B** of the SQA Automation screening assessment: the Katalon solutions for Questions 2 and 3.

## What is covered

| Question | Implementation | Approach |
| --- | --- | --- |
| 2 — Dynamic dropdown | `Keywords/custom/DropdownKeywords.groovy` | Builds the dropdown objects dynamically, waits for the toggle and matching option, selects the option, then verifies the selected text and that the list closes. |
| 3 — Data-driven login | `Keywords/custom/LoginDataDriven.groovy` | Reads the CSV, trims fields, attempts every valid row, and reports all malformed rows and result mismatches together after processing. |

`Keywords/custom/LoginHelper.groovy` is the helper supplied with the assessment and is kept unchanged. `Test Cases/TC_selectCountry` and `Test Cases/TC_login` exercise the two solutions using the supplied target site and data.

## Requirements

- Katalon Studio
- Node.js to run the assessment's local target site
- The `sqa-local-lab` folder supplied with the assessment

## Start the target site

In a terminal, start the supplied local site (replace the path with the location of your `sqa-local-lab` folder):

```bash
cd /path/to/sqa-local-lab
node server.js
```

Keep it running at `http://127.0.0.1:4173` while executing the test cases.

## Open and run the Katalon project

1. Open `katalon-assessment-test.prj` in Katalon Studio.
2. Run `Test Cases/TC_selectCountry` and `Test Cases/TC_login`, or run the `katalon_suites` test suite under `Test Suites`.

The login data is in `Data Files/users.csv`. Bob's expected result is intentionally set to `SUCCESS` in the assessment data, while his invalid password returns `FAILURE`. The data-driven test should attempt all valid rows and then report Bob's mismatch; that reported failure is intentional and demonstrates the required behavior.

## Reports

Katalon writes execution reports under `Reports/<timestamp>/`. Open the generated suite HTML report in a browser to review the run. To submit the report as a PDF, use the browser's **Print → Save as PDF** option.