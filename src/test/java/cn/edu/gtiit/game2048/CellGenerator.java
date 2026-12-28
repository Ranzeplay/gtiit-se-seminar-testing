package cn.edu.gtiit.game2048;

import com.pholser.junit.quickcheck.generator.GenerationStatus;
import com.pholser.junit.quickcheck.generator.Generator;
import com.pholser.junit.quickcheck.random.SourceOfRandomness;

public class CellGenerator extends Generator<Cell> {

    private static final int MAX_EXPONENT = Integer.numberOfTrailingZeros(Cell.MAX_VALUE);

    public CellGenerator() {
        super(Cell.class);
    }

    @Override
    public Cell generate(SourceOfRandomness random, GenerationStatus status) {
        // Reserve 40% of draws for all tile exponents, including those above the win threshold.
        return switch (random.nextInt(10)) {
            case 0 -> Cell.EMPTY;
            case 1 -> new Cell(2);
            case 2 -> new Cell(Board.WINNING_VALUE / 2);
            case 3 -> new Cell(Board.WINNING_VALUE);
            case 4 -> new Cell(Cell.MAX_VALUE / 2);
            case 5 -> new Cell(Cell.MAX_VALUE);
            default -> new Cell(1 << random.nextInt(1, MAX_EXPONENT));
        };
    }
}
