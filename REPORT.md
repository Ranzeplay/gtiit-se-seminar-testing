# Lab report: Testing and Debugging 2048

Team members: Ranze Feng(999025166)<feng25285@gtiit.edu.cn>, Hongchen Zhao(999025752)<zhao25320@gtiit.edu.cn>

## 1. Metrics

Fill in one row per stage. Use the figures for `Cell` and `Board` (the reports exclude `MainCLI`).

| Stage (tag) | Tests (passing / total) | Cell: instr. / branch coverage | Board: instr. / branch coverage | Cell: mutation score | Board: mutation score |
|---|---|---|---|---|---|
| Baseline (`tests-v1`) |83/91 |100%/100% |99%/97% | n/a | n/a |
| After improving coverage (`tests-v2`) |88/95 |100%/100% |99%/99% | n/a | n/a |
| After fixing bugs (`fixed`) |97/97 |100%/100% |99%/99% | | |
| Final (`final`) | | | | | |

## 2. Bugs found

| Issue | Summary | Class and method | Found by (test) | Hardest part of locating it |
|---|---|---|---|---|
| #1 | `isLosingBoard()` does not correctly check the last column. | `Board.isLosingBoard()` | `losingBoardDetectsVerticalMergeInLastColumn` | Identifying that the loop stopped at `c < size - 1`, so it never checked the last column. |

## 3. Surviving mutants

| Class | Line | Mutation (as reported by PIT) | Killed by a new test, or equivalent? | Explanation |
|---|---|---|---|---|
| | | | | |

## 4. Reflection

Answer briefly.

1. Which bugs did your first test suite (`tests-v1`) find, and which ones did you find only later? What made
   the difference?
2. Did any bug survive a test suite with high coverage? Why could the suite execute the faulty code without
   failing?
3. Which bug was hardest to debug? How did the debugger help (or not)?
4. Which kinds of tests or test-design techniques would you use first next time?
