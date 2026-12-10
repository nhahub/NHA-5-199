# OpenCart DeepEval: fast evaluation plan

## Workbook inspection (actual)

The uploaded workbook has 7 sheets: `Project_Info`, `User_Stories`, `Test_Cases`, `Traceability`, `Bug_Report`, `Summary_Report`, and `Comments`. `Test_Cases` has 16 columns: `TC_ID`, `Scenario`, `US_ID`, `Title`, `Description`, `Preconditions`, `Test Steps`, `Test Data`, `Expected Result`, `Postconditions`, `Actual Result`, `Status`, `Author`, `Execution Cycle`, `Priorty`, and `Module`. `User_Stories` has `US_ID`, `Feature`, `UserStory`, `AcceptanceCriteria`, and `Module`; `Traceability` maps each `US_ID` to newline-separated `Linked_TestCases` and a module.

The workbook contains **481 populated test cases with 481 unique IDs**, not 485, and 88 user stories. All 481 test cases have a `US_ID` matching a user story. Module counts: Landing Page & Features 191; Demo & Marketplace 136; Login, Register & Resources 102; Blog & Download 52. These counts sum to 481. Status values in the sheet are `Passed` 262, `Pass` 172, `Failed` 45, and `Rejected` 2.

## Prepared artifacts

`OpenCart_DeepEval_Sample.xlsx` is a separate 20-case sample (5 evenly spaced rows per each of the four actual modules). It carries through the source case fields and joins the linked feature, story, and acceptance criteria via `US_ID`. Its score/reason fields are intentionally blank and status says `NOT RUN`. **No DeepEval score or result has been generated.** The original workbook was not modified.

`run_deepeval_sample.py` evaluates the sample with two custom DeepEval G-Eval metrics: test case correctness and requirement coverage. For each case, the requirement/story/acceptance criteria form the evaluation input, the full test case is the output being reviewed, and acceptance criteria are the reference. The threshold is 0.70; scores are LLM-judge estimates, not proof of execution or correctness of the OpenCart application. The runner now uses the Gemini API (`gemini-3.5-flash-lite` by default), not Ollama. Results are written to a separate workbook.

## Fastest run (Gemini API)

1. Create an API key in [Google AI Studio](https://aistudio.google.com/app/apikey). Free API access and quotas depend on project eligibility and may change.
2. In PowerShell, set the key for this terminal session (replace the placeholder; do not paste it into a shared file): `$env:GOOGLE_API_KEY = "YOUR_API_KEY"`
3. Install packages if needed: `python -m pip install deepeval openpyxl`
4. Run: `python outputs/run_deepeval_sample.py --input outputs/OpenCart_DeepEval_Sample.xlsx --output outputs/OpenCart_DeepEval_Results.xlsx --model gemini-3.5-flash-lite`

This is 20 cases × 2 metrics (40 metric measurements). Free-tier request limits may throttle calls. Google states that content on its free tier may be used to improve its products, so only send test data you are comfortable sharing with Google.

The current session has DeepEval 4.3.2 and openpyxl installed, but an API key was later used successfully. Seven cases produced actual scores before the free-tier 15-requests/minute quota stopped the old runner. `OpenCart_DeepEval_Results.xlsx` now includes those seven observed score pairs; their judge reasons were not available because the old runner saved only at the end. The new runner checkpoints each metric and resumes from saved scores. The remaining 13 cases have not yet been evaluated.

## Proposed method vs observed results

**Observed:** workbook structure, counts, module distribution, joins, and availability of local Python packages above.

**Proposed:** the 20-case stratified sample and both G-Eval criteria. Gemini API evaluation is partial: seven observed score pairs are recorded, and 13 cases remain pending. The new runner saves checkpoints and resumes after quota pauses. Treat all sample rows as not evaluated until the results workbook is produced.

