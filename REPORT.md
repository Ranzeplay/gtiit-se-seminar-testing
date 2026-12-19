# Lab 2 report: Property-Based Testing and Random Test Generation

Team members:

## 1. Randoop runs

| Run (tag) | repOK written? | Sequences | Error tests | Regression tests | Distinct problems revealed by the error tests |
|---|---|---|---|---|---|
| `randoop-v1` | no | 2,000 | 0 | 891 | None. Reviewing expected exceptions revealed two bugs. |
| `randoop-v2` | yes | | | | |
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
strings, enum values and non-null references. For example, [`RegressionTest1.test890`](src/randoop/java/randoopTests/RegressionTest1.java#L10813)
checks that `moveRight()` and `addRandomTile()` returned `true` and that the score was 0.

### Review of expected exceptions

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

## 2. Representation invariants

The invariant of `Board`, one clause per line, with the reason each clause must hold:

-

## 3. Generators

What the generators produce, measured on 1,000 values (add the categories you counted):

| Generator | Version | Sizes | Full grids | Grids with two equal neighbours | Largest tile seen | ... |
|---|---|---|---|---|---|---|
| `GridGenerator` | sample | | | | | |
| `GridGenerator` | yours | | | | | |
| `CellGenerator` | sample | n/a | n/a | n/a | | |
| `CellGenerator` | yours | n/a | n/a | n/a | | |

## 4. Properties

| Class | Property | Kind (invariant, postcondition, metamorphic, consistency, sequences, ...) | Bugs it revealed |
|---|---|---|---|
| | | | |

## 5. Bugs found

| Issue | Summary | Class and method | Found by (Randoop, property, unit test) | Regression test |
|---|---|---|---|---|
| Pending | Comparing a board with an object of another type throws `ClassCastException`. | [`Board.equals`](src/main/java/cn/edu/gtiit/game2048/Board.java#L694) | Randoop exception review and Lab 1 unit test | [`BoardTest.boardIncomparability`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L354) |
| Pending | Adding a tile with one empty cell throws `IllegalArgumentException`, including during 1 × 1 board construction. | [`Board.addRandomTile`](src/main/java/cn/edu/gtiit/game2048/Board.java#L655) | Randoop exception review and Lab 1 unit test | [`BoardTest.oneByOneBoardAddsOnlyOneRandomTile`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L726) |

**Cross-type equality.** [`RegressionTest0.test008`](src/randoop/java/randoopTests/RegressionTest0.java#L102)
reduces to `new Board(2, -1L).equals((short) 100)`. The expected result is `false`. After checking
for null, `equals` tries to cast the boxed `Short` argument to `Board`. That cast throws `ClassCastException`.

**Last empty cell.** [`RegressionTest0.test048`](src/randoop/java/randoopTests/RegressionTest0.java#L1005)
reduces to `new Board(1, -1L)`. The first tile placement calls `nextInt(empty.size() - 1)`, which
becomes `nextInt(0)`. With more than one empty cell, the same bound excludes the last position
from selection, violating the uniform placement rule.

## 6. Which technique found which bug

Mark each cell with "yes", "no", or "only after ..." (for instance, "only after improving the generator").

| Bug (issue) | Your Lab 1 tests | Randoop without repOK | Randoop with repOK | Your properties |
|---|---|---|---|---|
| Cross-type equality | yes | yes, by reviewing expected exceptions | — | — |
| Last empty cell | yes | yes, by reviewing expected exceptions | — | — |

A dash marks a phase that has yet to run.

## 7. Regression (Phase 5)

How many of the regression tests generated in `randoop-v2` failed on your fixed code? Group the failures by
cause, and say for each group whether it is a regression or a frozen bug.

| Cause | Failing tests | Regression or frozen bug? |
|---|---|---|
| | | |

## 8. Reflection

Answer briefly.

1. Which bugs did Randoop find without `repOK()`? Which ones only with it? Why could the others escape it?
2. Which bugs did only your properties find? What did the property, or the generator, need for that?
3. Did a generator change make a property fail that had passed before? What did your measurements show?
4. Did one of your properties turn out to be wrong? How did you notice?
5. Which technique would you use first on similar code, and why?
