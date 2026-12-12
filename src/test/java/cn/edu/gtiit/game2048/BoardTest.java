package cn.edu.gtiit.game2048;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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
        Board board = new Board(4);
        assertEquals(0, board.getScore());
    }

    @Test
    void getCell() {
        Board board = new Board(4);
        assertEquals(0, board.getCell(0, 0).getValue());
        assertEquals(0, board.getCell(3, 3).getValue());
    }

    @Test
    void setCell()
    {
        Board board = new Board(4);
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

        assertFalse(board.moveRight());
        assertArrayEquals(new int[][]{
                {4, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());

        assertFalse(board.moveUp());
        assertArrayEquals(new int[][]{
                {4, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());

        assertFalse(board.moveDown());
        assertArrayEquals(new int[][]{
                {4, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 1}}, valuesOf(board));
    }
}
