package cn.edu.gtiit.game2048;

import com.pholser.junit.quickcheck.random.SourceOfRandomness;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GeneratorMeasurement {
    static final int SAMPLE_COUNT = 1000;
    static final int RANDOM_SEED = 42;

    @Test
    void measureCellGenerator() {
        CellGenerator generator = new CellGenerator();
        SourceOfRandomness sampleRandom = source();
        SourceOfRandomness random = source();
        TreeMap<Integer, Integer> sample = new TreeMap<>();
        TreeMap<Integer, Integer> revised = new TreeMap<>();
        for (int i = 0; i < SAMPLE_COUNT; i++) {
            // Replay randoop-v2, which only drew a tile exponent for a nonempty cell.
            int value = sampleRandom.nextInt(0, 4) == 0 ? 0 : 1 << sampleRandom.nextInt(1, 11);
            sample.merge(value, 1, Integer::sum);
            Cell cell = generator.generate(random, null);
            assertTrue(cell.repOK(), cell::toString);
            revised.merge(cell.getValue(), 1, Integer::sum);
        }
        displayCounter("Sample CellGenerator", sample);
        displayCounter("Revised CellGenerator", revised);

        assertEquals(2048, sample.lastKey());
        Set<Integer> valid = new HashSet<>();
        valid.add(0);
        for (int exponent = 1; exponent <= 30; exponent++) {
            valid.add(1 << exponent);
        }
        assertEquals(valid, revised.keySet());
    }

    @Test
    void measureGridGenerator() {
        GridGenerator generator = new GridGenerator();
        SourceOfRandomness sampleRandom = source();
        SourceOfRandomness random = source();
        Distribution sample = new Distribution();
        Distribution revised = new Distribution();
        for (int i = 0; i < SAMPLE_COUNT; i++) {
            sample.add(sampleGrid(sampleRandom));
            revised.add(generator.generate(random, null));
        }
        sample.print("Sample GridGenerator");
        revised.print("Revised GridGenerator");

        assertEquals(Set.of(4), sample.sizes.keySet());
        assertTrue(revised.sizes.keySet().containsAll(Set.of(1, 2, 3, 4, 5, 6)));
        assertTrue(revised.sizes.lastKey() > 6);
        assertEquals(Set.of(0, 1, 2, 3, 4), revised.directions.keySet());
        assertEquals(31, revised.values.size());
        assertEquals(Cell.MAX_VALUE, revised.maxima.lastKey());
        assertTrue(revised.categories.values().stream().allMatch(count -> count > 0),
                () -> "Missing coverage in " + revised.categories);
    }

    private static SourceOfRandomness source() {
        return new SourceOfRandomness(new Random(RANDOM_SEED));
    }

    // Replay the original randoop-v2 generator including the draw for the board seed.
    private static Grid sampleGrid(SourceOfRandomness random) {
        int[] values = {0, 2, 4, 8, 16};
        int[][] cells = new int[4][4];
        for (int[] row : cells) {
            for (int c = 0; c < row.length; c++) {
                row[c] = values[random.nextInt(0, values.length - 1)];
            }
        }
        return new Grid(cells, random.nextLong());
    }

    private static class Distribution {
        final TreeMap<Integer, Integer> sizes = new TreeMap<>();
        final TreeMap<Integer, Integer> maxima = new TreeMap<>();
        final Map<Integer, Integer> empties = new TreeMap<>();
        final Map<Integer, Integer> directions = new TreeMap<>();
        final Map<Integer, Integer> representableDirections = new TreeMap<>();
        final Map<Integer, Integer> observedDirections = new TreeMap<>();
        final Map<Integer, Integer> values = new TreeMap<>();
        final Map<String, Integer> categories = new LinkedHashMap<>();
        final Set<String> layouts = new HashSet<>();
        int moveCountMismatches;

        void add(Grid grid) {
            int[][] cells = grid.cells();
            layouts.add(Arrays.deepToString(cells));
            int empty = 0;
            int max = 0;
            for (int[] row : cells) {
                for (int value : row) {
                    values.merge(value, 1, Integer::sum);
                    max = Math.max(max, value);
                    if (value == 0) {
                        empty++;
                    }
                }
            }

            Boards.AxisMoves rows = Boards.axisMoves(cells, true);
            Boards.AxisMoves columns = Boards.axisMoves(cells, false);
            boolean adjacent = rows.adjacentPair() || columns.adjacentPair();
            int run = Math.max(rows.longestRun(), columns.longestRun());
            int largestPair = Math.max(rows.largestPair(), columns.largestPair());
            sizes.merge(grid.size(), 1, Integer::sum);
            maxima.merge(max, 1, Integer::sum);
            empties.merge(empty, 1, Integer::sum);
            int ways = rows.directions() + columns.directions();
            directions.merge(ways, 1, Integer::sum);

            // Keep the original move-return histogram alongside the rule-based counts.
            // Compare all four directions only when each result fits in a Board.
            boolean fits = rows.representable() && columns.representable();
            if (fits) {
                representableDirections.merge(ways, 1, Integer::sum);
                int observed = 0;
                for (Board.Direction direction : Board.Direction.values()) {
                    if (grid.toBoard().move(direction)) {
                        observed++;
                    }
                }
                observedDirections.merge(observed, 1, Integer::sum);
                if (observed != ways) {
                    moveCountMismatches++;
                }
            }

            count("Empty", max == 0);
            count("Single tile", grid.size() * grid.size() - empty == 1);
            count("One empty cell", empty == 1);
            count("Full", empty == 0);
            count("Losing", empty == 0 && !adjacent);
            count("Full with a pair", empty == 0 && adjacent);
            count("Equal neighbours", adjacent);
            count("Equal tiles across a gap", rows.pairAcrossGap() || columns.pairAcrossGap());
            count("Run of at least three", run >= 3);
            count("Run of at least four", run >= 4);
            count("One move from winning", max < Board.WINNING_VALUE && largestPair == Board.WINNING_VALUE / 2);
            count("Winning", max >= Board.WINNING_VALUE);
            count("Maximum exactly 2048", max == Board.WINNING_VALUE);
            count("Contains Cell.MAX_VALUE", max == Cell.MAX_VALUE);
            count("Pair of Cell.MAX_VALUE", largestPair == Cell.MAX_VALUE);
            count("Move exceeds int range", !fits);
        }

        private void count(String category, boolean matches) {
            categories.merge(category, matches ? 1 : 0, Integer::sum);
        }

        void print(String title) {
            System.out.printf("%s (%d grids, seed %d, %d distinct layouts)%n",
                    title, SAMPLE_COUNT, RANDOM_SEED, layouts.size());
            categories.forEach((name, count) -> System.out.printf("  %-28s %4d  %5.1f%%%n",
                    name, count, count * 100.0 / SAMPLE_COUNT));
            displayCounter("Sizes", sizes);
            displayCounter("Ways to move", directions);
            displayCounter("Ways by the rules (representable moves only)", representableDirections);
            displayCounter("Ways reported by Board.move (same boards)", observedDirections);
            System.out.printf("Boards with different move counts = %d%n", moveCountMismatches);
            displayCounter("Largest tiles", maxima);
            displayCounter("Empty cell counts", empties);
            displayCounter("All cell values", values);
        }
    }

    private static void displayCounter(String label, Map<Integer, Integer> counts) {
        int total = counts.values().stream().mapToInt(Integer::intValue).sum();
        System.out.printf("%s (n=%d)%n", label, total);
        int column = 0;
        for (var entry : counts.entrySet()) {
            if (column++ == 5) {
                System.out.println();
                column = 1;
            }
            int count = entry.getValue();
            System.out.printf("  %d=%d (%.1f%%)", entry.getKey(), count, count * 100.0 / total);
        }
        System.out.println();
    }
}
