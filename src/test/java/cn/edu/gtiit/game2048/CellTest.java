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
        assertNotEquals(null, new Cell(0));
        assertNotEquals(null, new Cell(2));
        assertNotEquals(null, new Cell(4));
        assertNotEquals(null, new Cell(8));
    }

    @Test
    void equality() {
        var cell = new Cell(2);
        assertEquals(cell, cell);
        assertEquals(new Cell(2), new Cell(2));
        assertNotEquals(new Cell(2), false);
        assertNotEquals(new Cell(2), null);
        assertNotEquals(new Cell(2), new Cell(8));
    }
}
