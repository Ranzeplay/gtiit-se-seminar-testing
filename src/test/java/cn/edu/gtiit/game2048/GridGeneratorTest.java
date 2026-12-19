package cn.edu.gtiit.game2048;

import com.pholser.junit.quickcheck.random.SourceOfRandomness;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class GridGeneratorTest {
    private final GridGenerator generator = new GridGenerator();
    private final SourceOfRandomness random = new SourceOfRandomness(new Random(1));

    @Test
    void sameSeedReplaysValidGridsAndBoardSeeds() {
        SourceOfRandomness replay = new SourceOfRandomness(new Random(1));
        for (int i = 0; i < 1000; i++) {
            Grid grid = generator.generate(random, null);
            Grid copy = generator.generate(replay, null);
            assertArrayEquals(grid.cells(), copy.cells());
            assertEquals(grid.seed(), copy.seed());
            assertTrue(grid.toBoard().repOK(), grid::toString);
        }
    }

    @Test
    void shrinkingKeepsSeedAndOffersSmallerBoardsAndTiles() {
        int[][] original = {{0, 0, 0}, {0, 0, 0}, {0, 8, 8}};
        Grid grid = new Grid(original, 42L);
        List<Grid> candidates = generator.shrink(random, grid);
        Set<String> layouts = new HashSet<>();
        for (Grid candidate : candidates) {
            assertEquals(grid.seed(), candidate.seed());
            assertTrue(candidate.toBoard().repOK());
            assertTrue(candidate.size() < grid.size() || Boards.sum(candidate.cells()) < Boards.sum(original));
            assertTrue(layouts.add(Arrays.deepToString(candidate.cells())));
        }
        assertArrayEquals(original, grid.cells());
        assertTrue(candidates.stream().anyMatch(g -> Arrays.deepEquals(g.cells(), new int[][]{{0, 0}, {8, 8}})));
        assertTrue(candidates.stream().anyMatch(g -> Arrays.equals(g.cells()[g.size() - 1], new int[]{0, 4, 4})));
        assertTrue(candidates.stream().anyMatch(g -> Arrays.equals(g.cells()[g.size() - 1], new int[]{0, 8, 0})));
    }

    @Test
    void smallestTileShrinksToEmptyAndThenStops() {
        List<Grid> candidates = generator.shrink(random, new Grid(new int[][]{{2}}, 0));
        assertEquals(1, candidates.size());
        Grid empty = candidates.getFirst();
        assertArrayEquals(new int[][]{{0}}, empty.cells());
        assertTrue(generator.shrink(random, empty).isEmpty());
    }

    @Test
    void distinguishesAdjacentTilesFromGapsAndDiagonals() {
        int[][] cells = {{2, 0, 2}, {4, 2, 0}, {4, 0, 0}};
        Boards.AxisMoves rows = Boards.axisMoves(cells, true);
        assertFalse(rows.adjacentPair());
        assertTrue(rows.pairAcrossGap());
        assertEquals(4, rows.points());

        Boards.AxisMoves columns = Boards.axisMoves(cells, false);
        assertTrue(columns.adjacentPair());
        assertFalse(columns.pairAcrossGap());
        assertEquals(8, columns.points());

        int[][] diagonal = {{2, 4}, {4, 2}};
        assertEquals(0, Boards.axisMoves(diagonal, true).directions());
        assertEquals(0, Boards.axisMoves(diagonal, false).directions());
    }

    @Test
    void countsSlidingAndMergingIndependently() {
        int[][] edge = {{2, 4}, {0, 0}};
        assertEquals(0, Boards.axisMoves(edge, true).directions());
        assertEquals(1, Boards.axisMoves(edge, false).directions());

        int[][] runs = {{2, 2, 2, 2}, {4, 0, 4, 4}, {2, 2, 4, 0}, {0, 0, 0, 0}};
        Boards.AxisMoves moves = Boards.axisMoves(runs, true);
        assertEquals(2, moves.directions());
        assertEquals(4, moves.longestRun());
        assertEquals(8 + 8 + 4, moves.points());
    }

    @Test
    void distinguishesMaximumTileFromTileAndScoreOverflow() {
        int half = Cell.MAX_VALUE / 2;
        int[][] toMax = {{half, half}, {0, 0}};
        assertTrue(Boards.axisMoves(toMax, true).representable());
        int[][] tileOverflow = {{Cell.MAX_VALUE, Cell.MAX_VALUE}, {0, 0}};
        assertFalse(Boards.axisMoves(tileOverflow, true).representable());
        assertTrue(Boards.axisMoves(tileOverflow, false).representable());
        int[][] scoreOverflow = {{half, half}, {half, half}};
        assertFalse(Boards.axisMoves(scoreOverflow, true).representable());
    }
}
