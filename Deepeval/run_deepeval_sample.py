"""Resumable DeepEval G-Eval run using Gemini API."""
import argparse
import os
import time
from pathlib import Path
from openpyxl import load_workbook
from deepeval.test_case import LLMTestCase, SingleTurnParams
from deepeval.metrics import GEval
from deepeval.models import GeminiModel

def main():
    ap=argparse.ArgumentParser()
    ap.add_argument('--input',default='OpenCart_DeepEval_Sample.xlsx')
    ap.add_argument('--output',default='OpenCart_DeepEval_Results.xlsx')
    ap.add_argument('--model',default='gemini-3.5-flash-lite')
    ap.add_argument('--delay',type=float,default=10.0,help='seconds between metric calls to stay below free-tier request limits')
    args=ap.parse_args()
    api_key=os.environ.get('GOOGLE_API_KEY')
    if not api_key: raise SystemExit('GOOGLE_API_KEY is missing. Set it in this Command Prompt first.')
    out=Path(args.output)
    # Resume from prior checkpoint when available; otherwise start from sample.
    wb=load_workbook(out if out.exists() else args.input)
    ws=wb['Eval_Sample']; cols={c.value:c.column for c in ws[1]}
    model=GeminiModel(model=args.model,api_key=api_key,temperature=0)
    metrics=[
      (GEval(name='Test Case Correctness',criteria='Assess whether the test case is logically executable, has sufficiently clear preconditions and steps, uses appropriate data, and has a specific observable expected result. Do not assume that the test was executed.',evaluation_params=[SingleTurnParams.INPUT,SingleTurnParams.ACTUAL_OUTPUT,SingleTurnParams.EXPECTED_OUTPUT],model=model,threshold=0.7,async_mode=False), 'Correctness Score','Correctness Reason'),
      (GEval(name='Requirement Coverage',criteria='Assess how fully this single test case verifies the relevant user story and acceptance criteria. Give credit only to criteria explicitly exercised by its steps and checked by its expected result; do not assume coverage from the title.',evaluation_params=[SingleTurnParams.INPUT,SingleTurnParams.ACTUAL_OUTPUT,SingleTurnParams.EXPECTED_OUTPUT],model=model,threshold=0.7,async_mode=False), 'Coverage Score','Coverage Reason')]
    any_call=False
    for row in range(2,ws.max_row+1):
      case_id=ws.cell(row,cols['TC_ID']).value
      if not case_id: continue
      for metric,score_name,reason_name in metrics:
        score_cell=ws.cell(row,cols[score_name]); reason_cell=ws.cell(row,cols[reason_name])
        if score_cell.value is not None: continue
        if any_call: time.sleep(max(0,args.delay))
        any_call=True
        test=LLMTestCase(input=ws.cell(row,cols['Evaluation Input']).value or '',actual_output=ws.cell(row,cols['Evaluation Output']).value or '',expected_output=ws.cell(row,cols['Evaluation Reference']).value or '')
        try:
          metric.measure(test)
          score_cell.value=round(float(metric.score),4) if metric.score is not None else None
          reason_cell.value=metric.reason
          a=ws.cell(row,cols['Correctness Score']).value; b=ws.cell(row,cols['Coverage Score']).value
          if a is not None and b is not None:
            ws.cell(row,cols['Result Status']).value='PASS' if a>=0.7 and b>=0.7 else 'REVIEW'
          else: ws.cell(row,cols['Result Status']).value='IN PROGRESS'
          wb.save(out)  # checkpoint every metric so an interruption never loses completed work
          print(f"{case_id} — {score_name}: {score_cell.value}",flush=True)
        except Exception as exc:
          wb.save(out)
          print(f"Stopped at {case_id} / {score_name}; saved progress to {out}.",flush=True)
          print(f"Error: {type(exc).__name__}: {exc}",flush=True)
          print('Wait about 60 seconds, then run `python run_deepeval_sample.py` again. It will resume and skip scores already saved.',flush=True)
          return
    # Preserve explicit note for score-only rows recovered from previous terminal output.
    for row in range(2,ws.max_row+1):
      a=ws.cell(row,cols['Correctness Score']).value; b=ws.cell(row,cols['Coverage Score']).value
      if a is not None and b is not None and ('not captured' in str(ws.cell(row,cols['Correctness Reason']).value or '').lower()):
        ws.cell(row,cols['Evaluation Notes']).value='Score recovered from earlier console output; reason text was not available. Other results were saved by this resumable run.'
    for sh in wb.worksheets:
      if sh.title=='Workbook_Profile':
        for r in range(1,sh.max_row+1):
          if sh.cell(r,1).value=='Evaluation state': sh.cell(r,2).value='Evaluation finished; see Eval_Sample for scores and reasons.'
    wb.save(out)
    print(f'Finished. Results saved to {out.resolve()}',flush=True)
if __name__=='__main__': main()
