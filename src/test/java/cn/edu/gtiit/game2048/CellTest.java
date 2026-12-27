package cn.edu.gtiit.game2048;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sample tests for {@link Cell}. Extend this class with your own tests (Phase 2).
 */
@DisplayName("Cell")
class CellTest {

    @Test
    @DisplayName("a cell with value 0 is empty and equals Cell.EMPTY")
    void cellWithValueZeroIsEmpty() {
        Cell cell = new Cell(0);
        assertTrue(cell.isEmpty());
        assertEquals(0, cell.getValue());
        assertEquals(Cell.EMPTY, cell);
    }

    @Test
    @DisplayName("a cell with value 2 is not empty")
    void cellWithValueTwoIsNotEmpty() {
        Cell c = new Cell(2);
        assertFalse(c.isEmpty());
        assertEquals(2, c.getValue());
    }

    @Test
    void cannotmergeWithNull() {
        Cell c = new Cell(2);
        assertThrows(NullPointerException.class, () -> c.mergeWith(null));
    }

    @Test
    void cannotMergeWithEmpty() {
        Cell c = new Cell(2);
        assertThrows(IllegalArgumentException.class, () -> c.mergeWith(new Cell(0)));
    }

    @Test
    void cannotMergeWithNotEqual() {
        Cell c = new Cell(2);
        assertThrows(IllegalArgumentException.class, () -> c.mergeWith(new Cell(4)));
    }

    @Test
    void cannotMergeEmptyWithValue() {
        assertThrows(IllegalArgumentException.class, () -> new Cell(0).mergeWith(new Cell(4)));
    }

    @Test
    void cannotCheckMergeWithNull() {
        Cell c = new Cell(2);
        assertThrows(NullPointerException.class, () -> c.canMergeWith(null));
    }

    @Test
    void cannotMergeCheckWithNotEqual() {
        Cell c = new Cell(2);
        assertFalse(c.canMergeWith(new Cell(4)));
    }

    @Test
    void cannotCheckMergeEmptyWithValue() {
        assertFalse(new Cell(0).canMergeWith(new Cell(4)));
    }

    @Test
    void cannotCheckMergeEmpty() {
        assertFalse(new Cell(0).canMergeWith(new Cell(0)));
    }

    @Test
    void cannotConstructNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Cell(-5));
    }

    @Test
    void constructorRejectsIntegerMinValue() {
        assertThrows(IllegalArgumentException.class, () -> new Cell(Integer.MIN_VALUE));
    }

    @Test
    void cannotConstructNon2Exp() {
        assertThrows(IllegalArgumentException.class, () -> new Cell(3));
    }

    @Test
    void cannotConstructOne() {
        assertThrows(IllegalArgumentException.class, () -> new Cell(1));
    }

    @Test
    void constructEmpty() {
        assertNotEquals(new Cell(0), null);
    }

    @Test
    void constructLegalCell2() {
        assertNotEquals(new Cell(2), null);
    }

    @Test
    void constructLegalCell8() {
        assertNotEquals(new Cell(8), null);
    }

    @Test
    void cellIdentity() {
        var cell = new Cell(2);
        assertEquals(cell, cell);
    }

    @Test
    void cellEquality() {
        assertEquals(new Cell(2), new Cell(2));
    }

    @Test
    void cellInequality() {
        assertNotEquals(new Cell(2), new Cell(8));
    }

    @Test
    void cellIncomparability() {
        assertNotEquals(new Cell(2), Boolean.FALSE);
    }

    @Test
    void legalMerge() {
        Cell c1 = new Cell(2);
        Cell c2 = new Cell(2);
        Cell cr = c1.mergeWith(c2);
        assertEquals(4, cr.getValue());
        assertEquals(2, c1.getValue());
        assertEquals(2, c2.getValue());
    }

    @Test
    void legalMergeCheck() {
        Cell c1 = new Cell(2);
        Cell c2 = new Cell(2);
        assertTrue(c1.canMergeWith(c2));
        assertTrue(c1.canMergeWith(c1));
    }

    @Test 
    void cannotCheckMergeWithEmpty() {
        Cell c1 = new Cell(2);
        Cell c2 = new Cell(0);
        assertFalse(c1.canMergeWith(c2));
        assertFalse(c2.canMergeWith(c1));
    }

    @Test 
    void getEmptyValue() {
        Cell c = new Cell(0);
        assertTrue(c.isEmpty());
        assertEquals(0, c.getValue());
    }

    @Test 
    void getNonEmptyValue() {
        Cell c = new Cell(2);
        assertFalse(c.isEmpty());
        assertEquals(2, c.getValue());
    }

    @Test 
    void hashCodeEquality() {
        Cell c1 = new Cell(2);
        Cell c2 = new Cell(2);

        assertEquals(c1.hashCode(), c2.hashCode());
    }

    @Test
    void hashCodeEqualityWithSelf() {
        Cell c1 = new Cell(2);
        assertEquals(c1.hashCode(), c1.hashCode());
    }

    @Test
    void hashCodeInequality() {
        Cell c1 = new Cell(2);
        Cell c3 = new Cell(4);
        assertNotEquals(c1.hashCode(), c3.hashCode());
    }

    @Test
    void emptyToString() {
        Cell c = new Cell(0);
        assertEquals(c.toString(), ".");
    }

    @Test
    void valueToString() {
        Cell c = new Cell(8);
        assertEquals(c.toString(), "8");
    }
}
