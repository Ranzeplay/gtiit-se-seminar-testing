# Lab 2 report: Property-Based Testing and Random Test Generation

Team members:

## 1. Randoop runs

| Run (tag) | repOK written? | Sequences | Error tests | Regression tests | Distinct problems revealed by the error tests |
|---|---|---|---|---|---|
| `randoop-v1` | no | 2,000 | 0 | 891 | None. Reviewing expected exceptions revealed two bugs. |
| `randoop-v2` | yes | 223 | 5 | 101 | One. The copy constructor leaves `maxValue` at 0 on non-empty boards. |
| After the fixes (`final`) | yes | | | | |

### Phase 1 results

Exceptions that Randoop recorded as expected in `randoop-v1`, and whether the specification really allows them:

| Exception | Method | Expected, according to the specification? |
|---|---|---|
|IllegalArgumentException |`Cell` constructor |Expected |
|IllegalArgumentException |`Cell.mergeWith` |Expected |
|IndexOutOfBoundsException |`Board.getCell` |Expected |
|ClassCastException |`Board.equals` |Unexpected |
|NullPointerException |`Board.move` |Expected |
|IndexOutOfBoundsException |`Board.setCell` |Expected |
|IllegalArgumentException |`Board` constructor (`size <= 0`) |Expected |
|IllegalArgumentException |`Board` constructor (`size == 1`) |Unexpected |
|NullPointerException |`Cell.mergeWith` |Expected |
|NullPointerException |`Board` copy constructor |Expected |
|NullPointerException |`Cell.canMergeWith` |Expected |

We ran `scripts/run-randoop.sh` with Randoop 4.3.4 and the default settings, followed by
`mvn test -Prandoop`. Both `repOK()` methods still returned `true`. Randoop produced no `ErrorTest`
suite, so there were no failing contract checks to reduce. All 891 generated regression tests passed.

