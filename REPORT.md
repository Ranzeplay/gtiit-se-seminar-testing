# Lab 2 report: Property-Based Testing and Random Test Generation

**Team members**

- Hongchen Zhao 999025752
- Ranze Feng 999025166

## 1. Randoop runs

| Run (tag) | repOK written? | Sequences | Error tests | Regression tests | Distinct problems revealed by the error tests |
|---|---|---|---|---|---|
| `randoop-v1` | no | 2,000 | 0 | 891 | None. Reviewing expected exceptions revealed two bugs. |
| `randoop-v2` | yes | 223 | 5 | 101 | One. The copy constructor leaves `maxValue` at 0 on non-empty boards. |
| [After the fixes (`final`)](#new-regression-suite) | yes | 2,000 | 0 | 995 | None. All 995 generated regression tests passed. |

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
One other Lab 1 test, [`BoardTest.hashCodeInequality`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/51a8bb2641e3865d9d72aa4af8c6fa3b41be526d/src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L391),
failed its assertion. It builds two equal boards and expects different hash codes. Equal boards must
have equal hash codes, so this failure comes from the test's expectation.

### Phase 2 results

All five [error tests](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/18937d10a5062753a9287a671484f511e136bac8/src/randoop/java/randoopTests/ErrorTest0.java#L24) violated the same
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
| [`test1`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/18937d10a5062753a9287a671484f511e136bac8/src/randoop/java/randoopTests/ErrorTest0.java#L24) | 2 | None. The copy fails immediately. |
| [`test2`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/18937d10a5062753a9287a671484f511e136bac8/src/randoop/java/randoopTests/ErrorTest0.java#L34) | 5 | Move down and right, then check for a win. |
| [`test3`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/18937d10a5062753a9287a671484f511e136bac8/src/randoop/java/randoopTests/ErrorTest0.java#L47) | 5 | Move down, right and left. |
| [`test4`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/18937d10a5062753a9287a671484f511e136bac8/src/randoop/java/randoopTests/ErrorTest0.java#L60) | 6 | Move down and right, read the score and check for a win. |
| [`test5`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/18937d10a5062753a9287a671484f511e136bac8/src/randoop/java/randoopTests/ErrorTest0.java#L74) | 9 | Move down and right, add two tiles, check for empty cells twice and read the size. |

The [reduced unit test](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L998) uses one tile
and no random placement. Only the last assertion fails.

```java
Board original = Board.of(new int[][]{{2}});
assertTrue(original.repOK());
assertTrue(new Board(original).repOK());
```

#### Phase 2 regression tests and expected exceptions

All 101 regression tests passed. They contain 1 to 27 setup and operation statements each
(median 5), counted as in Phase 1. The assertions record return values, strings, enum constants
and non-null references. For example, [`test099`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/18937d10a5062753a9287a671484f511e136bac8/src/randoop/java/randoopTests/RegressionTest0.java#L1782)
checks that `addRandomTile()` and `moveRight()` both returned `true`.

Of the 27 tests that expect exceptions, 17 agree with the specification. The other 10
preserve the two bugs identified in Phase 1.

| Operation | Expected exception in the generated test | Tests | Allowed by the specification? |
|---|---|---:|---|
| [`Board.equals` with another type](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/18937d10a5062753a9287a671484f511e136bac8/src/randoop/java/randoopTests/RegressionTest0.java#L88) | `ClassCastException` | 9 | No. The comparison should return `false`. |
| [`Board(1, 0L)`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/18937d10a5062753a9287a671484f511e136bac8/src/randoop/java/randoopTests/RegressionTest0.java#L1769) | `IllegalArgumentException` | 1 | No. One tile fits. |
| `Board(0, 100L)` | `IllegalArgumentException` | 1 | Yes. The size must be positive. |
| `Cell(int)` with 1, 10, 97 or 100 | `IllegalArgumentException` | 4 | Yes. These values cannot represent tiles. |
| `Cell.mergeWith` on two empty cells | `IllegalArgumentException` | 2 | Yes. Empty cells cannot merge. |
| `Board.getCell` (7) and `Board.setCell` (3) outside the grid | `IndexOutOfBoundsException` | 10 | Yes. At least one coordinate is invalid. |

The full `mvn test -Prandoop` run executed **218 tests** with **8 failures and 2 errors**.
Five error tests and one hand-written test exposed the copy bug. The sample board property
exposed a separate [bug in `moveRight()`](#5-bugs-found). The remaining failure was
`hashCodeInequality`. The two errors came from the same Lab 1 tests as in Phase 1.

## 2. Representation invariants

[`Cell.repOK()`](src/main/java/cn/edu/gtiit/game2048/Cell.java#L106) accepts 0 for an empty cell
or a power of two from 2 through `Cell.MAX_VALUE` (2³⁰). The range check also rejects
`Integer.MIN_VALUE`, which has only one set bit despite being negative.

[`Board.repOK()`](src/main/java/cn/edu/gtiit/game2048/Board.java#L707) checks the following conditions.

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

The [nine unit tests](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L978) cover all five
public constructors and both `Board.of` overloads, plus two checks that `repOK()` preserves
the cells and score after a merge or a random tile addition. Eight passed. Only the copy of
a non-empty board failed.

## 3. Generators

Run `mvn -Dtest=GeneratorMeasurement test` to reproduce the sample and revised columns.
[GeneratorMeasurement](src/test/java/cn/edu/gtiit/game2048/GeneratorMeasurement.java)
starts a fresh `SourceOfRandomness(new Random(42))` for each generator and draws 1,000 inputs.
The sample replays `randoop-v2`. We also measured the intermediate generator from `9712e66`
with the same counters. It avoided matching the top and left neighbours on 10% of cell draws.

| Generator | Version | Side lengths seen | Full grids | Equal neighbours | Largest tile seen | 4 ways to move |
|---|---|---|---:|---:|---:|---:|
| `GridGenerator` | Sample | 4 | 35 | 973 | 16 | 992 |
| `GridGenerator` | Before (`9712e66`) | 4 | 35 | 974 | 16 | 984 |
| `GridGenerator` | Revised | 1–12 and 14 | 272 | 512 | 1,073,741,824 | 538 |
| `CellGenerator` | Sample | n/a | n/a | n/a | 2,048 | n/a |
| `CellGenerator` | Before (`1ab6b7b`) | n/a | n/a | n/a | 2,048 | n/a |
| `CellGenerator` | Revised | n/a | n/a | n/a | 1,073,741,824 | n/a |

Equal neighbours share an edge and have the same nonzero value. The earlier count of 994
compared the neighbours of a third cell with each other. That counted diagonals and tiles
two positions apart. Recounting the original sample gives 973. The direction counts use
the movement rules on the input grid, including potential merges before integer limits apply.

### Cell coverage

The sample and the [weighted generator at `1ab6b7b`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/1ab6b7b7d92c8014758ac30b5dfa297eeaf47273/src/test/java/cn/edu/gtiit/game2048/CellGenerator.java)
both stopped at 2,048. Changing the weights made 1,024 and 2,048 more frequent but
left 19 valid powers of two out of reach. Each column below counts 1,000 draws with seed 42.

| Cell value | Sample | Before | Revised |
|---|---:|---:|---:|
| Empty | 220 | 152 | 110 |
| 2 | 65 | 104 | 106 |
| 4 through 512 | 588 | 480 | 106 |
| 1,024 | 73 | 112 | 101 |
| 2,048 | 54 | 152 | 118 |
| 2¹² through 2²⁸ | 0 | 0 | 235 |
| 2²⁹ | 0 | 0 | 117 |
| 2³⁰ | 0 | 0 | 107 |

The [revised generator](src/test/java/cn/edu/gtiit/game2048/CellGenerator.java)
uses 40% of draws to choose an exponent uniformly from 1 through 30. It gives each of
six cases a further 10% of draws. These cover empty cells, the smallest tile, the pair
of values around the win threshold (1,024 and 2,048), and the two largest tiles.
Two 2²⁹ tiles can merge into 2³⁰, while merging two 2³⁰ tiles must fail. The measurement
checks that every generated cell satisfies `repOK()` and that the sample contains all
31 legal values. We observed 459 tiles above 2,048.

### Board coverage

The two earlier generators could only produce 4 × 4 grids containing 0, 2, 4, 8 or 16.
In the sample, every full grid still had a merge. The revised generator produced 174
blocked full grids and 98 full grids with a pair. It also produced 27 grids where one
move could win. The categories below can overlap. Each grid counts at most once per row.

| Metric | Sample | Before | Revised |
|---|---:|---:|---:|
| Distinct cell values, including zero | 5 | 5 | 31 |
| Distinct layouts, ignoring the seed | 1,000 | 1,000 | 941 |
| Empty grid | 0 | 0 | 51 |
| Exactly one tile | 0 | 0 | 90 |
| Exactly one empty cell | 103 | 107 | 160 |
| Losing (full with no equal neighbours) | 0 | 0 | 174 |
| Full with equal neighbours | 35 | 35 | 98 |
| Equal tiles separated only by empty cells | 440 | 463 | 162 |
| Run of at least three equal tiles after sliding | 439 | 390 | 139 |
| Run of at least four equal tiles after sliding | 60 | 42 | 49 |
| Below 2,048 with a pair of 1,024s after sliding | 0 | 0 | 27 |
| Winning (maximum ≥ 2,048) | 0 | 0 | 386 |
| Maximum exactly 2,048 | 0 | 0 | 82 |
| Contains 2³⁰ | 0 | 0 | 155 |
| Pair of 2³⁰ tiles after sliding | 0 | 0 | 38 |
| At least one move exceeds the tile or score range | 0 | 0 | 39 |

| Movable directions by the rules | 0 | 1 | 2 | 3 | 4 |
|---|---:|---:|---:|---:|---:|
| Sample | 0 | 0 | 1 | 7 | 992 |
| Before | 0 | 0 | 2 | 14 | 984 |
| Revised | 225 | 49 | 99 | 89 | 538 |

The 225 grids with zero moves include 51 empty grids. Only the other 174 are losing.
Repeated layouts are expected when targeting empty and small boards. The revised sample
contained 40 grids of size 1, 126 of size 2, 117 of size 3, 381 of size 4, 123 of size 5,
101 of size 6 and 112 larger grids. The test also prints the full distributions of side
lengths, maxima, empty counts and cell values. The cell histogram counts all 21,725 positions.

### Generation and shrinking

[GridGenerator](src/test/java/cn/edu/gtiit/game2048/GridGenerator.java) favours small sizes.
For 10% of size draws it starts at 7 and repeatedly adds one on a fair coin flip, so larger
sizes remain possible. Each pattern gets enough space to fit. The generator chooses among
the following cases.

| Share of draws | Construction |
|---:|---|
| 15% | Choose each position independently and uniformly from zero and the powers 2¹ through 2³⁰. |
| 25% | Insert a randomly oriented merge pattern such as `[v, 0, v]`, triples, quadruples, `[v, v, 2v]` or pairs near the win and integer limits. |
| 15% | Generate an empty board, a single tile or a filled edge that can slide only one way. |
| 20% | Generate a blocked board, a full board or one with exactly one empty cell. |
| 25% | Vary the empty probability from 10% to 90% and sometimes insert 2,048 or 2³⁰. |

The shrinker keeps the seed, tries smaller squares from all four corners, halves larger
tiles together to preserve equal pairs, then tries clearing or halving individual cells.
Each candidate has a smaller side length or a smaller sum. The empty 1 × 1 grid is terminal.

### Movement checks

[Boards.axisMoves](src/test/java/cn/edu/gtiit/game2048/Boards.java) counts shifts and
merges independently of the game implementation. A run of length `k` contributes
`floor(k / 2)` merges in either direction. We calculate the points in a `long` because
even one pair of 2³⁰ tiles exceeds the range of an `int`. One additional grid exceeded
the score range through multiple smaller merges.

For the 961 grids where all four results fit, we called `Board.move` on a fresh board for
each direction. We compared the number of moves that returned `true` with the count
predicted by `Boards.axisMoves`, then replayed the same sample after the [leftward merge fix](#leftward-merges).
With QuickCheck seed 42, a separate check of points earned by moving left shrank a
9 × 9 failure to `[[0, 0], [1024, 1024]]`.

| Measurement | Before (`c3cbb77`) | After the fix |
|---|---:|---:|
| Grids where all four moves change the board (expected 511) | 504 | 511 |
| Grids with an incorrect number of possible moves | 23 | 0 |

The original sum check for right moves shrank a 7 × 7 failure to
`[[1073741824, 1073741824], [0, 0]]` with the same seed. Originally the merged tile was
−2,147,483,648. After the [constructor fix](#minimum-integer-input), the merge throws
`IllegalArgumentException`. The [sum property](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L33)
now checks the points earned on success. It also checks that both [tile overflow](#tile-overflow)
and [score overflow](#score-overflow) preserve the cells, score and invariant.

## 4. Properties

| Class | Property | Kind | What it checks | Findings |
|---|---|---|---|---|
| `Cell` | [`everyPowerOfTwoFromTwoUpIsAValidTile`](src/test/java/cn/edu/gtiit/game2048/CellProperties.java#L24) | Invariant | Powers from 2¹ to 2³⁰ round-trip through the constructor and satisfy the invariant. | None. |
| `Cell` | [`constructorRejectsValuesWithSignBitSet`](src/test/java/cn/edu/gtiit/game2048/CellProperties.java#L32) | Invalid input | The constructor must throw `IllegalArgumentException` when the sign bit of a generated cell value is set. | Setting the sign bit of 0 exposed the [minimum integer case](#minimum-integer-input). |
| `Cell` | [`canMergeWithIsSymmetric`](src/test/java/cn/edu/gtiit/game2048/CellProperties.java#L40) | Symmetry | Swapping the two cells preserves the merge decision. | None. |
| `Cell` | [`canMergeWithIsFalseForEmptyCells`](src/test/java/cn/edu/gtiit/game2048/CellProperties.java#L45) | Postcondition | An empty cell cannot merge in either argument position. | The original property discarded empty cells. |
| `Cell` | [`canMergeWithIsTrueForEqualNonEmptyCells`](src/test/java/cn/edu/gtiit/game2048/CellProperties.java#L51) | Postcondition | Equal nonempty tiles satisfy the matching rule. | None. |
| `Cell` | [`canMergeWithIsFalseForUnequalNonEmptyCells`](src/test/java/cn/edu/gtiit/game2048/CellProperties.java#L57) | Postcondition | Unequal nonempty tiles cannot merge. | None. |
| `Cell` | [`mergeWithProducesCorrectValue`](src/test/java/cn/edu/gtiit/game2048/CellProperties.java#L64) | Postcondition | A matching pair doubles in value. Two maximum tiles must raise `IllegalArgumentException`. | None. |
| `Board` | [`movesKeepTheSumOfTheTiles` (extended sample)](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L33) | Invariant | Preserve the tile sum and award the expected points on success. Keep the board unchanged on overflow. | Detected a stale maximum after a rightward merge, [partial updates](#tile-overflow) and a [negative score](#score-overflow). |
| `Board` | [`constructorMaintainGivenBoard`](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L64) | Postcondition | The constructed board preserves the input size and values and satisfies the invariant. | None. |
| `Board` | [`moveLeftMergesTwo1024TilesInto2048`](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L77) | Postcondition | Postcondition on the row, score and return value after moving two adjacent 1,024 tiles left | The two tiles stayed separate and the score remained 0 ([#11](#leftward-merges)). |
| `Board` | [`moveBoard`](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L96) | Consistency | After moving twice in one direction, the second return value agrees with comparison to a valid copy made after the first move. | After replacing the custom direction generator, the copy check detected #9 on [replay](#6-which-technique-found-which-bug). |
| `Board` | [`computerPlacement`](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L107) | Postcondition | A successful placement changes one empty cell. A failed placement leaves all cells untouched. | Detected #8 on [replay](#6-which-technique-found-which-bug) with exactly one empty cell. |
| `Board` | [`winningBoard`](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L128) | Consistency | The win query agrees with the presence of a tile worth at least 2,048. | The old property rejected `[[4096]]`. |
| `Board` | [`losingBoard`](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L139) | Consistency | A full grid with no equal neighbours is blocked in all four directions. | The old property rejected `[[2048]]`. |
| `Board` | [`notFullImpliesMovableNonLosing`](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L155) | Consistency | A non-full board is never lost. The number of successful moves agrees with the representable directions. | The old property required an empty board to move. |
| `Board` | [`getEmptyPositionsCountAll`](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L178) | Consistency | The position count equals the number of zeroes in the grid. | None. |
| `Board` | [`moveBoardMulti`](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L192) | Sequence | Check the invariant, return value, score and tile sum after each step of a sequence, including unchanged and rejected moves. | The custom sequence generator failed to start. The old loop also stopped at the first unchanged move. |
| `Board` | [`movingLeftMirrorsMovingRight`](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L201) | Metamorphic | Metamorphic relation between a left move and a right move on the horizontally mirrored grid. The resulting grids must mirror each other, with equal scores and return values. | On `db560ae`, the right board failed `repOK()` (#10). On `9c08050`, the grids differed after a missed left merge (#11). The property passed after both fixes. |
| `Board` | [`setCellKeepsEmptyCountConsistent`](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L230) | Invariant | The empty count must agree with the grid after each write, including repeated writes to an occupied or empty cell. | [The cached count](#empty-count-after-setcell) stayed unchanged when a tile filled an empty cell. |
| `Board` | [`setCellKeepsMaximumConsistent`](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L244) | Invariant | The maximum must stay the same while a tied tile remains, fall when the last maximum is removed and reach zero when the board is empty. | [The cached maximum](#maximum-after-setcell) stayed too high after the last largest tile was cleared. |
| `Board` | [`equalityDistinguishesCopiesFromOtherTypes`](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L262) | Consistency | A copy satisfies the invariant, compares equal in both directions and has the same hash code. The source `Grid` must compare unequal to the board. | The old cast in #7 threw `ClassCastException` on [replay](#6-which-technique-found-which-bug). |

## 5. Bugs found

| Issue | Summary | Class and method | Found by (Randoop, property, unit test) | Regression test |
|---|---|---|---|---|
| [#7](https://github.com/Ranzeplay/gtiit-se-seminar-testing/issues/7) | Comparing a board with an object of another type threw `ClassCastException`. | [`Board.equals`](src/main/java/cn/edu/gtiit/game2048/Board.java#L755) | Randoop v1 exception review and Lab 1 unit test | [`BoardTest.boardIncomparability`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L356) |
| [#8](https://github.com/Ranzeplay/gtiit-se-seminar-testing/issues/8) | Tile placement excluded the last empty cell and threw `IllegalArgumentException` when it was the only one left. | [`Board.addRandomTile`](src/main/java/cn/edu/gtiit/game2048/Board.java#L683) | Randoop v1 exception review and unit tests | [`oneByOneBoardAddsOnlyOneRandomTile`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L728), [`addRandomTileCanSelectLastEmptyPosition`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L1042) |
| [#9](https://github.com/Ranzeplay/gtiit-se-seminar-testing/issues/9) | Copying a non-empty board left `maxValue` at 0. | [`Board(Board)`](src/main/java/cn/edu/gtiit/game2048/Board.java#L173) | All five Randoop v2 error tests and a unit test | [`BoardTest.repOKAcceptsCopyOfNonEmptyBoard`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L998) |
| [#10](https://github.com/Ranzeplay/gtiit-se-seminar-testing/issues/10) | A rightward merge left `maxValue` below the new maximum. | [`Board.moveRight`](src/main/java/cn/edu/gtiit/game2048/Board.java#L523) | JUnit-Quickcheck, [`movesKeepTheSumOfTheTiles`](src/test/java/cn/edu/gtiit/game2048/BoardProperties.java#L33) | [`BoardTest.moveRightUpdatesMaximumAfterMerge`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L1059) |
| [#11](https://github.com/Ranzeplay/gtiit-se-seminar-testing/issues/11) | A left move skipped pairs of equal tiles worth 1,024 or more. | [`Board.moveLeft`](src/main/java/cn/edu/gtiit/game2048/Board.java#L496) | [Move counts and a property checking points earned](#movement-checks) | [`BoardTest.moveLeftCreatesWinningTile`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L1071) |
| [#12](https://github.com/Ranzeplay/gtiit-se-seminar-testing/issues/12) | The constructor accepted `Integer.MIN_VALUE` and created an invalid cell. | [`Cell(int)`](src/main/java/cn/edu/gtiit/game2048/Cell.java#L44) | Boundary check and QuickCheck property | [`CellTest.constructorRejectsIntegerMinValue`](src/test/java/cn/edu/gtiit/game2048/CellTest.java#L82) |
| [#13](https://github.com/Ranzeplay/gtiit-se-seminar-testing/issues/13) | Filling or clearing a cell left `emptyCount` unchanged. | [`Board.setCell`](src/main/java/cn/edu/gtiit/game2048/Board.java#L300) | Boundary check and QuickCheck property | [`BoardTest.setCellUpdatesEmptyCountWhenFillingLastSpace`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L1083) |
| [#14](https://github.com/Ranzeplay/gtiit-se-seminar-testing/issues/14) | Replacing the only largest tile with a smaller one left `maxValue` too high. | [`Board.setCell`](src/main/java/cn/edu/gtiit/game2048/Board.java#L307) | Boundary check and QuickCheck property | [`BoardTest.setCellLowersMaximumWhenReplacingOnlyLargestTile`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L1093) |
| [#15](https://github.com/Ranzeplay/gtiit-se-seminar-testing/issues/15) | A rejected merge could leave part of a move on the board. | [All four move methods](src/main/java/cn/edu/gtiit/game2048/Board.java#L476-L672) | QuickCheck and boundary tests | [`moveLeftPreservesBoardOnTileOverflow`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L1103), [`tileOverflowDoesNotCommitEarlierLines`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L1118) |
| [#16](https://github.com/Ranzeplay/gtiit-se-seminar-testing/issues/16) | Valid merges could make the accumulated score negative. | [`Board.recordMerge` and `applyMove`](src/main/java/cn/edu/gtiit/game2048/Board.java#L655-L672) | Generator measurements, QuickCheck and boundary tests | [`scoreOverflowPreservesBoard`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L1136), [`scoreOverflowIncludesPointsFromEarlierMoves`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L1148) |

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
score and cells. Even [`getMaxValue()`](src/main/java/cn/edu/gtiit/game2048/Board.java#L385)
returned 2 because it scanned the grid. The [one-line fix](src/main/java/cn/edu/gtiit/game2048/Board.java#L179)
copies `other.maxValue`. The reduced JUnit test and all five Randoop v2 error tests
failed on `48650de` and passed with the fix.

**Rightward merge.** In a Phase 2 run, JUnit-Quickcheck generated a right move that merged
two 16s into 32. The tile sum stayed at 88, so the sum assertion passed. The next assertion,
`board.repOK()`, failed because the cached maximum was still 16. We reduced the input to
a 2 × 2 board with rows `[2, 2]` and `[0, 0]`. After the move, the debugger showed a score
of 4 and three empty cells, but `maxValue` was 2 while `actualMaxValue` was 4. The
[fix](src/main/java/cn/edu/gtiit/game2048/Board.java#L657) updates the maximum on each merge.
The reduced example and both previously failing Quickcheck inputs passed with this change.

### Leftward merges

On `[[0, 0], [1024, 1024]]`, `moveLeft()` returned `false` and left the score at 0.
The board still passed `repOK()` and the tile sum was unchanged. Checking the resulting
row and score exposed the missed merge.

Only `moveLeft()` had an [extra condition](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/c3cbb774bf89e3fab36032833dfa5452cb86d3ef/src/main/java/cn/edu/gtiit/game2048/Board.java#L487-L488)
after `canMergeWith()`. It required `value < WINNING_VALUE / 2`. The strict cutoff was
1,024, so 512 was the largest tile it would merge. The [game allows play to continue after a win](src/main/java/cn/edu/gtiit/game2048/MainCLI.java#L39-L42).
[Removing the condition](https://github.com/Ranzeplay/gtiit-se-seminar-testing/commit/72b88cc67a3962b8b7d95e789d561d7401869cee)
lets all four directions use the same rule for equal tiles.

The property places two adjacent 1,024 tiles at random positions in an otherwise empty
4 × 4 board. It failed on `c3cbb77` and passed after the fix. We also replayed two 2 × 2
boards with an empty top row. Both moves now return `true` and leave valid winning boards.

| Bottom row before moving left | Old result | Fixed result | Points earned after the fix |
|---|---|---|---:|
| `[1024, 1024]` | `[1024, 1024]` | `[2048, 0]` | 2,048 |
| `[2048, 2048]` | `[2048, 2048]` | `[4096, 0]` | 4,096 |

### Minimum integer input

The original test used −5, which has several bits set. In the debugger, the constructor
received −2,147,483,648 and `Integer.bitCount(value)` returned 1 because only the sign
bit was set. Execution went straight to `this.value = value`, creating a cell that failed
`repOK()`. The constructor now accepts zero and rejects every other value below 2 before
counting bits. Both the property and the reduced JUnit test failed on `b569051` and passed
with this change.

### Empty count after setCell

We filled the only empty cell on a 1 × 1 board with a 2. The grid scan in
`getEmptyPositions()` correctly returned an empty set, but `repOK()` failed.
At the comparison in `repOK()`, the debugger showed `emptyCount = 1` and
`actualEmptyCount = 0`. Both maximum values were 2.

The [old setter](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/ad0c3f664cbfd9d7af2285e238901b81d9bb75af/src/main/java/cn/edu/gtiit/game2048/Board.java#L300-L308)
overwrote the cell without adjusting the count. The [fix](https://github.com/Ranzeplay/gtiit-se-seminar-testing/commit/9b8bf9691b88e17684c77744d1ec65414b706a88)
saves the old cell before writing.
Filling a space subtracts one, clearing a tile adds one, and other writes leave the count
unchanged. The property keeps the largest tile in an adjacent cell to isolate the count.
Both tests failed on `ad0c3f6` and passed after the fix.

### Maximum after setCell

Replacing 4 with 2 on a 1 × 1 board kept both empty counts at zero. The getter
returned 2 because it scanned the grid. In the debugger, `repOK()` compared
`maxValue = 4` with `actualMaxValue = 2` and returned `false`.

The [old setter](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/9b8bf9691b88e17684c77744d1ec65414b706a88/src/main/java/cn/edu/gtiit/game2048/Board.java#L310)
used `Math.max` on the cached maximum and the replacement, so the cache could only
stay the same or increase. When a write lowers a tile that held the maximum, the
setter now [recomputes both cached values](src/main/java/cn/edu/gtiit/game2048/Board.java#L309)
from the updated grid. This also handles ties. Other writes still take constant time.

The property and the reduced JUnit test both failed on `9b8bf96` and passed after
[the fix](https://github.com/Ranzeplay/gtiit-se-seminar-testing/commit/b904d2b1f044f2a9eee3382a44e91bf8a18d2f76).
We also checked all 31,104 single-cell replacements on 2 × 2 boards using
0, 2, 4, 8, 2,048 and 2³⁰ as both initial and replacement values. Each result had
the expected cells, maximum, empty count and score, and passed `repOK()`.

### Tile overflow

Moving `[2, 2, M, M]` left on an otherwise empty 4 × 4 board, with `M = Cell.MAX_VALUE`,
exposed a partial update. At the [second merge](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/b904d2b1f044f2a9eee3382a44e91bf8a18d2f76/src/main/java/cn/edu/gtiit/game2048/Board.java#L497-L514),
`jdb` showed 4 points and 13 cached empty cells. The exception prevented the row from
being written, so the grid still had 12 empty cells. If the overflow came in a later
line, earlier lines had already changed and `repOK()` could still pass.

All four directions now compute the move on the existing copy and [apply it](src/main/java/cn/edu/gtiit/game2048/Board.java#L661)
only after every line succeeds. We replayed all four directions on each of the 1,000
grids from seed 42. Of the 76 moves that overflowed a tile, 45 changed cells or score
on `b904d2b` and two failed `repOK()`. After the fix, all 76 threw the expected exception
and left the board unchanged and valid.

### Score overflow

On a 2 × 2 board filled with 2²⁹, each of the two merges produces a valid 2³⁰ tile.
At [line 652 on `96785d0`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/96785d0a2ab7e36531f98594a7c5be3d7db81758/src/main/java/cn/edu/gtiit/game2048/Board.java#L651-L655),
`jdb` showed the second addition changing the score from 1,073,741,824 to −2,147,483,648.
The move returned `true` and `repOK()` failed. A 2 × 2 board filled with 2²⁸ reproduced
the same overflow across two moves, first left and then up.

The public score is an `int`. [Each move now accumulates its points in a `long`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/commit/53b9435076852e908da3df07c5a10660f66b6613).
After all tile merges succeed, [`Math.toIntExact`](src/main/java/cn/edu/gtiit/game2048/Board.java#L663)
checks the previous score plus those points. An unrepresentable total raises
`ArithmeticException` before the board changes. A tile overflow still raises
`IllegalArgumentException`, even when earlier merges would have overflowed the score.

We replayed the 1,000 grids from seed 42 in all four directions. The 430th grid earned
2,147,876,864 points moving up or down. Those two checks failed on `96785d0`. After
the fix, all 3,922 ordinary moves, 76 tile overflows and two score overflows passed.

## 6. Which technique found which bug

| Bug (issue) | Your Lab 1 tests | Randoop without repOK | Randoop with repOK | Your properties |
|---|---|---|---|---|
| Cross-type equality (#7) | yes | yes, by reviewing expected exceptions | yes, by reviewing expected exceptions | Only the new equality property caught it on replay. |
| Last empty cell (#8) | yes | yes, by reviewing expected exceptions | yes, by reviewing expected exceptions | Yes on replay. `computerPlacement` threw when one space remained. |
| Missing maximum in a copy (#9) | no | no | yes, all five error tests | Yes on replay. `moveBoard` checked the copy with `repOK()`. |
| Stale maximum after a rightward merge (#10) | no | no | no | yes, the sample property's `repOK()` assertion |
| Missed leftward merges ([#11](#leftward-merges)) | no | no | no | yes, checking the resulting row and points for two 1,024 tiles |
| [Minimum integer input](#minimum-integer-input) | no | no | no | yes, setting the sign bit of an empty cell |
| [Empty count after setCell](#empty-count-after-setcell) | no | no | no | yes, checking `repOK()` after each replacement |
| [Maximum after setCell](#maximum-after-setcell) | no | no | no | yes, lowering one maximum and clearing the other |
| [Tile overflow](#tile-overflow) | no | no | no | yes, checking the cells, score and invariant after a rejected merge |
| [Score overflow](#score-overflow) | no | no | no | yes, comparing the expected points with the range of an `int` |

We found #7–#9 before writing these properties. To measure what the properties could
detect, we made three separate copies of `Board.java` from `1ab6b7b` and reversed one
fix in each. This kept the other fixes in place.

- **#7.** All 13 earlier board properties passed with the old cast. They only compared
  boards to other boards. We added a comparison with the input `Grid`. This was the
  only property to fail in the rerun, and it passed with the type check restored.
- **#8.** We called `computerPlacement` on the 1,000 grids from seed 42. All 160 grids
  with exactly one empty cell triggered `nextInt(0)`. The property cannot tell whether
  the last position is reachable when several positions are empty. The seeded unit
  test [covers that case](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L1042).
- **#9.** On the same grids, `moveBoard(grid, LEFT)` failed the copy invariant on all
  949 nonempty boards. The 51 empty boards already had a maximum of zero. With the
  fixes in place, both 1,000-grid replays passed.

## 7. Regression (Phase 5)

### Phase 2 tests on the fixed code

We ran `mvn test -Prandoop` on [`0161eb3`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/commit/0161eb3b8dc9fc19714a4c3340b242078b515d21)
with the [original Phase 2 tests](https://github.com/Ranzeplay/gtiit-se-seminar-testing/tree/18937d10a5062753a9287a671484f511e136bac8/src/randoop/java/randoopTests) unchanged.
Of the 101 regression tests, **91 passed and 10 failed**. All five error tests and
all 154 other tests passed. Both groups of failures came from old tests that expected
exceptions. The corrected methods returned normally, so the tests reached their own
`Assert.fail()` calls.

| Cause | Failing methods in `RegressionTest0` | Count | Classification and evidence |
|---|---|---:|---|
| [#7](https://github.com/Ranzeplay/gtiit-se-seminar-testing/issues/7) · Comparing a board with another type | [`test007`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/18937d10a5062753a9287a671484f511e136bac8/src/randoop/java/randoopTests/RegressionTest0.java#L88-L100), `test026`, `test032`, `test034`, `test049`, `test066`, `test068`, `test071`, `test101` | 9 | **Frozen bug.** The old cast threw `ClassCastException`. The [type check](https://github.com/Ranzeplay/gtiit-se-seminar-testing/commit/2439a93dd109d0d6fcd7695f5e2840f8bea924fa) makes `equals` return `false`, as the equality contract requires. |
| [#8](https://github.com/Ranzeplay/gtiit-se-seminar-testing/issues/8) · Constructing `new Board(1, 0L)` | [`test098`](https://github.com/Ranzeplay/gtiit-se-seminar-testing/blob/18937d10a5062753a9287a671484f511e136bac8/src/randoop/java/randoopTests/RegressionTest0.java#L1769-L1779) | 1 | **Frozen bug.** The old code called `nextInt(0)` and threw `IllegalArgumentException`. The [corrected bound](https://github.com/Ranzeplay/gtiit-se-seminar-testing/commit/48650de8f8f2f11d6016f29517b986f64cb063cc) lets the constructor fill the only cell. A 1 × 1 board is valid. |

We replayed the two examples directly. In `test007`, comparing the board with the
character `'#'` returned `false`. In `test098`, the board held one 2, had score 0
and passed `repOK()`. The 10 failures therefore revealed **no new regressions**.
The hand-written tests
[`boardIncomparability`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L356)
and [`oneByOneBoardAddsOnlyOneRandomTile`](src/test/java/cn/edu/gtiit/game2048/BoardTest.java#L728)
check the required outcomes directly.

### New regression suite

The [new suite](src/randoop/java/randoopTests/RegressionTest.java) contains
**995 regression tests** from 2,000 generated sequences. Randoop produced no error tests.
The original Phase 5 run passed all 1,149 tests. After we added the equality property,
`mvn test` passed 155 tests and `mvn test -Prandoop` passed **1,150 tests** with zero
failures, errors or skips. The generated suite still contributes 500 tests in
`RegressionTest0` and 495 in `RegressionTest1`.

The new suite checks both corrected behaviours. [`test039`](src/randoop/java/randoopTests/RegressionTest0.java#L1023-L1043)
asserts that comparing a board with the character `'a'` returns `false`.
[`test415`](src/randoop/java/randoopTests/RegressionTest0.java#L12730-L12736)
reuses the exact input from the old `test098`, `new Board(1, 0L)`, and checks that
the largest tile is 2.

#### Reproducing the run

With the project defaults, Randoop 4.3.4 generated 1,573 sequences before its
100-second limit. All 780 regression tests from that run passed in JUnit 4.13.2.

To reach the 2,000-sequence target, we removed the overall time limit. With seeds 0
and 7, Randoop reused the winning value as the size in `new Board(2048, seed)`.
Constructing a board with 4,194,304 cells triggered Randoop's separate 10-second
inactivity check. For the final run we omitted the `Board.WINNING_VALUE` field
from generation and kept the same methods, constructors, literals and invariant
checks. The following command reproduces the generation settings.

```bash
scripts/run-randoop.sh --randomseed=0 --deterministic=true --time-limit=0 \
    --omit-field=cn.edu.gtiit.game2048.Board.WINNING_VALUE --progressintervalsteps=100
```

## 8. Reflection

1. Which bugs did Randoop find without `repOK()`? Which ones only with it? Why could the others escape it?

   Reviewing expected exceptions in both runs exposed cross-type equality and the last-empty-cell
   bug. Only the second run checked the cached maximum on copies. Some generated sequences
   moved right, but none produced a rightward merge that raised the maximum and failed the check.
   The sample property reached that case by starting with a grid containing equal neighbours.

2. Which bugs did only your properties find? What did the property, or the generator, need for that?

   The stale maximum required a merge that raised the largest tile and a check of `repOK()`.
   The missed leftward merge required larger tiles. The original grid generator stopped at 16,
   so we added [pairs of 1,024 and 2,048](src/test/java/cn/edu/gtiit/game2048/GridGenerator.java#L131-L132).
   A skipped merge preserves the tile sum, which is why we also checked the row and score.
   Checking `repOK()` after each `setCell` exposed stale counts and maxima. A sign-bit
   check on the empty cell reached `Integer.MIN_VALUE`. Large pairs and a score computed
   in `long` let us distinguish a tile overflow from several valid merges whose points
   exceeded the score limit.

3. Did a generator change make a property fail that had passed before? What did your measurements show?

   Yes. The original grid generator stopped at 16. The revised sample included 155 boards
   containing 2³⁰. A rightward merge of two such tiles broke the original sum property.
   The [movement checks](#movement-checks) also exposed missed merges at the winning threshold.

4. Did one of your properties turn out to be wrong? How did you notice?

   Yes. QuickCheck reduced three failures to single-cell boards. On `[[4096]]` we had
   checked for exactly 2,048. On `[[2048]]` the player had reached the target and also
   had no legal move. On `[[0]]` there was space but no tile to slide. We now check
   winning and losing independently and compare the possible moves with the input grid.

5. Which technique would you use first on similar code, and why?

   We would start with property-based tests that check `repOK()` after each operation
   and predict the score from the input. Skipping a merge of two 1,024 tiles left
   both the invariant and the tile sum intact, but the missing 2,048 points exposed
   the error. We would then use Randoop to try call sequences and argument types we
   had overlooked, and review the exceptions it recorded as expected.
