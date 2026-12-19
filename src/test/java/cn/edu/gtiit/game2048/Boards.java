package cn.edu.gtiit.game2048;

/**
 * Helper functions on boards, for tests and properties. Add your own helpers here.
 */
final class Boards {

    private Boards() {
    }

    /** The values of all cells of a board, row by row (0 for an empty cell). */
    static int[][] values(Board board) {
        int n = board.getSize();
        int[][] values = new int[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                values[r][c] = board.getCell(r, c).getValue();
            }
        }
        return values;
    }

    /** The sum of all values. */
    static long sum(int[][] values) {
        long sum = 0;
        for (int[] row : values) {
            for (int v : row) {
                sum += v;
            }
        }
        return sum;
    }

    record AxisMoves(int directions, long points, int largestPair, int longestRun,
                     boolean adjacentPair, boolean pairAcrossGap) {
        boolean representable() {
            // A single MAX_VALUE pair already earns 2^31 points. Several smaller
            // merges can also overflow the score of a fresh board.
            return points <= Integer.MAX_VALUE;
        }
    }

    // Scan the input independently of Board.move. In either direction a run of k
    // equal tiles after sliding contributes floor(k / 2) merges of the same value.
    static AxisMoves axisMoves(int[][] cells, boolean horizontal) {
        long points = 0;
        int largestPair = 0;
        int longestRun = 0;
        boolean adjacent = false;
        boolean acrossGap = false;
        boolean towardStart = false;
        boolean towardEnd = false;
        for (int line = 0; line < cells.length; line++) {
            int previous = 0;
            int previousIndex = -1;
            int run = 0;
            for (int i = 0; i < cells.length; i++) {
                int value = horizontal ? cells[line][i] : cells[i][line];
                if (value == 0) {
                    towardEnd |= previous != 0;
                    continue;
                }
                boolean gap = i > previousIndex + 1;
                towardStart |= gap;
                run = value == previous ? run + 1 : 1;
                longestRun = Math.max(longestRun, run);
                if (run >= 2) {
                    adjacent |= !gap;
                    acrossGap |= gap;
                    largestPair = Math.max(largestPair, value);
                    if (run % 2 == 0) {
                        points += 2L * value;
                    }
                }
                previous = value;
                previousIndex = i;
            }
        }
        int directions = points > 0 ? 2 : (towardStart ? 1 : 0) + (towardEnd ? 1 : 0);
        return new AxisMoves(directions, points, largestPair, longestRun, adjacent, acrossGap);
    }
}
