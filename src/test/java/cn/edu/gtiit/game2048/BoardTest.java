package cn.edu.gtiit.game2048;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import cn.edu.gtiit.game2048.Board.Direction;
import cn.edu.gtiit.game2048.Board.Position;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sample tests for {@link Board}. Extend this class with your own tests (Phase 2).
 *
 * <p>Tip: {@link Board#of(int[][])} builds a board with exactly the cells you want and no
 * random tiles, so the expected result of a move is fully determined.
 */
@DisplayName("Board")
class BoardTest {

    /** Returns the values of all cells of a board, row by row. */
    private static int[][] valuesOf(Board board) {
        int n = board.getSize();
        int[][] values = new int[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                values[r][c] = board.getCell(r, c).getValue();
            }
        }
        return values;
    }

    @Test
    @DisplayName("Board.of creates a board with exactly the given cells and score 0")
    void ofCreatesTheGivenBoard() {
        int[][] values = {
                {2, 0, 0, 0},
                {0, 4, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 8},
        };
        Board board = Board.of(values);
        assertEquals(4, board.getSize());
        assertEquals(0, board.getScore());
        assertArrayEquals(values, valuesOf(board));
    }

    @Test
    @DisplayName("moving left merges two equal tiles and adds the new tile to the score")
    void moveLeftMergesTwoEqualTiles() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });

        boolean changed = board.moveLeft();

        assertTrue(changed);
        assertArrayEquals(new int[][]{
                {4, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());
    }

    // TODO (Phase 2): add your own tests, at least one per public method of Board.


    @Test
    void BoardInit() {
        Board board = new Board(4);
        assertEquals(4, board.getSize());
        assertEquals(0, board.getScore());
    }

    @Test
    void CopyConstructor() {
        Board board1 = new Board(4);
        Board board2 = new Board(board1);
        assertEquals(board1.getSize(), board2.getSize());
        assertEquals(board1.getScore(), board2.getScore());
        assertArrayEquals(valuesOf(board1), valuesOf(board2));
    }

    @Test
    void of() {
        int[][] values = {
                {2, 0, 0, 0},
                {0, 4, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 8},
        };
        Board board = Board.of(values);
        assertEquals(4, board.getSize());
        assertEquals(0, board.getScore());
        assertArrayEquals(values, valuesOf(board));
    }

    @Test
    void getSize() {
        Board board = new Board(4);
        assertEquals(4, board.getSize());
    }

    @Test
    void getScore() {
        Board board = new Board(4, new Random(20));
        assertEquals(0, board.getScore());
    }

    @Test
    void getCell() {
        Board board = new Board(4, new Random(20));
        assertEquals(0, board.getCell(0, 0).getValue());
        assertEquals(0, board.getCell(3, 3).getValue());
    }

    @Test
    void setCell()
    {
        Board board = new Board(4, new Random(20));
        board.setCell(0, 0, new Cell(2));
        assertEquals(2, board.getCell(0, 0).getValue());
    }

    @Test
    void getEmptyPositionsReturnsExactlyTheEmptyCells() {
        Board board = Board.of(new int[][]{
                {2, 0, 0, 0},
                {0, 4, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 8},
        });

        assertEquals(Set.of(
                new Board.Position(0, 1), new Board.Position(0, 2), new Board.Position(0, 3),
                new Board.Position(1, 0), new Board.Position(1, 2), new Board.Position(1, 3),
                new Board.Position(2, 0), new Board.Position(2, 1), new Board.Position(2, 2),
                new Board.Position(2, 3), new Board.Position(3, 0), new Board.Position(3, 1),
                new Board.Position(3, 2)
        ), board.getEmptyPositions());
    }

    @Test
    void getEmptyPositionsReturnsAnEmptySetWhenBoardIsFull() {
        Board board = Board.of(new int[][]{
                {2, 4, 8, 16},
                {32, 64, 128, 256},
                {512, 1024, 2048, 4096},
                {8192, 16384, 32768, 65536},
        });

        assertTrue(board.getEmptyPositions().isEmpty());
    }

    @Test
    void MoveInAllDirections() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });

        assertTrue(board.moveLeft());
        assertArrayEquals(new int[][]{
                {4, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());

        assertTrue(board.moveRight());
        assertArrayEquals(new int[][]{
                {0, 0, 0, 4},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());

        assertFalse(board.moveUp());
        assertArrayEquals(new int[][]{
                {0, 0, 0, 4},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());

        assertTrue(board.moveDown());
        assertArrayEquals(new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 4}}, valuesOf(board));
    }

    @Test
    void fullBoard() {
        int boardValues[][] = new int[][]{
                {32, 2, 4, 8},
                {16, 32, 64, 128},
                {256, 512, 1024, 256},
                {16, 32, 8, 4},
        };

        Board board = Board.of(boardValues);

        assertTrue(board.isFull());
        assertFalse(board.hasEmptyCells());
    }

    @Test
    void notFullBoard() {
        int boardValues[][] = new int[][]{
                {32, 2, 4, 8},
                {0, 32, 64, 128},
                {256, 512, 1024, 256},
                {16, 32, 0, 4},
        };

        Board board = Board.of(boardValues);

        assertFalse(board.isFull());
        assertTrue(board.hasEmptyCells());
    }

    @Test
    void winningBoard() {
        Board board = Board.of(new int[][] { {2048,0}, {0,0} });

        assertTrue(board.isWinningBoard());
        assertFalse(board.isLosingBoard());
    }

    @Test
    void losingBoard() {
        Board board = Board.of(new int[][] { {2,4}, {8,16} });

        assertFalse(board.isWinningBoard());
        assertTrue(board.isLosingBoard());
    }

    @Test
    void setValidCell() {
        Board board = Board.of(new int[][] { {2,4}, {8,16} });

        assertDoesNotThrow(() -> board.setCell(0, 0, new Cell(8)));
    }

    @Test
    void setCellAtNegativePosition() {
        Board board = Board.of(new int[][] { {2,4}, {8,16} });

        assertThrows(IndexOutOfBoundsException.class, () -> board.setCell(-1, 0, new Cell(8)));
        assertThrows(IndexOutOfBoundsException.class, () -> board.setCell(0, -1, new Cell(8)));
    }

    @Test
    void setCellAtPositiveOutboundedPosition() {
        Board board = Board.of(new int[][] { {2,4}, {8,16} });

        assertThrows(IndexOutOfBoundsException.class, () -> board.setCell(0, 5, new Cell(8)));
        assertThrows(IndexOutOfBoundsException.class, () -> board.setCell(5, 0, new Cell(8)));
        assertThrowsExactly(IndexOutOfBoundsException.class,
                () -> board.setCell(board.getSize(), 0, new Cell(8)));
        assertThrowsExactly(IndexOutOfBoundsException.class,
                () -> board.setCell(0, board.getSize(), new Cell(8)));
    }

    @Test
    void setInvalidCell() {
        Board board = Board.of(new int[][] { {2,4}, {8,16} });

        assertThrows(IllegalArgumentException.class, () -> board.setCell(0, 0, null));
    }

    @Test
    void getMaxValue() {
        Board board = Board.of(new int[][] { {2,4}, {8,16} });

        assertEquals(board.getMaxValue(), 16);
    }

    @Test
    void defaultBoard() {
        Board board = new Board();

        assertEquals(board.getSize(), Board.DEFAULT_SIZE);
    }

    @Test
    void negativeSizedBoard() {
        assertThrows(IllegalArgumentException.class, () -> new Board(-4));
    }

    @Test
    void zeroSizedBoard() {
        assertThrows(IllegalArgumentException.class, () -> Board.of(new int[][] {}));
    }

    @Test
    void inconsistentLengthRowBoard() {
        assertThrows(IllegalArgumentException.class, () -> Board.of(new int[][] {{2,4}, {8}}));
    }

    @Test
    void notLosingBoardWithVerticalMerge() {
        Board board = Board.of(new int[][]{
            {8, 16},
            {8, 2}
        });

        assertFalse(board.isLosingBoard());
    }

    @Test
    void notLosingBoardWithHorizontalMerge() {
        Board board = Board.of(new int[][]{
            {8, 8},
            {4, 2}
        });

        assertFalse(board.isLosingBoard());
    }

    @Test
    void failToAddRandomTileToFullBoard() {
        Board board = Board.of(new int[][]{
            {8, 4},
            {4, 2}
        });

        assertFalse(board.addRandomTile());
    }

    @Test
    void boardInequalityByNull() {
        assertFalse(Board.of(new int[][]{{0}}).equals(null));
    }

    @Test
    void boardIncomparability() {
        assertFalse(Board.of(new int[][]{{0}}).equals(Boolean.TRUE));
    }

    @Test
    void boardIdentity() {
        Board board = new Board();
        assertEquals(board, board);
    }

    @Test
    void boardInequalityByDifferentSize() {
        Board board4 = new Board(4);
        Board board5 = new Board(5);
        assertNotEquals(board4, board5);
    }

    @Test
    void boardInequalityByDifferentValue() {
        Board board1 = Board.of(new int[][]{
            {8, 4},
            {4, 2}
        });
        Board board2 = Board.of(new int[][]{
            {4, 4},
            {4, 2}
        });
        assertNotEquals(board1, board2);
    }

    @Test
    void hashCodeEqualityByIdentity() {
        Board board = new Board();
        assertEquals(board.hashCode(), board.hashCode());
    }

    @Test
    void hashCodeequality() {
        Board board1 = Board.of(new int[][]{
            {8, 4},
            {4, 2}
        });

        Board board2 = Board.of(new int[][]{
            {8, 4},
            {4, 2}
        });

        assertEquals(board1.hashCode(), board2.hashCode());
    }

    @Test
    void moveUpNotMerge() {
        int src[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 4, 0, 0 },
            { 0, 0, 2, 0 },
            { 0, 0, 0, 0 }
        };

        int dest[][] = new int[][] {
            { 0, 4, 2, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 }
        };

        Board board = Board.of(src);

        assertTrue(board.moveUp());
        assertTrue(Arrays.deepEquals(valuesOf(board), dest));
    }

    @Test
    void moveUpMerge() {
        int src[][] = new int[][] {
            { 0, 0, 4, 0 },
            { 0, 4, 4, 0 },
            { 0, 4, 4, 0 },
            { 0, 0, 0, 0 }
        };

        int dest[][] = new int[][] {
            { 0, 8, 8, 0 },
            { 0, 0, 4, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 }
        };

        Board board = Board.of(src);

        assertTrue(board.moveUp());
        assertTrue(Arrays.deepEquals(valuesOf(board), dest));
    }

    @Test
    void moveUpBlocked() {
        int src[][] = new int[][] {
            { 4, 4, 4, 4 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 }
        };

        Board board = Board.of(src);

        assertFalse(board.moveUp());
        assertFalse(board.move(Direction.UP));
    }

    @Test
    void moveUpMeta() {
        int src[][] = new int[][] {
            { 0, 0, 4, 0 },
            { 0, 4, 4, 0 },
            { 0, 4, 4, 0 },
            { 0, 0, 0, 0 }
        };

        Board board1 = Board.of(src);
        Board board2 = Board.of(src);

        assertEquals(board1.moveUp(), board2.move(Direction.UP));
    }

    @Test
    void moveDownNotMerge() {
        int src[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 4, 0, 0 },
            { 0, 0, 2, 0 },
            { 0, 0, 0, 0 }
        };

        int dest[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 },
            { 0, 4, 2, 0 }
        };

        Board board = Board.of(src);

        assertTrue(board.moveDown());
        assertTrue(Arrays.deepEquals(valuesOf(board), dest));
    }

    @Test
    void moveDownMerge() {
        int src[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 4, 4, 0 },
            { 0, 4, 4, 0 },
            { 0, 0, 4, 0 }
        };

        int dest[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 4, 0 },
            { 0, 8, 8, 0 }
        };

        Board board = Board.of(src);

        assertTrue(board.moveDown());
        assertTrue(Arrays.deepEquals(valuesOf(board), dest));
    }

    @Test
    void moveDownBlocked() {
        int src[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 },
            { 4, 4, 4, 4 }
        };

        Board board = Board.of(src);

        assertFalse(board.moveDown());
        assertFalse(board.move(Direction.DOWN));
    }

    @Test
    void moveDownMeta() {
        int src[][] = new int[][] {
            { 0, 0, 4, 0 },
            { 0, 4, 4, 0 },
            { 0, 4, 4, 0 },
            { 0, 0, 0, 0 }
        };

        Board board1 = Board.of(src);
        Board board2 = Board.of(src);

        assertEquals(board1.moveDown(), board2.move(Direction.DOWN));
    }

    @Test
    void moveRightNotMerge() {
        int src[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 4, 0, 0 },
            { 0, 0, 2, 0 },
            { 0, 0, 0, 0 }
        };

        int dest[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 0, 0, 4 },
            { 0, 0, 0, 2 },
            { 0, 0, 0, 0 }
        };

        Board board = Board.of(src);

        assertTrue(board.moveRight());
        assertTrue(Arrays.deepEquals(valuesOf(board), dest));
    }

    @Test
    void moveRightMerge() {
        int src[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 4, 4, 4 },
            { 0, 4, 4, 0 },
            { 0, 0, 0, 0 }
        };

        int dest[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 0, 4, 8 },
            { 0, 0, 0, 8 },
            { 0, 0, 0, 0 }
        };

        Board board = Board.of(src);

        assertTrue(board.moveRight());
        assertTrue(Arrays.deepEquals(valuesOf(board), dest));
    }

    @Test
    void moveRightMeta() {
        int src[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 4, 4, 4 },
            { 0, 4, 4, 0 },
            { 0, 0, 0, 0 }
        };

        Board board1 = Board.of(src);
        Board board2 = Board.of(src);

        assertEquals(board1.moveRight(), board2.move(Direction.RIGHT));
    }

    @Test
    void moveRightBlocked() {
        int src[][] = new int[][] {
            { 0, 0, 0, 4 },
            { 0, 0, 0, 4 },
            { 0, 0, 0, 4 },
            { 0, 0, 0, 4 }
        };

        Board board = Board.of(src);

        assertFalse(board.moveRight());
        assertFalse(board.move(Direction.RIGHT));
    }

    @Test
    void moveLeftNotMerge() {
        int src[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 4, 0, 0 },
            { 0, 0, 2, 0 },
            { 0, 0, 0, 0 }
        };

        int dest[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 4, 0, 0, 0 },
            { 2, 0, 0, 0 },
            { 0, 0, 0, 0 }
        };

        Board board = Board.of(src);

        assertTrue(board.moveLeft());
        assertTrue(Arrays.deepEquals(valuesOf(board), dest));
    }

    @Test
    void moveLeftMerge() {
        int src[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 4, 4, 4 },
            { 0, 4, 4, 0 },
            { 0, 0, 0, 0 }
        };

        int dest[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 8, 4, 0, 0 },
            { 8, 0, 0, 0 },
            { 0, 0, 0, 0 }
        };

        Board board = Board.of(src);

        assertTrue(board.moveLeft());
        assertTrue(Arrays.deepEquals(valuesOf(board), dest));
    }

    @Test
    void moveLeftBlocked() {
        int src[][] = new int[][] {
            { 4, 0, 0, 0 },
            { 4, 0, 0, 0 },
            { 4, 0, 0, 0 },
            { 4, 0, 0, 0 }
        };

        Board board = Board.of(src);

        assertFalse(board.moveLeft());
        assertFalse(board.move(Direction.LEFT));
    }

    @Test
    void moveLeftMeta() {
        int src[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 4, 4, 4 },
            { 0, 4, 4, 0 },
            { 0, 0, 0, 0 }
        };

        Board board1 = Board.of(src);
        Board board2 = Board.of(src);

        assertEquals(board1.moveLeft(), board2.move(Direction.LEFT));
    }

    @Test
    void moveIllegalDirection() {
        int src[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 4, 4, 4 },
            { 0, 4, 4, 0 },
            { 0, 0, 0, 0 }
        };

        Board board = Board.of(src);

        assertThrows(NullPointerException.class, () -> board.move(null));
    }

    @Test
    void constructorRejectsZeroSize() {
        assertThrows(IllegalArgumentException.class, () -> new Board(0));
    }

    @Test
    void constructorRejectsNullRandom() {
        assertThrows(NullPointerException.class, () -> new Board(4, null));
    }

    @Test
    void oneByOneBoardAddsOnlyOneRandomTile() {
        Board board = new Board(1, new Random(123));

        assertTrue(board.isFull());
        assertTrue(board.getEmptyPositions().isEmpty());
        assertTrue(board.getMaxValue() == 2 || board.getMaxValue() == 4);
        assertEquals(1, board.getSize());
    }

    @Test
    void addRandomTileCanAddA4ToAnEmptyCell() {
        Random random = new Random() {
            @Override
            public int nextInt(int bound) {
                // Produce the boundary value for generating 4 if bound is 10
                // otherwise the number is for indexing
                return bound == 10 ? 9 : 0;
            }
        };
        Board board = Board.of(new int[][]{
            {2, 0},
            {4, 8}
        }, random);

        assertTrue(board.addRandomTile());
        assertEquals(4, board.getCell(0, 1).getValue());
        assertEquals(0, board.getScore());
    }

    @Test
    void addRandomTileCanAddA2ToAnEmptyCell() {
        Random random = new Random() {
            @Override
            public int nextInt(int bound) {
                // Produce value for generating 2 if bound is 10,
                // otherwise the number is for indexing
                return bound == 10 ? 2 : 0;
            }
        };
        Board board = Board.of(new int[][]{
            {2, 0},
            {4, 8}
        }, random);

        assertTrue(board.addRandomTile());
        assertEquals(2, board.getCell(0, 1).getValue());
        assertEquals(0, board.getScore());
    }

    @Test
    void factoryRejectsNullValues() {
        assertThrows(NullPointerException.class, () -> Board.of(null));
        assertThrows(NullPointerException.class, () -> Board.of(null, new Random()));
    }

    @Test
    void factoryRejectsNullRowAndNullRandom() {
        int[][] nullRow = new int[1][];
        assertThrows(NullPointerException.class, () -> Board.of(nullRow));
        assertThrows(NullPointerException.class, () ->
                Board.of(new int[][]{{2}}, null));
    }

    @Test
    void getCellRejectsEveryOutOfBoundsSide() {
        Board board = Board.of(new int[][]{{2, 4}, {8, 16}});

        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(2, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(0, 2));
    }

    @Test
    void losingBoardDetectsVerticalMergeInLastColumn() {
        Board board = Board.of(new int[][]{
            {2, 4},
            {8, 4}
        });

        assertFalse(board.isLosingBoard());
    }

    @Test
    void toStringIncludesScoreGridAndPositionText() {
        Board board = Board.of(new int[][]{
            {2, 0},
            {0, 4}
        });

        String text = board.toString();
        assertTrue(text.startsWith("Score: 0"));
        assertTrue(text.contains("     2"));
        assertTrue(text.contains("     4"));
        assertEquals("(1, 2)", new Board.Position(1, 2).toString());
    }

    @Test
    void moveLeftWithoutMergingLeftmostCell() {
        int src[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 2, 4, 4, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 }
        };

        Board board = Board.of(src);

        assertTrue(board.moveLeft());
    }

    @Test
    void moveRightWithoutMergingRightmostCell() {
        int src[][] = new int[][] {
            { 0, 0, 0, 0 },
            { 0, 4, 4, 2 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 }
        };

        Board board = Board.of(src);

        assertTrue(board.moveRight());
    }

    @Test
    void moveDownWithMergingAtBottom() {
        int src[][] = new int[][] {
            { 0, 2, 0, 0 },
            { 0, 4, 0, 0 },
            { 0, 4, 0, 0 },
            { 0, 0, 0, 0 }
        };

        Board board = Board.of(src);

        assertTrue(board.moveDown());
    }

    @Test
    void copyConstructor() {
        Board board = Board.of(new int[][]{{2, 0}, {0, 0}});
        Board copy = new Board(board);

        board.moveDown();

        assertNotEquals(board.getCell(0, 0), copy.getCell(0, 0));
    }

    @Test
    void minimumBoardWithoutMerge() {
        int src[][] = new int[][] {
            { 0, 2 },
            { 0, 0 }
        };

        Board board = Board.of(src);

        assertTrue(board.moveDown());
    }

    @Test
    void validatePosition() {
        Board board = new Board(4);

        assertDoesNotThrow(() -> board.getCell(2, 2));
        assertDoesNotThrow(() -> board.getCell(0, 0));
        assertDoesNotThrow(() -> board.getCell(0, 3));
        assertDoesNotThrow(() -> board.getCell(3, 3));
        assertDoesNotThrow(() -> board.getCell(3, 0));

        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(0, 4));
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(4, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(4, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(4, 4));
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(-1, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(-1, 4));
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(3, 4));
    }

    @Test
    void CheckValueAfterMove() {
        Board board = Board.of(new int[][]{
            {2, 0},
            {2, 0}
        });

        assertTrue(board.moveDown());
        assertEquals(4, board.getCell(1, 0).getValue());
        assertEquals(4, board.getScore());

        Board board2 = Board.of(new int[][]{
            {2, 0},
            {2, 0}
        });

        assertTrue(board2.moveUp());
        assertEquals(4, board2.getCell(0, 0).getValue());
        assertEquals(4, board2.getScore());

        Board board3 = Board.of(new int[][]{
            {2, 2},
            {0, 0}
        });
        assertTrue(board3.moveLeft());
        assertEquals(4, board3.getCell(0, 0).getValue());
        assertEquals(4, board3.getScore());

        Board board4 = Board.of(new int[][]{
            {2, 2},
            {0, 0}
        });
        assertTrue(board4.moveRight());
        assertEquals(4, board4.getCell(0, 1).getValue());
        assertEquals(4, board4.getScore());
    }

    class ConsistentRandom extends Random {
        @Override
        public int nextInt(int bound) {
            return bound == 10 ? 9 : 2;
        }
    }

    @Test
    void consistentCellSelection() {
        Board b1 = Board.of(new int[][] {
            { 16, 32, 64, 128 },
            { 16, 32, 0, 128 },
            { 16, 0, 0, 128 },
            { 16, 32, 64, 128 },
        }, new ConsistentRandom());

        Board b2 = Board.of(new int[][] {
            { 16, 0, 64, 128 },
            { 16, 32, 0, 64 },
            { 16, 32, 0, 128 },
            { 16, 32, 64, 128 },
        }, new ConsistentRandom());

        assertTrue(b1.addRandomTile());
        assertTrue(b2.addRandomTile());

        assertEquals(b1.getCell(2, 2).getValue(), 4);
        assertEquals(b2.getCell(2, 2).getValue(), 4);
    }

    @Test
    void repOKAcceptsDefaultBoard() {
        assertTrue(new Board().repOK());
    }

    @Test
    void repOKAcceptsBoardWithCustomSize() {
        assertTrue(new Board(3).repOK());
    }

    @Test
    void repOKAcceptsBoardWithSeed() {
        assertTrue(new Board(4, 42L).repOK());
    }

    @Test
    void repOKAcceptsBoardWithRandomGenerator() {
        assertTrue(new Board(2, new Random(42)).repOK());
    }

    @Test
    void repOKAcceptsCopyOfNonEmptyBoard() {
        Board original = Board.of(new int[][]{{2}});
        assertTrue(original.repOK());
        assertTrue(new Board(original).repOK());
    }

    @Test
    void repOKAcceptsEmptyBoardFromValues() {
        Board board = Board.of(new int[][]{{0, 0}, {0, 0}});
        assertTrue(board.repOK());
    }

    @Test
    void repOKAcceptsFullBoardFromValuesAndRandomGenerator() {
        int[][] values = {{2, 4}, {8, Cell.MAX_VALUE}};
        Board board = Board.of(values, new Random(42));
        assertTrue(board.repOK());
    }

    @Test
    void repOKPreservesCellsAndScoreAfterMerge() {
        Board board = Board.of(new int[][]{{2, 2}, {0, 0}});
        board.moveLeft();
        int[][] cells = valuesOf(board);
        int score = board.getScore();

        assertTrue(board.repOK());
        assertArrayEquals(cells, valuesOf(board));
        assertEquals(score, board.getScore());
    }

    @Test
    void repOKPreservesCellsAndScoreAfterRandomTileAddition() {
        Board board = Board.of(new int[][]{{2, 0}, {0, 0}}, new Random(42));
        board.addRandomTile();
        int[][] cells = valuesOf(board);
        int score = board.getScore();

        assertTrue(board.repOK());
        assertArrayEquals(cells, valuesOf(board));
        assertEquals(score, board.getScore());
    }

    @Test
    void addRandomTileCanSelectLastEmptyPosition() {
        Random lastIndex = new Random() {
            @Override
            public int nextInt(int bound) {
                assertTrue(bound > 0);
                return bound - 1;
            }
        };
        Board board = Board.of(new int[][]{{0, 0}, {2, 4}}, lastIndex);

        assertTrue(board.addRandomTile());
        assertTrue(board.getCell(0, 0).isEmpty());
        assertFalse(board.getCell(0, 1).isEmpty());
    }

    @Test
    @DisplayName("#10 Moving right updates the cached maximum after a merge")
    void moveRightUpdatesMaximumAfterMerge() {
        Board board = Board.of(new int[][]{{2, 2}, {0, 0}});

        board.moveRight();

        assertArrayEquals(new int[]{0, 4}, valuesOf(board)[0]);
        assertEquals(4, board.getMaxValue());
        assertTrue(board.repOK(), "The cached maximum must match the merged tile");
    }

    @Test
    @DisplayName("#11 Moving left merges two 1024 tiles into the winning tile")
    void moveLeftCreatesWinningTile() {
        Board board = Board.of(new int[][]{{0, 0}, {1024, 1024}});

        boolean changed = board.moveLeft();

        assertArrayEquals(new int[]{2048, 0}, valuesOf(board)[1]);
        assertTrue(changed);
        assertEquals(2048, board.getScore());
        assertTrue(board.isWinningBoard());
    }

    @Test
    void setCellUpdatesEmptyCountWhenFillingLastSpace() {
        Board board = Board.of(new int[][]{{0}});

        board.setCell(0, 0, new Cell(2));

        assertTrue(board.getEmptyPositions().isEmpty());
        assertTrue(board.repOK(), "The cached empty count must be zero");
    }

    @Test
    void setCellLowersMaximumWhenReplacingOnlyLargestTile() {
        Board board = Board.of(new int[][]{{4}});

        board.setCell(0, 0, new Cell(2));

        assertEquals(2, board.getMaxValue());
        assertTrue(board.repOK(), "The cached maximum must drop from 4 to 2");
    }

    @Test
    void moveLeftPreservesBoardOnTileOverflow() {
        int max = Cell.MAX_VALUE;
        int[][] cells = new int[4][4];
        cells[0] = new int[]{2, 2, max, max};
        Board board = Board.of(cells);

        assertThrows(IllegalArgumentException.class, board::moveLeft);

        assertTrue(board.repOK());
        assertEquals(0, board.getScore());
        assertArrayEquals(cells, valuesOf(board));
    }

    @ParameterizedTest
    @EnumSource(Direction.class)
    void tileOverflowDoesNotCommitEarlierLines(Direction direction) {
        int max = Cell.MAX_VALUE;
        // Either axis starts with a legal merge and ends with a pair across a gap.
        Board board = Board.of(new int[][]{
                {2, 2, max},
                {2, 0, 0},
                {max, 0, max}
        });
        Board before = new Board(board);

        assertThrows(IllegalArgumentException.class, () -> board.move(direction));

        assertEquals(before, board);
        assertTrue(board.repOK());
    }

    @ParameterizedTest
    @EnumSource(Direction.class)
    void scoreOverflowPreservesBoard(Direction direction) {
        int half = Cell.MAX_VALUE / 2;
        Board board = Board.of(new int[][]{{half, half}, {half, half}});
        Board before = new Board(board);

        assertThrows(ArithmeticException.class, () -> board.move(direction));

        assertEquals(before, board);
        assertTrue(board.repOK());
    }

    @Test
    void scoreOverflowIncludesPointsFromEarlierMoves() {
        int v = Cell.MAX_VALUE / 4;
        Board board = Board.of(new int[][]{{v, v}, {v, v}});
        assertTrue(board.moveLeft());
        assertEquals(Cell.MAX_VALUE, board.getScore());
        Board before = new Board(board);

        assertThrows(ArithmeticException.class, board::moveUp);

        assertEquals(before, board);
        assertTrue(board.repOK());
        assertTrue(board.moveRight());
        assertEquals(Cell.MAX_VALUE, board.getScore());
    }

    @Test
    void tileOverflowStillRejectsAMoveThatAlsoOverflowsTheScore() {
        int max = Cell.MAX_VALUE;
        int half = max / 2;
        Board board = Board.of(new int[][]{
                {half, half, 0},
                {half, half, 0},
                {max, max, 0}
        });
        Board before = new Board(board);

        assertThrows(IllegalArgumentException.class, board::moveLeft);

        assertEquals(before, board);
        assertTrue(board.repOK());
    }
}
