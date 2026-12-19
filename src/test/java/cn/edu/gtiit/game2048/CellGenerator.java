package cn.edu.gtiit.game2048;

import java.util.stream.IntStream;

import com.pholser.junit.quickcheck.generator.GenerationStatus;
import com.pholser.junit.quickcheck.generator.Generator;
import com.pholser.junit.quickcheck.random.SourceOfRandomness;

/**
 * Sample generator of cells: the empty cell (20% of the time) and tiles from 2 to 2048.
 *
 * <p>TODO (Lab 2): does it generate every valid cell? Improve it if not. You may also add
 * shrinking, by overriding {@code doShrink}.
 */
public class CellGenerator extends Generator<Cell> {

    public CellGenerator() {
        super(Cell.class);
    }

    @Override
    public Cell generate(SourceOfRandomness random, GenerationStatus status) {
        int[] probability = new int[] {6, 11, 15, 18, 20, 21, 22, 24, 27, 31, 36, 42};
        int rnd = random.nextInt(0, 41);
        int exp = IntStream.range(0, probability.length)
            .filter(i -> rnd <= probability[i] && rnd < probability[i])
            .findFirst()
            .orElse(11);

        return exp == 0 ? Cell.EMPTY : new Cell(1 << exp);
    }
}
