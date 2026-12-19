package cn.edu.gtiit.game2048;

import org.junit.jupiter.api.Test;

import com.pholser.junit.quickcheck.random.SourceOfRandomness;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import org.junit.jupiter.api.DisplayName;

@DisplayName("GeneratorMeasurement")
public class GeneratorMeasurement {
	static final int SAMPLE_COUNT = 1000;
	static final int RANDOM_SEED = 42;

	@Test
	void measureCellGenerator() {
		CellGenerator generator = new CellGenerator();
		SourceOfRandomness random = new SourceOfRandomness(new Random(RANDOM_SEED));

		HashMap<Integer, Integer> data = new HashMap<>();

		for (int i = 0; i < SAMPLE_COUNT; i++) {
			Cell cell = generator.generate(random, null);
			incrementKey(data, cell.getValue());
		}

		System.out.println("Distribution of cell values");
		displayCounter(data);
	}

	@Test
	void measureGridGenerator() {
		GridGenerator generator = new GridGenerator();
		SourceOfRandomness random = new SourceOfRandomness(new Random(RANDOM_SEED));

		HashMap<Integer, Integer> largestTile = new HashMap<>();
		HashMap<Integer, Integer> emptyTileCount = new HashMap<>();
		HashMap<Integer, Integer> movableWays = new HashMap<>();
		HashMap<Integer, Integer> numbers = new HashMap<>();

		int boardsWithTwoEqualNeighbors = 0;

		for (int i = 0; i < SAMPLE_COUNT; i++) {
			Grid grid = generator.generate(random, null);
			Board board = grid.toBoard();
			int[][] cells = grid.cells();
			
			incrementKey(largestTile, board.getMaxValue());
			incrementKey(emptyTileCount, board.getEmptyPositions().size());

			for (int[] it : cells) {
				for (int value : it) {
					incrementKey(numbers, value);
				}
			}

			boolean found = false;
			for (int j = 0; j < cells.length && !found; j++) {
				for (int k = 0; k < cells.length && !found; k++) {
					List<Integer> valuedNeighbors = neighbors(cells, j, k);
					valuedNeighbors.removeIf(v -> v == 0);
					
					Set<Integer> distinctValuedNeighbors = new HashSet<>(valuedNeighbors);
					if(distinctValuedNeighbors.size() < valuedNeighbors.size()) {
						boardsWithTwoEqualNeighbors++;
						found = true;
					}
				}
			}

			boolean[] movable = new boolean[] {
				new Board(board).moveRight(),
				new Board(board).moveLeft(),
				new Board(board).moveUp(),
				new Board(board).moveDown()
			};
			int tCount = 0;
			for (boolean b : movable) {
				tCount += b ? 1 : 0;
			}
			incrementKey(movableWays, tCount);
		}

		System.out.println("Distribution of largest tiles");
		displayCounter(largestTile);

		System.out.println("Distribution of number of empty tiles");
		displayCounter(emptyTileCount);

		System.out.println("Distribution of ways to move");
		displayCounter(movableWays);

		System.out.println("Distribution of numbers");
		displayCounter(numbers);

		System.out.printf("Boards with two equal neighbors: %d\n", boardsWithTwoEqualNeighbors);
	}

	private static <T> void incrementKey(Map<T, Integer> map, T key) {
		map.put(key, map.getOrDefault(key, 0) + 1);
	}

	private static <T> void displayCounter(Map<T, Integer> map) {
		int sum = map.values().stream().reduce((a, b) -> a + b).get();

		map.keySet()
				.stream()
				.sorted()
				.forEach(k -> System.out.printf(
						"%s\t%d\t%.1f%%\n",
						String.valueOf(k),
						map.getOrDefault(k, 0),
						(double) map.getOrDefault(k, 0) / (double) sum * 100));
	}

	private List<Integer> neighbors(int[][] grid, int row, int col) {
		int size = grid.length;
		ArrayList<Integer> list = new ArrayList<>();

		if (col > 0) {
			list.add(grid[row][col - 1]);
		}
		if (col < size - 1) {
			list.add(grid[row][col + 1]);
		}
		if (row > 0) {
			list.add(grid[row - 1][col]);
		}
		if (row < size - 1) {
			list.add(grid[row + 1][col]);
		}

		return list;
	}
}