The tests contained 1 to 83 setup and operation statements each, with a median of 8. This count excludes
debug output, assertions and exception handling. The assertions record observed numbers, booleans,
strings, enum values and non-null references. For example, [`RegressionTest1.test890`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/51a8bb2641e3865d9d72aa4af8c6fa3b41be526d/src/randoop/java/randoopTests/RegressionTest1.java#L10813)
checks that `moveRight()` and `addRandomTile()` returned `true` and that the score was 0.

#### Phase 1 review of expected exceptions

In 236 tests, the generated code catches a specific exception type and calls `fail()` if the operation
returns normally. The Javadoc allows 186 of those exceptions. The remaining 50 tests pass only because
they expect the two bugs described in [Section 5](#5-bugs-found).

| Exception | Method and input | Tests | Allowed by the specification? |
|---|---|---:|---|
| `ClassCastException` | `Board.equals(Object)` with another type | 42 | **No.** The comparison should return `false`. |
| `IllegalArgumentException` | `Board(1, seed)` | 8 | **No.** A 1 × 1 board is valid and holds one tile. |
| `IllegalArgumentException` | `Board(size, seed)` with size 0 or −1 | 19 | Yes. The size must be positive. |
| `IllegalArgumentException` | `Cell(int)` with an invalid tile value | 16 | Yes. Only 0 and powers of two starting at 2 are valid. |
| `IllegalArgumentException` | `Cell.mergeWith(Cell)` with incompatible cells | 64 | Yes. Both cells must be non-empty and have equal values. |
| `IndexOutOfBoundsException` | `Board.getCell` (38) and `Board.setCell` (41) | 79 | Yes. At least one coordinate was outside the board. |
| `NullPointerException` | `Board(Board)` (1), `Board.move` (3), `Cell.canMergeWith` (2) and `Cell.mergeWith` (2) | 8 | Yes. Each call passed a null argument that the method explicitly rejects. |

The full Maven run executed 994 tests. Two Lab 1 tests reproduced the bugs below and ended in errors.
One other Lab 1 test, [`BoardTest.hashCodeInequality`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L391),
failed its assertion. It builds two equal boards and expects different hash codes. Equal boards must
have equal hash codes, so this failure comes from the test's expectation.

### Phase 2 results

All five [error tests](src/randoop/java/randoopTests/ErrorTest0.java#L24) violated the same
`@CheckRep` contract. In every case the original board passed `repOK()`. The largest tile in
the copy was 4, but its `maxValue` field was 0.

We reproduced all four generated Java files byte for byte with Randoop 4.3.4. The repeat run
generated **223 sequences** before the default 100-second time limit stopped generation.
The [script](scripts/run-randoop.sh) sets an upper limit of 2,000 sequences.

Each test starts with `new Board(52, -1L)` and ends by copying the board and checking the copy.
The generated size is `(int) '4'`, which is 52. Removing the following intermediate calls
preserved the failure in each case.

| Error test | Setup and operation statements | Calls removed |
|---|---:|---|
| [`test1`](src/randoop/java/randoopTests/ErrorTest0.java#L24) | 2 | None. The copy fails immediately. |
| [`test2`](src/randoop/java/randoopTests/ErrorTest0.java#L34) | 5 | Move down and right, then check for a win. |
| [`test3`](src/randoop/java/randoopTests/ErrorTest0.java#L47) | 5 | Move down, right and left. |
| [`test4`](src/randoop/java/randoopTests/ErrorTest0.java#L60) | 6 | Move down and right, read the score and check for a win. |
| [`test5`](src/randoop/java/randoopTests/ErrorTest0.java#L74) | 9 | Move down and right, add two tiles, check for empty cells twice and read the size. |

The [reduced unit test](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L996) uses one tile
and no random placement. Only the last assertion fails.

```java
Board original = Board.of(new int[][]{{2}});
assertTrue(original.repOK());
assertTrue(new Board(original).repOK());
```

#### Phase 2 regression tests and expected exceptions

All 101 regression tests passed. They contain 1 to 27 setup and operation statements each
(median 5), counted as in Phase 1. The assertions record return values, strings, enum constants
and non-null references. For example, [`test099`](src/randoop/java/randoopTests/RegressionTest0.java#L1782)
checks that `addRandomTile()` and `moveRight()` both returned `true`.

Of the 27 tests that expect exceptions, 17 agree with the specification. The other 10
preserve the two bugs identified in Phase 1.

| Operation | Expected exception in the generated test | Tests | Allowed by the specification? |
|---|---|---:|---|
| [`Board.equals` with another type](src/randoop/java/randoopTests/RegressionTest0.java#L88) | `ClassCastException` | 9 | No. The comparison should return `false`. |
| [`Board(1, 0L)`](src/randoop/java/randoopTests/RegressionTest0.java#L1769) | `IllegalArgumentException` | 1 | No. One tile fits. |
| `Board(0, 100L)` | `IllegalArgumentException` | 1 | Yes. The size must be positive. |
| `Cell(int)` with 1, 10, 97 or 100 | `IllegalArgumentException` | 4 | Yes. These values cannot represent tiles. |
| `Cell.mergeWith` on two empty cells | `IllegalArgumentException` | 2 | Yes. Empty cells cannot merge. |
| `Board.getCell` (7) and `Board.setCell` (3) outside the grid | `IndexOutOfBoundsException` | 10 | Yes. At least one coordinate is invalid. |

The full `mvn test -Prandoop` run executed **218 tests** with **8 failures and 2 errors**.
Five error tests and one hand-written test exposed the copy bug. The sample board property
exposed a separate [bug in `moveRight()`](#5-bugs-found). The remaining failure was
`hashCodeInequality`. The two errors came from the same Lab 1 tests as in Phase 1.

## 2. Representation invariants

[`Cell.repOK()`](src/main/java/cn/edu/gtiit/game2048/Cell.java#L107) accepts 0 for an empty cell
or a power of two from 2 through `Cell.MAX_VALUE` (2³⁰). The range check also rejects
`Integer.MIN_VALUE`, which has only one set bit despite being negative.

[`Board.repOK()`](src/main/java/cn/edu/gtiit/game2048/Board.java#L683) checks the following conditions.

| Invariant | Why it must hold |
|---|---|
| `size > 0` | A board must have at least one row and one column. |
| `grid != null` and `grid.length == size` | Every valid row index must select a row of the board. |
| Each row is non-null and has length `size`. | Every row must contain exactly the columns of a square board. |
| Each row has its own array. | Writing one row must leave the other rows unchanged. Immutable cells such as `Cell.EMPTY` may be shared. |
| Every cell is non-null and passes `Cell.repOK()`. | Moves read every position. Even an empty position must contain a valid cell. |
| `random != null` | Adding a tile requires a source of randomness for its position and value. |
| `score >= 0` and `score % 4 == 0` | The score starts at 0. Each merge adds twice an even tile value. No other operation awards points. |
| `emptyCount` equals the number of zero-valued cells. | The cached count must correctly distinguish full boards from boards with room for another tile. |
| `maxValue` equals the largest cell value, or 0 on an empty board. | The cached maximum must agree with the grid when checking for a win. |

The checker validates each row and cell before reading it, so an invalid reference or shape
returns `false`. It counts empty cells and computes the maximum in local variables during one
scan. Comparing these values with the fields detects stale caches without changing the board.

The [nine unit tests](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L976) cover all five
public constructors and both `Board.of` overloads, plus two checks that `repOK()` preserves
the cells and score after a merge or a random tile addition. Eight passed. Only the copy of
a non-empty board failed.

## 3. Generators

What the generators produce, measured on 1,000 values (add the categories you counted):

| Generator | Version | Sizes | Full grids | Grids with two equal neighbours | Largest tile seen | 4 ways to move |
|---|---|---|---|---|---|---|
| `GridGenerator` | sample | 4| 35| 994| 16| 992|
| `GridGenerator` | yours | | | | | |
| `CellGenerator` | sample | n/a | n/a | n/a |2048 | n/a|
| `CellGenerator` | yours | n/a | n/a | n/a |2048 | n/a|

## 4. Properties

| Class | Property | Kind (invariant, postcondition, metamorphic, consistency, sequences, ...) | Bugs it revealed |
|---|---|---|---|
| `Board` | [`movesKeepTheSumOfTheTiles` (provided sample)](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L26) | Tile-sum preservation and representation invariant after a move | The sum stayed constant, but `repOK()` detected a stale maximum after a rightward merge. |

## 5. Bugs found

| Issue | Summary | Class and method | Found by (Randoop, property, unit test) | Regression test |
|---|---|---|---|---|
| [#7](https://github.com/Ranzeplay/gtiit-se-seminar-testing/issues/7) | Comparing a board with an object of another type threw `ClassCastException`. | [`Board.equals`](src/main/java/cn/edu/gtiit/game2048/Board.java#L735) | Randoop v1 exception review and Lab 1 unit test | [`BoardTest.boardIncomparability`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L354) |
| [#8](https://github.com/Ranzeplay/gtiit-se-seminar-testing/issues/8) | Tile placement excluded the last empty cell and threw `IllegalArgumentException` when it was the only one left. | [`Board.addRandomTile`](src/main/java/cn/edu/gtiit/game2048/Board.java#L666) | Randoop v1 exception review and unit tests | [`oneByOneBoardAddsOnlyOneRandomTile`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L726), [`addRandomTileCanSelectLastEmptyPosition`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L1040) |
| [#9](https://github.com/Ranzeplay/gtiit-se-seminar-testing/issues/9) | Copying a non-empty board left `maxValue` at 0. | [`Board(Board)`](src/main/java/cn/edu/gtiit/game2048/Board.java#L173) | All five Randoop v2 error tests and a unit test | [`BoardTest.repOKAcceptsCopyOfNonEmptyBoard`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L996) |
| [Bug report](reports/board-move-right.md) | A rightward merge left `maxValue` below the new maximum. | [`Board.moveRight`](src/main/java/cn/edu/gtiit/game2048/Board.java#L517) | JUnit-Quickcheck, [`movesKeepTheSumOfTheTiles`](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L30) | [Reduced JUnit example](reports/board-move-right.md#steps-to-reproduce) |

**Cross-type equality.** [Phase 1 `RegressionTest0.test008`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/51a8bb2641e3865d9d72aa4af8c6fa3b41be526d/src/randoop/java/randoopTests/RegressionTest0.java#L102)
reduces to `new Board(2, -1L).equals((short) 100)`. The original cast of the boxed `Short`
threw `ClassCastException`. The new `instanceof` check returns `false` for unrelated types and null.

**Last empty cell.** [Phase 1 `RegressionTest0.test048`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/51a8bb2641e3865d9d72aa4af8c6fa3b41be526d/src/randoop/java/randoopTests/RegressionTest0.java#L1005)
reduces to `new Board(1, -1L)`. The first tile placement called `nextInt(0)`. With multiple
empty cells, the same off-by-one error excluded the last position. Passing `empty.size()`
as the exclusive upper bound makes every empty position selectable.

**Copy constructor.** In the [one-tile example](#phase-2-results), the debugger showed that
the copy contained a 2 but stored 0 in `maxValue`. The constructor had copied the rows,
score and empty count while omitting the maximum. The Lab 1 test checked only the size,
score and cells. Even [`getMaxValue()`](src/main/java/cn/edu/gtiit/game2048/Board.java#L377)
returned 2 because it scanned the grid. The [one-line fix](src/main/java/cn/edu/gtiit/game2048/Board.java#L179)
copies `other.maxValue`. The reduced JUnit test and all five Randoop v2 error tests
failed on `48650de` and passed with the fix.

**Rightward merge.** In a Phase 2 run, JUnit-Quickcheck generated a right move that merged
two 16s into 32. The tile sum stayed at 88, so the sum assertion passed. The next assertion,
`board.repOK()`, failed because the cached maximum was still 16. We reduced the input to
a 2 × 2 board with rows `[2, 2]` and `[0, 0]`. After the move, the debugger showed a score
of 4 and three empty cells, but `maxValue` was 2 while `actualMaxValue` was 4. The
[fix](src/main/java/cn/edu/gtiit/game2048/Board.java#L540) updates the maximum on each merge.
The reduced example and both previously failing Quickcheck inputs passed with this change.

## 6. Which technique found which bug

| Bug (issue) | Your Lab 1 tests | Randoop without repOK | Randoop with repOK | Your properties |
|---|---|---|---|---|
| Cross-type equality | yes | yes, by reviewing expected exceptions | yes, by reviewing expected exceptions | — |
| Last empty cell | yes | yes, by reviewing expected exceptions | yes, by reviewing expected exceptions | — |
| Missing maximum in a copy | no | no | yes, all five error tests | — |
| Stale maximum after a rightward merge | no | no | no | yes, the sample property's `repOK()` assertion |

A dash marks a result still to be evaluated in Phase 3.

## 7. Regression (Phase 5)

How many of the regression tests generated in `randoop-v2` failed on your fixed code? Group the failures by
cause, and say for each group whether it is a regression or a frozen bug.

| Cause | Failing tests | Regression or frozen bug? |
|---|---|---|
| | | |

## 8. Reflection

Answer briefly.

1. Which bugs did Randoop find without `repOK()`? Which ones only with it? Why could the others escape it?

   Reviewing expected exceptions in both runs exposed cross-type equality and the last-empty-cell
   bug. Only the second run checked the cached maximum on copies. Some generated sequences
   moved right, but none produced a rightward merge that raised the maximum and failed the check.
   The sample property reached that case by starting with a grid containing equal neighbours.

2. Which bugs did only your properties find? What did the property, or the generator, need for that?
3. Did a generator change make a property fail that had passed before? What did your measurements show?
4. Did one of your properties turn out to be wrong? How did you notice?
5. Which technique would you use first on similar code, and why?
