package cn.edu.gtiit.game2048;

import org.junit.jupiter.api.Test;

import com.pholser.junit.quickcheck.random.SourceOfRandomness;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.stream.IntStream;
import java.util.stream.Stream;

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
		displayCounter(data, SAMPLE_COUNT);
	}

	@Test
	void measureGridGenerator() {
		GridGenerator generator = new GridGenerator();
		SourceOfRandomness random = new SourceOfRandomness(new Random(RANDOM_SEED));

		HashMap<Integer, Integer> largestTile = new HashMap<>();
		HashMap<Integer, Integer> tileCount = new HashMap<>();

		for (int i = 0; i < SAMPLE_COUNT; i++) {
			Grid grid = generator.generate(random, null);
			
			int max =  Stream.of(grid.cells()).flatMapToInt(Arrays::stream).max().getAsInt();
			incrementKey(largestTile, max);

			int tiles = (int) Stream.of(grid.cells()).flatMapToInt(Arrays::stream).filter(k -> k != 0).count();
			incrementKey(tileCount, tiles);
		}

		System.out.println("Distribution of largest tiles");
		displayCounter(largestTile, SAMPLE_COUNT);

		System.out.println("Distribution of number of tiles");
		displayCounter(tileCount, SAMPLE_COUNT);
	}

	private static <T> void incrementKey(Map<T, Integer> map, T key) {
		map.put(key, map.getOrDefault(key, 0) + 1);
	}

	private static <T> void displayCounter(Map<T, Integer> map, int total) {
		map.keySet()
				.stream()
				.sorted()
				.forEach(k -> System.out.printf(
						"%s\t%d\t%.2f\n",
						String.valueOf(k),
						map.getOrDefault(k, 0),
						(double) map.getOrDefault(k, 0) / (double) SAMPLE_COUNT));
	}
}
