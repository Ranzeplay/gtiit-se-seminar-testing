package cn.edu.gtiit.game2048;

import cn.edu.gtiit.game2048.Board.Direction;
import com.pholser.junit.quickcheck.From;
import com.pholser.junit.quickcheck.Property;
import com.pholser.junit.quickcheck.generator.GenerationStatus;
import com.pholser.junit.quickcheck.generator.Generator;
import com.pholser.junit.quickcheck.generator.InRange;
import com.pholser.junit.quickcheck.random.SourceOfRandomness;
import com.pholser.junit.quickcheck.runner.JUnitQuickcheck;
import org.junit.runner.RunWith;

import static cn.edu.gtiit.game2048.Boards.sum;
import static cn.edu.gtiit.game2048.Boards.values;
import static org.junit.Assert.*;
import static org.junit.Assume.assumeFalse;
import static org.junit.Assume.assumeTrue;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/**
 * Sample properties of {@link Board}. Add your own properties here (Lab 2).
 *
 * <p>Properties receive a {@link Grid}, not a board, and build a new board from it with
 * {@link Grid#toBoard()}. A property may then change its board freely: the generated grid
 * stays as it was, which junit-quickcheck needs in order to shrink it.
 */
@RunWith(JUnitQuickcheck.class)
public class BoardProperties {

    /**
     * Enums such as {@link Direction} need no generator: junit-quickcheck picks a constant.
     */
    @Property
    public void movesKeepTheSumOfTheTiles(@From(GridGenerator.class) Grid grid, Direction direction) {
        int[][] cells = grid.cells();
        boolean horizontal = direction == Direction.LEFT || direction == Direction.RIGHT;
        Boards.AxisMoves moves = Boards.axisMoves(cells, horizontal);
        Board board = grid.toBoard();
        if (!moves.representable()) {
            Class<? extends RuntimeException> expected = moves.largestPair() == Cell.MAX_VALUE
                    ? IllegalArgumentException.class : ArithmeticException.class;
            assertThrows(expected, () -> board.move(direction));
            assertArrayEquals(cells, values(board));
            assertEquals(0, board.getScore());
        } else {
            board.move(direction);
            assertEquals(moves.points(), board.getScore());
        }
        assertEquals(sum(cells), sum(values(board)));
        assertTrue(board.repOK());
    }

