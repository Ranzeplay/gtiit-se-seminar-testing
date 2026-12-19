package randoopTests;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ErrorTest0 {

    public static boolean debug = false;

    public void assertBooleanArrayEquals(boolean[] expectedArray, boolean[] actualArray) {
        if (expectedArray.length != actualArray.length) {
            throw new AssertionError("Array lengths differ: " + expectedArray.length + " != " + actualArray.length);
        }
        for (int i = 0; i < expectedArray.length; i++) {
            if (expectedArray[i] != actualArray[i]) {
                throw new AssertionError("Arrays differ at index " + i + ": " + expectedArray[i] + " != " + actualArray[i]);
            }
        }
    }

    @Test
    public void test1() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test1");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board3", board3.repOK());
    }

    @Test
    public void test2() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test2");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board6", board6.repOK());
    }

    @Test
    public void test3() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test3");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board6", board6.repOK());
    }

    @Test
    public void test4() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test4");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getScore();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board7", board7.repOK());
    }

    @Test
    public void test5() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test5");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getSize();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board10", board10.repOK());
    }
}

