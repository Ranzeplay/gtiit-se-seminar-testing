package cn.edu.gtiit.game2048;

import com.pholser.junit.quickcheck.From;
import com.pholser.junit.quickcheck.Property;
import com.pholser.junit.quickcheck.generator.InRange;
import com.pholser.junit.quickcheck.runner.JUnitQuickcheck;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.junit.Assume.assumeTrue;

/**
 * Sample properties of {@link Cell}. Each {@code @Property} method runs 100 times, on
 * generated arguments. Add your own properties here (Lab 2).
 */
@RunWith(JUnitQuickcheck.class)
public class CellProperties {

    /** A parameter constrained with an annotation: exponents from 1 to 30. */
    @Property
    public void everyPowerOfTwoFromTwoUpIsAValidTile(@InRange(minInt = 1, maxInt = 30) int exponent) {
        Cell cell = new Cell(1 << exponent);
        assertEquals(1 << exponent, cell.getValue());
        assertFalse(cell.isEmpty());
        assertTrue(cell.repOK());
    }

    @Property
    public void constructorRejectsValuesWithSignBitSet(@From(CellGenerator.class) Cell cell) {
        // Setting the sign bit of an empty cell gives exactly Integer.MIN_VALUE.
        int negative = cell.getValue() | Integer.MIN_VALUE;
        assertThrows(IllegalArgumentException.class, () -> new Cell(negative));
    }

    /** Parameters produced by a generator of our own. */
    @Property
    public void canMergeWithIsSymmetric(@From(CellGenerator.class) Cell a, @From(CellGenerator.class) Cell b) {
        assertEquals(a.canMergeWith(b), b.canMergeWith(a));
    }

    @Property
    public void canMergeWithIsFalseForEmptyCells(@From(CellGenerator.class) Cell other) {
        assertFalse(Cell.EMPTY.canMergeWith(other));
        assertFalse(other.canMergeWith(Cell.EMPTY));
    }

    @Property
    public void canMergeWithIsTrueForEqualNonEmptyCells(@InRange(minInt = 1, maxInt = 30) int exponent) {
        int value = 1 << exponent;
        assertTrue(new Cell(value).canMergeWith(new Cell(value)));
    }

    @Property
    public void canMergeWithIsFalseForUnequalNonEmptyCells(@From(CellGenerator.class) Cell a, @From(CellGenerator.class) Cell b) {
        assumeTrue(!a.isEmpty() && !b.isEmpty() && a.getValue() != b.getValue());

        assertFalse(a.canMergeWith(b));
    }

    @Property
    public void mergeWithProducesCorrectValue(@InRange(minInt = 1, maxInt = 30) int exponent) {
        int value = 1 << exponent;
        Cell a = new Cell(value);
        Cell b = new Cell(value);
        if (value == Cell.MAX_VALUE) {
            assertThrows(IllegalArgumentException.class, () -> a.mergeWith(b));
            return;
        }
        Cell merged = a.mergeWith(b);
        assertEquals(2 * value, merged.getValue());
        assertTrue(merged.repOK());
    }
}