    // TODO (Lab 2): add your own properties of Board.
    @Property
    public void constructorMaintainGivenBoard(@From(GridGenerator.class) Grid grid) {
        Board board = Board.of(grid.cells());

        assertTrue(board.repOK());
        assertEquals(board.getSize(), grid.size());
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                assertEquals(grid.cells()[i][j], board.getCell(i, j).getValue());
            }
        }
    }

    @Property
    public void moveLeftMergesTwo1024TilesInto2048(
            @InRange(minInt = 0, maxInt = 3) int row,
            @InRange(minInt = 0, maxInt = 2) int col) {
        int[][] cells = new int[4][4];
        cells[row][col] = 1024;
        cells[row][col + 1] = 1024;
        Board board = Board.of(cells);

        assertTrue(board.repOK());

        boolean changed = board.moveLeft();

        assertArrayEquals(new int[]{2048, 0, 0, 0}, values(board)[row]);
        assertTrue(changed);
        assertEquals(2048, board.getScore());
        assertTrue(board.repOK());
    }

    private static class DirectionGenerator extends Generator<Direction> {

        protected DirectionGenerator(Class<Direction> type) {
            super(type);
        }

        private static final Direction[] directions = new Direction[]{Direction.LEFT, Direction.RIGHT, Direction.UP, Direction.DOWN};

        @Override
        public Direction generate(SourceOfRandomness random, GenerationStatus status) {
            return random.choose(directions);
        }
    }

    @Property
    public void moveBoard(@From(GridGenerator.class) Grid grid, @From(DirectionGenerator.class) Direction direction) {
        Board board = grid.toBoard();
        board.move(direction);
        assertTrue(board.repOK());

        Board original = new Board(board);
        assertTrue(original.repOK());
        assertNotEquals(board.move(direction), original.equals(board));
    }

    @Property
    public void computerPlacement(@From(GridGenerator.class) Grid grid) {
        Board board = grid.toBoard();
        assertTrue(board.repOK());
        Board original = new Board(board);
        boolean state = board.addRandomTile();
        assertTrue(board.repOK());

        // Only 1 tile changed, from 0
        int changed = 0;
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                if(board.getCell(i, j) != original.getCell(i, j)) {
                    assertEquals(0, original.getCell(i, j).getValue());
                    changed++;
                }
            }
        }
        assertEquals(changed, state ? 1 : 0);
    }

    @Property
    public void winningBoard(@From(GridGenerator.class) Grid grid) {
        Board board = grid.toBoard();
        assumeTrue(board.isWinningBoard());

        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                if(board.getCell(i, j).getValue() == Board.WINNING_VALUE) {
                    return;
                }
            }
        }
        fail("Not winning formation");
    }

    @Property
    public void losingBoard(@From(GridGenerator.class) Grid grid) {
        Board board = grid.toBoard();
        assumeTrue(board.isLosingBoard());

        assertFalse(board.moveUp());
        assertFalse(board.moveDown());
        assertFalse(board.moveLeft());
        assertFalse(board.moveRight());

        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                assertNotEquals(Board.WINNING_VALUE, board.getCell(i, j).getValue());
            }
        }
    }

    @Property
    public void notFullImpliesMovableNonLosing(@From(GridGenerator.class) Grid grid) {
        Board board = grid.toBoard();
        assumeFalse(board.getEmptyPositions().isEmpty());

        assertTrue(board.moveUp() || board.moveDown() || board.moveLeft() || board.moveRight());
        assertFalse(board.isLosingBoard());
    }

    @Property
    public void getEmptyPositionsCountAll(@From(GridGenerator.class) Grid grid) {
        Board board = grid.toBoard();
        int count = 0;
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                if (board.getCell(i, j).getValue() == 0) {
                    count++;
                }
            }
        }
        assertEquals(count, board.getEmptyPositions().size());
    }

    private static class DirectionSeriesGenerator extends Generator<Direction[]> {

        protected DirectionSeriesGenerator(Class<Direction[]> type) {
            super(type);
        }

        private static final Direction[] directions = new Direction[]{Direction.LEFT, Direction.RIGHT, Direction.UP, Direction.DOWN};

        @Override
        public Direction[] generate(SourceOfRandomness random, GenerationStatus status) {
            int amount = random.nextInt(0, 100);
            Direction[] result = new Direction[amount];
            for (int i = 0; i < amount; i++) {
                result[i] = random.choose(directions);
            }
            return result;
        }
    }

    @Property
    public void moveBoardMulti(@From(GridGenerator.class) Grid grid, @From(DirectionSeriesGenerator.class) Direction[] directions) {
        Board board = grid.toBoard();
        for (Direction direction : directions) {
            assertTrue(board.repOK());
            if(!board.move(direction)) {
                break;
            }
        }

        assertTrue(board.repOK());
    }

    @Property(trials = 500)
    public void movingLeftMirrorsMovingRight(@From(GridGenerator.class) Grid grid) {
        int[][] cells = grid.cells();
        // Mirroring preserves the pairs that merge and the total points earned.
        assumeTrue(Boards.axisMoves(cells, true).representable());
        Board left = grid.toBoard();
        Board right = Board.of(mirrorHorizontally(cells));

        boolean leftChanged = left.moveLeft();
        boolean rightChanged = right.moveRight();

        assertEquals(leftChanged, rightChanged);
        assertArrayEquals(mirrorHorizontally(values(left)), values(right));
        assertEquals(left.getScore(), right.getScore());
        assertTrue(left.repOK());
        assertTrue(right.repOK());
    }

    private static int[][] mirrorHorizontally(int[][] cells) {
        int size = cells.length;
        int[][] mirrored = new int[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                mirrored[row][size - 1 - col] = cells[row][col];
            }
        }
        return mirrored;
    }

    @Property
    public void setCellKeepsEmptyCountConsistent(@InRange(minInt = 1, maxInt = 30) int exponent) {
        int value = 1 << exponent;
        // Keep the maximum in the adjacent cell so these writes only test occupancy.
        Board board = Board.of(new int[][]{{0, value}, {0, 0}});

        for (Cell next : new Cell[]{new Cell(value), new Cell(2), Cell.EMPTY, Cell.EMPTY}) {
            board.setCell(0, 0, next);
            assertEquals(next, board.getCell(0, 0));
            assertEquals(next.isEmpty() ? 3 : 2, board.getEmptyPositions().size());
            assertTrue(board.repOK());
        }
    }

    @Property
    public void setCellKeepsMaximumConsistent(@InRange(minInt = 2, maxInt = 30) int exponent) {
        int maximum = 1 << exponent;
        Board board = Board.of(new int[][]{{maximum, maximum}, {0, 0}});

        board.setCell(0, 0, new Cell(maximum / 2));
        assertEquals(maximum, board.getMaxValue());
        assertTrue(board.repOK());

        board.setCell(0, 1, Cell.EMPTY);
        assertEquals(maximum / 2, board.getMaxValue());
        assertTrue(board.repOK());

        board.setCell(0, 0, Cell.EMPTY);
        assertEquals(0, board.getMaxValue());
        assertTrue(board.repOK());
    }
}
