package cn.edu.gtiit.game2048;

import org.junit.jupiter.api.Test;

import com.pholser.junit.quickcheck.random.SourceOfRandomness;

import java.util.HashMap;
import java.util.Random;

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
			data.put(cell.getValue(), data.getOrDefault(cell.getValue(), 0) + 1);
		}

		System.out.println("Distribution of cell values");
		data.keySet()
			.stream()
			.sorted()
			.forEach(k -> System.out.printf(
				"%d\t%d\t%.2f\n",
				k,
				data.getOrDefault(k, 0),
				(double)data.getOrDefault(k, 0) / (double)SAMPLE_COUNT)
			);
				.stream()
				.sorted()
				.forEach(k -> System.out.printf(
						"%d\t%d\t%.2f\n",
						k,
						data.getOrDefault(k, 0),
						(double) data.getOrDefault(k, 0) / (double) SAMPLE_COUNT));
	}
	}
}
