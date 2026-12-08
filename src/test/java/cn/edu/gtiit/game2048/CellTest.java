package cn.edu.gtiit.game2048;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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
        Cell cell = new Cell(2);
        assertFalse(cell.isEmpty());
        assertEquals(2, cell.getValue());
    }

    // TODO (Phase 2): add your own tests, at least one per public method of Cell.

    @Test
    void illegalMerge() {
        Cell cell = new Cell(2);
        assertThrows(NullPointerException.class, () -> cell.mergeWith(null));
        assertThrows(IllegalArgumentException.class, () -> cell.mergeWith(new Cell(0)));
        assertThrows(IllegalArgumentException.class, () -> cell.mergeWith(new Cell(4)));
        assertThrows(IllegalArgumentException.class, () -> new Cell(0).mergeWith(new Cell(4)));
    }

    @Test
    void invalidMerge() {
        Cell cell = new Cell(2);
        assertThrows(NullPointerException.class, () -> cell.canMergeWith(null));
        assertFalse(cell.canMergeWith(new Cell(4)));
        assertFalse(new Cell(0).canMergeWith(new Cell(4)));
        assertFalse(new Cell(0).canMergeWith(new Cell(0)));
    }

    @Test
    void illegalCtor() {
        assertThrows(IllegalArgumentException.class, () -> new Cell(-5));
        assertThrows(IllegalArgumentException.class, () -> new Cell(3));
        assertThrows(IllegalArgumentException.class, () -> new Cell(1));
    }

    @Test
    void legalCtor() {
        assertNotEquals(new Cell(0), null);
        assertNotEquals(new Cell(2), null);
        assertNotEquals(new Cell(4), null);
        assertNotEquals(new Cell(8), null);
    }

    @Test
    void equality() {
        var cell = new Cell(2);
        assertEquals(cell, cell);
        assertEquals(new Cell(2), new Cell(2));
        assertNotEquals(new Cell(2), Boolean.FALSE);
        assertNotEquals(new Cell(2), null);
        assertNotEquals(new Cell(2), new Cell(8));
    }

    @Test
    void merge() {
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(2);
        Cell result = cell1.mergeWith(cell2);
        assertEquals(4, result.getValue());
        assertEquals(2, cell1.getValue());
        assertEquals(2, cell2.getValue());
    }

    @Test
    void canMerge() {
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(2);
        assertTrue(cell1.canMergeWith(cell2));
        assertTrue(cell2.canMergeWith(cell1));
    }

    @Test 
    void cannotMergeWithEmptyCell() {
        Cell cell1 = new Cell(2);
        Cell cell2 = new Cell(0);
        assertFalse(cell1.canMergeWith(cell2));
        assertFalse(cell2.canMergeWith(cell1));
    }

    @Test 
    void CanJudgeEmptyCell() {
        Cell cell1 = new Cell(0);
        assertTrue(cell1.isEmpty());
    }

    @Test 
    void CanGetValue() {
        Cell cell1 = new Cell(2);
        assertEquals(2, cell1.getValue());
    }

    @Test 
    void hashCodeMeta() {
        Cell c1 = new Cell(2);
        Cell c2 = new Cell(2);
        Cell c3 = new Cell(4);

        assertEquals(c1.hashCode(), c2.hashCode());
        assertEquals(c1.hashCode(), c1.hashCode());
        assertNotEquals(c1.hashCode(), c3.hashCode());
    }
}
