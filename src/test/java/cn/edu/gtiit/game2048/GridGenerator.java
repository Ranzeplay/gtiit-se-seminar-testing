package cn.edu.gtiit.game2048;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.pholser.junit.quickcheck.generator.GenerationStatus;
import com.pholser.junit.quickcheck.generator.Generator;
import com.pholser.junit.quickcheck.random.SourceOfRandomness;

/**
 * Combines independent uniform cell choices with common game states and targeted merge cases.
 */
public class GridGenerator extends Generator<Grid> {

    private static final int MAX_EXPONENT = Integer.numberOfTrailingZeros(Cell.MAX_VALUE);

    public GridGenerator() {
        super(Grid.class);
    }

    @Override
    public Grid generate(SourceOfRandomness random, GenerationStatus status) {
        int size = chooseSize(random);
        // Each slot has weight 5%. The uniform branch reaches every legal layout.
        int[][] cells = switch (random.nextInt(20)) {
            case 0 -> new int[size][size];
            case 1 -> withTile(new int[size][size], 1 << random.nextInt(1, MAX_EXPONENT), random);
            case 2 -> oneWay(Math.max(2, size), random);
            case 3, 4 -> blocked(size, random);
            case 5 -> filled(size, 0, random);
            case 6 -> withTile(filled(size, 0, random), 0, random);
            case 7, 8, 9 -> uniform(size, random);
            case 10, 11, 12, 13, 14 -> {
                int[] pattern = mergePattern(random);
                int[][] board = mixed(Math.max(size, pattern.length), random);
                placeLine(board, pattern, random.nextInt(board.length), random);
                yield board;
            }
            case 15 -> withTile(mixed(size, random), Board.WINNING_VALUE, random);
            case 16 -> withTile(mixed(size, random), Cell.MAX_VALUE, random);
            default -> mixed(size, random);
        };
        return new Grid(cells, random.nextLong());
    }

    private static int chooseSize(SourceOfRandomness random) {
        // Prefer small boards, with a geometric tail so there is no fixed size cutoff.
        return switch (random.nextInt(20)) {
            case 0, 1, 2, 3, 4, 5 -> Board.DEFAULT_SIZE;
            case 6 -> 1;
            case 7, 8 -> {
                int size = 7;
                while (random.nextBoolean()) {
                    size++;
                }
                yield size;
            }
            default -> random.nextInt(2, 6);
        };
    }

    private static int[][] withTile(int[][] cells, int value, SourceOfRandomness random) {
        cells[random.nextInt(cells.length)][random.nextInt(cells.length)] = value;
        return cells;
    }

    private static int[][] uniform(int size, SourceOfRandomness random) {
        int[][] cells = new int[size][size];
        for (int[] row : cells) {
            for (int c = 0; c < size; c++) {
                int exponent = random.nextInt(0, MAX_EXPONENT);
                row[c] = exponent == 0 ? 0 : 1 << exponent;
            }
        }
        return cells;
    }

    private static int[][] mixed(int size, SourceOfRandomness random) {
        return filled(size, random.nextInt(1, 9), random);
    }

    private static int[][] filled(int size, int emptyTenths, SourceOfRandomness random) {
        int[][] cells = new int[size][size];
        for (int[] row : cells) {
            for (int c = 0; c < size; c++) {
                row[c] = random.nextInt(10) < emptyTenths ? 0 : 1 << random.nextInt(1, 7);
            }
        }
        return cells;
    }

    private static int[][] oneWay(int size, SourceOfRandomness random) {
        // A full edge without pairs can only slide away from that edge.
        int[][] cells = new int[size][size];
        int[] edge = new int[size];
        for (int i = 0; i < size; i++) {
            edge[i] = differentTile(i == 0 ? 0 : edge[i - 1], 0, random);
        }
        placeLine(cells, edge, random.nextBoolean() ? 0 : size - 1, random);
        return cells;
    }

    private static int[][] blocked(int size, SourceOfRandomness random) {
        int[][] cells = new int[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int above = r == 0 ? 0 : cells[r - 1][c];
                int left = c == 0 ? 0 : cells[r][c - 1];
                cells[r][c] = differentTile(above, left, random);
            }
        }
        return cells;
    }

    private static int differentTile(int above, int left, SourceOfRandomness random) {
        int tile;
        do {
            tile = 1 << random.nextInt(1, 7);
        } while (tile == above || tile == left);
        return tile;
    }

    private static int[] mergePattern(SourceOfRandomness random) {
        int v = 1 << random.nextInt(1, 7);
        return switch (random.nextInt(8)) {
            case 0 -> new int[]{v, 0, v};
            case 1 -> new int[]{v, v, v};
            case 2 -> new int[]{v, v, v, v};
            case 3 -> new int[]{v, v, 2 * v};
            case 4 -> new int[]{Board.WINNING_VALUE / 2, Board.WINNING_VALUE / 2};
            case 5 -> new int[]{Board.WINNING_VALUE, Board.WINNING_VALUE};
            case 6 -> new int[]{Cell.MAX_VALUE / 2, Cell.MAX_VALUE / 2};
            default -> new int[]{Cell.MAX_VALUE, Cell.MAX_VALUE};
        };
    }

    private static void placeLine(int[][] cells, int[] pattern, int line, SourceOfRandomness random) {
        boolean horizontal = random.nextBoolean();
        boolean reverse = random.nextBoolean();
        int start = random.nextInt(cells.length - pattern.length + 1);
        for (int i = 0; i < pattern.length; i++) {
            int offset = start + (reverse ? pattern.length - 1 - i : i);
            cells[horizontal ? line : offset][horizontal ? offset : line] = pattern[i];
        }
    }

    @Override
    public List<Grid> doShrink(SourceOfRandomness random, Grid grid) {
        List<Grid> smaller = new ArrayList<>();
        int[][] cells = grid.cells();
        int n = cells.length;
        if (n > 1) {
            // Try each corner so a failure near the bottom or right edge survives cropping.
            List<int[][]> crops = new ArrayList<>();
            for (int top = 0; top <= 1; top++) {
                for (int left = 0; left <= 1; left++) {
                    int[][] crop = new int[n - 1][n - 1];
                    for (int r = 0; r < n - 1; r++) {
                        System.arraycopy(cells[r + top], left, crop[r], 0, n - 1);
                    }
                    if (crops.stream().noneMatch(other -> Arrays.deepEquals(other, crop))) {
                        crops.add(crop);
                        smaller.add(new Grid(crop, grid.seed()));
                    }
                }
            }
        }

        // Reduce matching tiles together before trying to simplify individual positions.
        int[][] halved = grid.cells();
        int changed = 0;
        for (int[] row : halved) {
            for (int c = 0; c < n; c++) {
                if (row[c] > 2) {
                    row[c] /= 2;
                    changed++;
                }
            }
        }
        if (changed > 1) {
            smaller.add(new Grid(halved, grid.seed()));
        }
        for (int[] row : cells) {
            for (int c = 0; c < n; c++) {
                int value = row[c];
                if (value != 0) {
                    row[c] = 0;
                    smaller.add(new Grid(cells, grid.seed()));
                    if (value > 2) {
                        row[c] = value / 2;
                        smaller.add(new Grid(cells, grid.seed()));
                    }
                    row[c] = value;
                }
            }
        }
        return smaller;
    }
}
