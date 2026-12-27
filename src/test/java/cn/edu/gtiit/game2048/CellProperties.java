package cn.edu.gtiit.game2048;

import com.pholser.junit.quickcheck.From;
import com.pholser.junit.quickcheck.Property;
import com.pholser.junit.quickcheck.generator.InRange;
import com.pholser.junit.quickcheck.runner.JUnitQuickcheck;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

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

    /** Parameters produced by a generator of our own. */
    @Property
    public void canMergeWithIsSymmetric(@From(CellGenerator.class) Cell a, @From(CellGenerator.class) Cell b) {
        assertEquals(a.canMergeWith(b), b.canMergeWith(a));
    }

    @Property
    public void canMergeWithIsFalseForEmptyCells(@From(CellGenerator.class) Cell a, @From(CellGenerator.class) Cell b) {
        if (a.isEmpty() || b.isEmpty()) {
            assertFalse(a.canMergeWith(b));
        }
    }
    @Property
    public void canMergeWithIsTrueForEqualNonEmptyCells(@From(CellGenerator.class) Cell a, @From(CellGenerator.class) Cell b) {
        if (!a.isEmpty() && !b.isEmpty() && a.getValue() == b.getValue()) {
            assertTrue(a.canMergeWith(b));
        }
    }
    @Property
    public void canMergeWithIsFalseForUnequalNonEmptyCells(@From(CellGenerator.class) Cell a, @From(CellGenerator.class) Cell b) {
        if (!a.isEmpty() && !b.isEmpty() && a.getValue() != b.getValue()) {
            assertFalse(a.canMergeWith(b));
        }
    }

    @Property
    public void mergeWithProducesCorrectValue(@From(CellGenerator.class) Cell a, @From(CellGenerator.class) Cell b) {
        if (a.canMergeWith(b)) {
            Cell merged = a.mergeWith(b);
            assertEquals(a.getValue() + b.getValue(), merged.getValue());
            assertTrue(merged.repOK());
        }
    }
}
