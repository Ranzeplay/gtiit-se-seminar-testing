# Lab report: Testing and Debugging 2048

Team members: Ranze Feng(999025166)<<feng25285@gtiit.edu.cn>>, Hongchen Zhao(999025752)<<zhao25320@gtiit.edu.cn>>

## 1. Metrics

Fill in one row per stage. Use the figures for `Cell` and `Board` (the reports exclude `MainCLI`).

| Stage (tag) | Tests (passing / total) | Cell: instr. / branch coverage | Board: instr. / branch coverage | Cell: mutation score | Board: mutation score |
|---|---|---|---|---|---|
| Baseline (`tests-v1`) |83/91 |100%/100% |99%/97% | n/a | n/a |
| After improving coverage (`tests-v2`) |88/95 |100%/100% |99%/99% | n/a | n/a |
| After fixing bugs (`fixed`) |97/97 |100%/100% |99%/99% |96% |91% |
| Final (`final`) |100/100 |100%/100% |99%/99% |96% |97% |

## 2. Bugs found

| Issue | Summary | Class and method | Found by (test) | Hardest part of locating it |
|---|---|---|---|---|
| #1 | `isLosingBoard()` does not correctly check the last column. | `Board.isLosingBoard()` | `losingBoardDetectsVerticalMergeInLastColumn` | Identifying that the loop stopped at `c < size - 1`, so it never checked the last column. |
| #2 |Board constructor should not accept zero-sized board |`Board` constructor with `size` |`BoardTest.constructorRejectsZeroSize` |Find the specification. |
| #3 |Moving cells without merge does not treat as a successful move |All `move*` methods in `Board` |`BoardTest.minimumBoardWithoutMerge` and `moveLeftNotMerge` and other non-merge directions |Find the root cause since it is a reference issue between boards, this behavior is not the root cause. |
| #4 |Copy constructor does not copy every cell in the grid of the board |Copy constructor of `Board` |`TestBoard.copyConstructor` |Find out why the cells are identical between previous and current board. |
| #5 |`moveRight()` adds only one source tile's value to the score when two tiles merge. |`Board.moveRight()` |`BoardTest.CheckValueAfterMove` |The merged tile was correct, but the score was `2` instead of `4`; comparing the score update with the other movement methods revealed that it added the original tile value rather than the merged value. |
| #6 |`addRandomTile()` never generates a tile with value 4 because `nextInt(10)` cannot return a value greater than 9. |`Board.addRandomTile()` |`BoardTest.addRandomTileCanAddA4ToAnEmptyCell` |The test's fake `Random` returned 10, outside the contract of `nextInt(10)`, which masked the bug. Using the valid boundary value 9 exposed it. |

## 3. Surviving mutants

| Class | Line | Mutation (as reported by PIT) | Killed by a new test, or equivalent? | Explanation |
|---|---|---|---|---|
| `Cell` | 39 | Changed conditional boundary: `value > 0` to `value >= 0` | Equivalent | When `value == 0`, the subsequent modulo check is false, so this mutation does not change observable behavior and cannot be killed by a test. |
| `Board` | 252 | Changed conditional boundary: `row >= size` to `row > size` | Killed by a new test | `setCellAtPositiveOutboundedPosition` checks `row == board.getSize()` and requires the exact `IndexOutOfBoundsException`; the mutation instead causes an `ArrayIndexOutOfBoundsException`. |
| `Board` | 425 ，471，510，556 | Changed conditional boundary: `merged.size() < size` to `merged.size() <= size` | Equivalent | The mutation adds one extra empty cell when the list is already full, but only the first `size` elements are written back, so observable behavior is unchanged. |
| `Board` | 225 | Removed call | Equivalent | Access to element out of bound throws `ArrayIndexOutOfBoundsException`, which is the same as in `validatePosition` since the size of grid and the size recorded in `Board` are equal. |
| `Board` | 582 | Removed call | Killed by a new test | Conversion between `HashSet` and `ArrayList` is not consistent between different modification operation and order, so sorting into a deterministic order is necessary to keep consistency between different board of the same random generator. We use a managed random generator to observe that the order is sorted and the order of tile is picked in a consistent way in `addRandomTile`. |

The `moveRight()` scoring bug in Issue #5 was exposed by a direct score assertion in `CheckValueAfterMove` and has been fixed. It is separate from the surviving mutants listed above.

## 4. Reflection

Answer briefly.

1. Which bugs did your first test suite (`tests-v1`) find, and which ones did you find only later? What made
   the difference?

Bugs recorded in issues #1 to #4 are all found in `test-v1`. The random-tile probability bug was identified later while reviewing the deterministic test: its fake `Random` returned 10 for `nextInt(10)`, even though the valid range is 0 through 9. Correcting the test to use 9 exposed the faulty boundary condition.

2. Did any bug survive a test suite with high coverage? Why could the suite execute the faulty code without
   failing?

Yes. The random-tile bug survived because the test used an invalid `nextInt(10)` result, 10, so it did not test the actual upper boundary of the valid range. This shows that deterministic test doubles must respect the API contract.

3. Which bug was hardest to debug? How did the debugger help (or not)?

The one with the copy constructor and clone of objects (issue #4). The debugger helps tracing shared references between objects.

4. Which kinds of tests or test-design techniques would you use first next time?

I would use boundary-value tests with valid inputs at the edges of an API's range. For `nextInt(10)`, the boundary values are 0 and 9, not 10. I would also check the resulting tile values directly and use repeated trials only when validating probability distributions.
