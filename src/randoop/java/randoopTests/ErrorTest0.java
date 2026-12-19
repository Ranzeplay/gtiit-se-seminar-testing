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
    public void test001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test001");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean4 = board2.move(direction3);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction3.", board2.equals(direction3) == direction3.equals(board2));
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test002");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell6 = board3.getCell((int) '#', 0);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell6, and board2.", !(board2.equals(cell6) && cell6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test003");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet4, and board2.", !(board2.equals(positionSet4) && positionSet4.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test004");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet5 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet5, and board2.", !(board2.equals(positionSet5) && positionSet5.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test005");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean6 = board2.move(direction5);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction5.", board2.equals(direction5) == direction5.equals(board2));
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test006");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 1);
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test007");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell2 = cell0.mergeWith(cell1);
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test008");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell((int) (byte) 0, 2048);
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test009");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean6 = board2.equals((java.lang.Object) (short) 100);
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test010");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        cn.edu.gtiit.game2048.Cell cell8 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell10 = cell8.clone();
        board2.setCell((int) (short) 10, (int) (short) 0, cell8);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell8.", board2.equals(cell8) == cell8.equals(board2));
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test011");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell7 = cell0.mergeWith(cell6);
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test012");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell3 = cell1.clone();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell4 = cell0.mergeWith(cell1);
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test013");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        boolean boolean6 = cell3.isEmpty();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell7 = cell0.mergeWith(cell3);
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test014");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getMaxValue();
        java.lang.Class<?> wildcardClass6 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass6, and board2.", !(board2.equals(wildcardClass6) && wildcardClass6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test015");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board7.moveRight();
        boolean boolean10 = board7.isWinningBoard();
        boolean boolean11 = position2.equals((java.lang.Object) board7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board7.", position2.equals(board7) == board7.equals(position2));
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test016");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell(2, 100, cell9);
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test017");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet12 = board9.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet12, and board2.", !(board2.equals(positionSet12) && positionSet12.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test018");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getMaxValue();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell8 = board2.getCell(52, (int) (short) 10);
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test019");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) 'a');
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test020");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.addRandomTile();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell15 = board9.getCell((int) (short) 0, 1073741824);
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test021");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell8 = board3.getCell(0, 10);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell8, and board2.", !(board2.equals(cell8) && cell8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test022");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean6 = board2.move(direction5);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction5.", board2.equals(direction5) == direction5.equals(board2));
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test023");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        int int10 = board8.getScore();
        boolean boolean11 = board2.equals((java.lang.Object) board8);
        cn.edu.gtiit.game2048.Board.Direction direction12 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean13 = board2.move(direction12);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction12.", board2.equals(direction12) == direction12.equals(board2));
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test024");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) 100);
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test025");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        int int5 = board2.getScore();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet6 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet6, and board2.", !(board2.equals(positionSet6) && positionSet6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test026");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell0.toString();
        java.lang.String str4 = cell0.toString();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board7.moveRight();
        boolean boolean10 = board7.isWinningBoard();
        boolean boolean11 = board7.moveRight();
        boolean boolean12 = cell0.equals((java.lang.Object) board7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board7.", cell0.equals(board7) == board7.equals(cell0));
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test027");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell6 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell7 = cell6.clone();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean8 = board2.equals((java.lang.Object) cell7);
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test028");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        boolean boolean11 = board2.isFull();
        java.lang.Class<?> wildcardClass12 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass12, and board2.", !(board2.equals(wildcardClass12) && wildcardClass12.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test029");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) 10);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test030");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        cn.edu.gtiit.game2048.Cell cell19 = cn.edu.gtiit.game2048.Cell.EMPTY;
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board3.setCell(97, (int) (short) 10, cell19);
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test031");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell0.toString();
        java.lang.String str4 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        boolean boolean8 = cell5.isEmpty();
        java.lang.Object obj9 = null;
        boolean boolean10 = cell5.equals(obj9);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell11 = cell0.mergeWith(cell5);
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test032");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board5);
        boolean boolean7 = board5.moveRight();
        boolean boolean8 = board5.moveDown();
        int int9 = board5.getMaxValue();
        boolean boolean10 = position2.equals((java.lang.Object) int9);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board5.", position2.equals(board5) == board5.equals(position2));
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test033");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        int int7 = board2.getSize();
        cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(1, (int) (byte) 10);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell10, and board2.", !(board2.equals(cell10) && cell10.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test034");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveRight();
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean9 = board2.move(direction8);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction8.", board2.equals(direction8) == direction8.equals(board2));
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test035");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        boolean boolean18 = cell17.isEmpty();
        board9.setCell(1, (int) (byte) 0, cell17);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell15.", board2.equals(cell15) == cell15.equals(board2));
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test036");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean10 = board9.hasEmptyCells();
        boolean boolean11 = board9.isFull();
        int int12 = board9.getScore();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean13 = board2.equals((java.lang.Object) int12);
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test037");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(10);
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test038");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        java.lang.String str15 = cell13.toString();
        java.lang.String str16 = cell13.toString();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean17 = board12.equals((java.lang.Object) str16);
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test039");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean8 = board2.equals((java.lang.Object) ".");
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test040");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean6 = board5.moveLeft();
        boolean boolean7 = position2.equals((java.lang.Object) boolean6);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board5.", position2.equals(board5) == board5.equals(position2));
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test041");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean6 = board3.move(direction5);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction5.", board2.equals(direction5) == direction5.equals(board2));
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test042");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        boolean boolean19 = cell17.isEmpty();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board12.setCell((int) '#', (int) (byte) 100, cell17);
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test043");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.Object obj4 = null;
        boolean boolean5 = cell0.equals(obj4);
        java.lang.String str6 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        cn.edu.gtiit.game2048.Cell cell10 = cell7.clone();
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = cell7.canMergeWith(cell11);
        boolean boolean17 = cell7.equals((java.lang.Object) 1);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell18 = cell0.mergeWith(cell7);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test044");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        java.lang.Class<?> wildcardClass6 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass6, and board2.", !(board2.equals(wildcardClass6) && wildcardClass6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test045");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) 35);
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test046");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        boolean boolean11 = board2.isFull();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean15 = board14.hasEmptyCells();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean16 = board2.equals((java.lang.Object) boolean15);
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test047");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet9, and board2.", !(board2.equals(positionSet9) && positionSet9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test048");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        int int7 = position2.row();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board10);
        int int12 = board10.getScore();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board10);
        boolean boolean14 = board10.moveLeft();
        boolean boolean15 = position2.equals((java.lang.Object) board10);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board10.", position2.equals(board10) == board10.equals(position2));
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test049");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        cn.edu.gtiit.game2048.Cell cell19 = board12.getCell((int) ' ', (int) '#');
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell19, and board2.", !(board2.equals(cell19) && cell19.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test050");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell6 = cell0.mergeWith(cell4);
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test051");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int3 = position2.col();
        cn.edu.gtiit.game2048.Board.Position position6 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int7 = position6.col();
        boolean boolean8 = position2.equals((java.lang.Object) int7);
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board11);
        boolean boolean13 = board11.moveRight();
        boolean boolean14 = board11.moveDown();
        int int15 = board11.getMaxValue();
        boolean boolean16 = position2.equals((java.lang.Object) board11);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board11.", position2.equals(board11) == board11.equals(position2));
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test052");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board7.moveRight();
        int int10 = board7.getSize();
        boolean boolean11 = board7.moveLeft();
        boolean boolean12 = cell0.equals((java.lang.Object) board7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board7.", cell0.equals(board7) == board7.equals(cell0));
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test053");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell9.clone();
        cn.edu.gtiit.game2048.Cell cell12 = cell9.clone();
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell15 = cell13.clone();
        java.lang.String str16 = cell13.toString();
        boolean boolean17 = cell9.canMergeWith(cell13);
        boolean boolean19 = cell9.equals((java.lang.Object) 1);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) '4', (int) 'a', cell9);
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test054");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean10 = position8.equals((java.lang.Object) (byte) 1);
        java.lang.String str11 = position8.toString();
        java.lang.Class<?> wildcardClass12 = position8.getClass();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean13 = board3.equals((java.lang.Object) position8);
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test055");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell0.toString();
        boolean boolean4 = cell0.isEmpty();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        java.lang.String str7 = cell5.toString();
        java.lang.String str8 = cell5.toString();
        boolean boolean9 = cell0.canMergeWith(cell5);
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell13 = cell5.mergeWith(cell12);
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test056");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell6 = cell0.mergeWith(cell3);
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test057");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, 0L);
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test058");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        int int8 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board11);
        boolean boolean13 = board11.moveLeft();
        boolean boolean14 = board11.moveUp();
        boolean boolean15 = board11.moveLeft();
        int int16 = board11.getScore();
        boolean boolean17 = board11.isLosingBoard();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean18 = board2.equals((java.lang.Object) boolean17);
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test059");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 1, (long) (-1));
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test060");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell0.toString();
        java.lang.String str4 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        java.lang.String str8 = cell5.toString();
        boolean boolean9 = cell5.isEmpty();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell10 = cell0.mergeWith(cell5);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test061");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 0, (long) 0);
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test062");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell9.clone();
        boolean boolean12 = cell11.isEmpty();
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell15 = cell13.clone();
        java.lang.String str16 = cell15.toString();
        boolean boolean17 = cell11.canMergeWith(cell15);
        board2.setCell(35, 2, cell11);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell9.", board2.equals(cell9) == cell9.equals(board2));
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test063");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        cn.edu.gtiit.game2048.Cell cell8 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell10 = cell8.clone();
        boolean boolean11 = cell10.isEmpty();
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        java.lang.String str15 = cell14.toString();
        boolean boolean16 = cell10.canMergeWith(cell14);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) (short) 1, (int) (byte) -1, cell10);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test064");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        cn.edu.gtiit.game2048.Board.Position position19 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        boolean boolean21 = position19.equals((java.lang.Object) (short) 0);
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean22 = board12.equals((java.lang.Object) position19);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test065");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        boolean boolean6 = cell5.isEmpty();
        boolean boolean7 = cell0.canMergeWith(cell5);
        cn.edu.gtiit.game2048.Cell cell8 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell9.clone();
        cn.edu.gtiit.game2048.Cell cell12 = cell9.clone();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell13 = cell8.mergeWith(cell9);
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test066");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean8 = board2.equals((java.lang.Object) direction7);
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test067");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell5 = cell4.clone();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board8.moveDown();
        boolean boolean11 = board8.moveDown();
        boolean boolean12 = board8.isFull();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean16 = board15.moveLeft();
        boolean boolean17 = board8.equals((java.lang.Object) board15);
        boolean boolean18 = cell4.equals((java.lang.Object) board8);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board8.", cell0.equals(board8) == board8.equals(cell0));
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test068");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        cn.edu.gtiit.game2048.Cell cell7 = cell6.clone();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell8 = cell0.mergeWith(cell6);
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test069");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 1, (long) 1);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test070");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.moveLeft();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet18 = board12.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet18, and board2.", !(board2.equals(positionSet18) && positionSet18.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test071");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.isLosingBoard();
        boolean boolean7 = board3.moveUp();
        java.lang.Class<?> wildcardClass8 = board3.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass8, and board2.", !(board2.equals(wildcardClass8) && wildcardClass8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test072");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, (long) (byte) 100);
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test073");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell15 = board9.getCell((int) ' ', 2);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell15, and board2.", !(board2.equals(cell15) && cell15.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test074");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        boolean boolean4 = position2.equals((java.lang.Object) (short) 0);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int8 = position7.col();
        int int9 = position7.row();
        boolean boolean10 = position2.equals((java.lang.Object) position7);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(board13);
        boolean boolean15 = board13.moveRight();
        boolean boolean16 = board13.moveDown();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board(board19);
        boolean boolean21 = board13.equals((java.lang.Object) board20);
        int int22 = board20.getSize();
        boolean boolean23 = board20.addRandomTile();
        int int24 = board20.getScore();
        boolean boolean25 = board20.moveLeft();
        boolean boolean26 = position2.equals((java.lang.Object) boolean25);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board13.", position2.equals(board13) == board13.equals(position2));
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test075");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.moveLeft();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell20 = board12.getCell((int) (short) 1, (int) '4');
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test076");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) -1, (long) 100);
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test077");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int9 = position8.row();
        java.lang.String str10 = position8.toString();
        java.lang.String str11 = position8.toString();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean12 = board2.equals((java.lang.Object) position8);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test078");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell4.toString();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell8 = cell0.mergeWith(cell4);
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test079");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        int int10 = board8.getScore();
        boolean boolean11 = board2.equals((java.lang.Object) board8);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet12 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet12, and board2.", !(board2.equals(positionSet12) && positionSet12.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test080");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board9.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet11, and board2.", !(board2.equals(positionSet11) && positionSet11.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test081");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean6 = board5.hasEmptyCells();
        boolean boolean7 = position2.equals((java.lang.Object) board5);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board5.", position2.equals(board5) == board5.equals(position2));
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test082");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean14 = board2.equals((java.lang.Object) true);
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test083");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.isLosingBoard();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean8 = board3.move(direction7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction7.", board2.equals(direction7) == direction7.equals(board2));
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test084");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        int int12 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        java.lang.String str17 = cell15.toString();
        java.lang.String str18 = cell15.toString();
        java.lang.String str19 = cell15.toString();
        boolean boolean20 = cell15.isEmpty();
        int int21 = cell15.getValue();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell(2048, 0, cell15);
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test085");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveRight();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet6 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet6, and board2.", !(board2.equals(positionSet6) && positionSet6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test086");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell8 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell(97, (int) (short) 100, cell9);
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test087");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 1, (long) 10);
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test088");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet7, and board2.", !(board2.equals(positionSet7) && positionSet7.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test089");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet8 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet8, and board2.", !(board2.equals(positionSet8) && positionSet8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test090");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.Object obj4 = null;
        boolean boolean5 = cell0.equals(obj4);
        java.lang.String str6 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        cn.edu.gtiit.game2048.Cell cell10 = cell7.clone();
        cn.edu.gtiit.game2048.Cell cell11 = cell10.clone();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell12 = cell0.mergeWith(cell10);
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test091");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) (byte) 1);
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell8 = cell0.mergeWith(cell5);
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test092");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) 1073741824);
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test093");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.addRandomTile();
        int int13 = board9.getScore();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell16 = board9.getCell(52, (int) (short) 100);
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test094");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board5);
        boolean boolean7 = board5.moveRight();
        boolean boolean8 = board5.moveDown();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board11);
        boolean boolean13 = board5.equals((java.lang.Object) board12);
        int int14 = board5.getMaxValue();
        int int15 = board5.getMaxValue();
        boolean boolean16 = board5.moveLeft();
        boolean boolean17 = position2.equals((java.lang.Object) board5);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board5.", position2.equals(board5) == board5.equals(position2));
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test095");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet14 = board13.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet14, and board2.", !(board2.equals(positionSet14) && positionSet14.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test096");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean10 = board9.moveLeft();
        boolean boolean11 = board2.equals((java.lang.Object) board9);
        boolean boolean12 = board9.moveDown();
        cn.edu.gtiit.game2048.Board.Direction direction13 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean14 = board9.move(direction13);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction13.", board2.equals(direction13) == direction13.equals(board2));
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test097");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell4.toString();
        boolean boolean8 = cell0.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell9.clone();
        boolean boolean12 = cell9.isEmpty();
        java.lang.Object obj13 = null;
        boolean boolean14 = cell9.equals(obj13);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell15 = cell4.mergeWith(cell9);
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test098");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        boolean boolean6 = cell5.isEmpty();
        boolean boolean7 = cell0.canMergeWith(cell5);
        cn.edu.gtiit.game2048.Cell cell8 = cell5.clone();
        cn.edu.gtiit.game2048.Board.Position position11 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int12 = position11.col();
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell14 = cell13.clone();
        boolean boolean15 = position11.equals((java.lang.Object) cell14);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell16 = cell8.mergeWith(cell14);
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test099");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell4.toString();
        boolean boolean8 = cell0.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board11);
        boolean boolean13 = board11.moveRight();
        int int14 = board11.getSize();
        boolean boolean15 = board11.isWinningBoard();
        boolean boolean16 = board11.moveDown();
        boolean boolean17 = cell4.equals((java.lang.Object) board11);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell4 and board11.", cell4.equals(board11) == board11.equals(cell4));
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test100");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Direction direction13 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean14 = board12.move(direction13);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction13.", board2.equals(direction13) == direction13.equals(board2));
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test101");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet9, and board2.", !(board2.equals(positionSet9) && positionSet9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test102");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell9.clone();
        boolean boolean12 = cell9.isEmpty();
        java.lang.Object obj13 = null;
        boolean boolean14 = cell9.equals(obj13);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) 'a', 100, cell9);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test103");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean7 = position5.equals((java.lang.Object) (byte) 1);
        java.lang.String str8 = position5.toString();
        int int9 = position5.col();
        boolean boolean11 = position5.equals((java.lang.Object) (byte) 100);
        int int12 = position5.col();
        java.lang.String str13 = position5.toString();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean14 = board2.equals((java.lang.Object) position5);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test104");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(2048);
        cn.edu.gtiit.game2048.Cell cell2 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        java.lang.String str4 = cell2.toString();
        java.lang.String str5 = cell2.toString();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell6 = cell1.mergeWith(cell2);
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test105");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        boolean boolean4 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board7.addRandomTile();
        int int10 = board7.getSize();
        boolean boolean11 = board7.addRandomTile();
        boolean boolean12 = board7.hasEmptyCells();
        boolean boolean13 = cell2.equals((java.lang.Object) board7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board7.", cell0.equals(board7) == board7.equals(cell0));
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test106");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.hasEmptyCells();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell9 = board3.getCell(2048, (int) (short) 100);
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test107");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        cn.edu.gtiit.game2048.Cell cell10 = cell9.clone();
        boolean boolean11 = cell9.isEmpty();
        boolean boolean12 = cell5.canMergeWith(cell9);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell13 = cell0.mergeWith(cell9);
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test108");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        boolean boolean13 = cell10.isEmpty();
        java.lang.Object obj14 = null;
        boolean boolean15 = cell10.equals(obj14);
        cn.edu.gtiit.game2048.Cell cell16 = cell10.clone();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell(52, 1, cell10);
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test109");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        int int10 = board8.getScore();
        boolean boolean11 = board2.equals((java.lang.Object) board8);
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cell14.clone();
        cn.edu.gtiit.game2048.Cell cell16 = cell15.clone();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean17 = board2.equals((java.lang.Object) cell16);
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test110");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell0.toString();
        boolean boolean4 = cell0.isEmpty();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        java.lang.String str7 = cell5.toString();
        java.lang.String str8 = cell5.toString();
        boolean boolean9 = cell0.canMergeWith(cell5);
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        boolean boolean13 = cell10.isEmpty();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell14 = cell0.mergeWith(cell10);
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test111");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet8 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet8, and board2.", !(board2.equals(positionSet8) && positionSet8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test112");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Cell cell5 = board2.getCell(1, (int) (short) 1);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell5, and board2.", !(board2.equals(cell5) && cell5.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test113");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell7 = board2.getCell((int) ' ', 52);
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test114");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell15 = cell13.clone();
        cn.edu.gtiit.game2048.Cell cell16 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell17 = cell16.clone();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board9.setCell(97, 0, cell17);
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test115");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell2.toString();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        cn.edu.gtiit.game2048.Cell cell7 = cell6.clone();
        boolean boolean8 = cell6.isEmpty();
        boolean boolean9 = cell2.canMergeWith(cell6);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board12);
        int int16 = board12.getSize();
        boolean boolean17 = cell2.equals((java.lang.Object) int16);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board12.", cell0.equals(board12) == board12.equals(cell0));
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test116");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell8 = board5.getCell(4, 0);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell8, and board2.", !(board2.equals(cell8) && cell8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test117");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean7 = board2.move(direction6);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction6.", board2.equals(direction6) == direction6.equals(board2));
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test118");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean10 = board9.moveLeft();
        boolean boolean11 = board2.equals((java.lang.Object) board9);
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board14);
        boolean boolean16 = board14.moveRight();
        boolean boolean17 = board14.moveDown();
        int int18 = board14.getMaxValue();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean19 = board9.equals((java.lang.Object) int18);
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test119");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cell0.clone();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board4);
        boolean boolean6 = board4.moveRight();
        int int7 = board4.getSize();
        boolean boolean8 = board4.isWinningBoard();
        boolean boolean9 = board4.moveRight();
        boolean boolean10 = cell1.equals((java.lang.Object) board4);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board4.", cell0.equals(board4) == board4.equals(cell0));
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test120");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.isFull();
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board12);
        cn.edu.gtiit.game2048.Cell cell19 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        java.lang.String str22 = cell19.toString();
        boolean boolean23 = cell19.isEmpty();
        cn.edu.gtiit.game2048.Cell cell24 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str25 = cell24.toString();
        java.lang.String str26 = cell24.toString();
        java.lang.String str27 = cell24.toString();
        boolean boolean28 = cell19.canMergeWith(cell24);
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean29 = board18.equals((java.lang.Object) cell24);
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test121");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean7 = board2.move(direction6);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction6.", board2.equals(direction6) == direction6.equals(board2));
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test122");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getSize();
        int int12 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Cell cell15 = board2.getCell(0, 0);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell15, and board2.", !(board2.equals(cell15) && cell15.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test123");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        boolean boolean7 = cell4.isEmpty();
        java.lang.Object obj8 = null;
        boolean boolean9 = cell4.equals(obj8);
        cn.edu.gtiit.game2048.Cell cell10 = cell4.clone();
        boolean boolean11 = cell3.canMergeWith(cell10);
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cell14.clone();
        java.lang.String str16 = cell14.toString();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell17 = cell3.mergeWith(cell14);
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test124");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) -1, 0L);
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test125");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell2.canMergeWith(cell6);
        int int9 = cell2.getValue();
        java.lang.String str10 = cell2.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        boolean boolean19 = cell17.isEmpty();
        boolean boolean20 = cell13.canMergeWith(cell17);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell21 = cell2.mergeWith(cell13);
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test126");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 0, (long) 1073741824);
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test127");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (long) (byte) 0);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean6 = board5.moveLeft();
        int int7 = board5.getScore();
        boolean boolean8 = board5.moveRight();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean9 = board2.equals((java.lang.Object) boolean8);
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test128");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        int int12 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        java.lang.String str17 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell18 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell19 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        boolean boolean22 = cell19.isEmpty();
        java.lang.Object obj23 = null;
        boolean boolean24 = cell19.equals(obj23);
        cn.edu.gtiit.game2048.Cell cell25 = cell19.clone();
        boolean boolean26 = cell18.canMergeWith(cell25);
        int int27 = cell25.getValue();
        int int28 = cell25.getValue();
        board2.setCell(0, 0, cell25);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell15.", board2.equals(cell15) == cell15.equals(board2));
    }

    @Test
    public void test129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test129");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(2, 4);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell6, and board2.", !(board2.equals(cell6) && cell6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test130");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell15 = cell14.clone();
        board2.setCell((int) (byte) 1, 0, cell14);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell14.", board2.equals(cell14) == cell14.equals(board2));
    }

    @Test
    public void test131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test131");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        int int10 = board8.getScore();
        boolean boolean11 = board2.equals((java.lang.Object) board8);
        java.lang.Class<?> wildcardClass12 = board8.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass12, and board2.", !(board2.equals(wildcardClass12) && wildcardClass12.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test132");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.moveLeft();
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board(board20);
        boolean boolean22 = board21.moveUp();
        boolean boolean23 = board21.isLosingBoard();
        boolean boolean24 = board21.isWinningBoard();
        boolean boolean25 = board12.equals((java.lang.Object) board21);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet26 = board12.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet26, and board2.", !(board2.equals(positionSet26) && positionSet26.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test133");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean5 = board2.move(direction4);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction4.", board2.equals(direction4) == direction4.equals(board2));
    }

    @Test
    public void test134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test134");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (int) (short) 10);
        int int3 = position2.col();
        int int4 = position2.row();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board7.moveRight();
        boolean boolean10 = position2.equals((java.lang.Object) board7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board7.", position2.equals(board7) == board7.equals(position2));
    }

    @Test
    public void test135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test135");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        java.lang.Class<?> wildcardClass14 = board13.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass14, and board2.", !(board2.equals(wildcardClass14) && wildcardClass14.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test136");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.isFull();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet18 = board12.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet18, and board2.", !(board2.equals(positionSet18) && positionSet18.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test137");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.isFull();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell13 = board2.getCell((int) ' ', (-1));
    }

    @Test
    public void test138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test138");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        int int8 = board7.getSize();
        int int9 = board7.getMaxValue();
        java.lang.Class<?> wildcardClass10 = board7.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass10, and board2.", !(board2.equals(wildcardClass10) && wildcardClass10.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test139");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell0.toString();
        boolean boolean4 = cell0.isEmpty();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        java.lang.String str7 = cell5.toString();
        java.lang.String str8 = cell5.toString();
        boolean boolean9 = cell0.canMergeWith(cell5);
        cn.edu.gtiit.game2048.Cell cell10 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        java.lang.String str14 = cell13.toString();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell15 = cell10.mergeWith(cell13);
    }

    @Test
    public void test140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test140");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet12 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet12, and board2.", !(board2.equals(positionSet12) && positionSet12.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test141");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board(board19);
        boolean boolean21 = board19.moveRight();
        boolean boolean22 = board19.moveDown();
        cn.edu.gtiit.game2048.Board board25 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board(board25);
        boolean boolean27 = board19.equals((java.lang.Object) board26);
        boolean boolean28 = board19.moveLeft();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean29 = board12.equals((java.lang.Object) boolean28);
    }

    @Test
    public void test142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test142");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell8 = cell7.clone();
        java.lang.String str9 = cell7.toString();
        boolean boolean11 = cell7.equals((java.lang.Object) 10L);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell12 = cell4.mergeWith(cell7);
    }

    @Test
    public void test143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test143");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.addRandomTile();
        boolean boolean13 = board9.moveUp();
        boolean boolean14 = board9.isWinningBoard();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell17 = board9.getCell((int) (byte) 100, (int) (byte) -1);
    }

    @Test
    public void test144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test144");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell10 = cell9.clone();
        int int11 = cell9.getValue();
        boolean boolean12 = cell9.isEmpty();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) (short) -1, (int) (short) 0, cell9);
    }

    @Test
    public void test145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test145");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        cn.edu.gtiit.game2048.Board.Position position13 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int14 = position13.col();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell16 = cell15.clone();
        boolean boolean17 = position13.equals((java.lang.Object) cell16);
        cn.edu.gtiit.game2048.Cell cell18 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Cell cell20 = cell18.clone();
        boolean boolean21 = cell20.isEmpty();
        boolean boolean22 = cell16.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        cn.edu.gtiit.game2048.Cell cell26 = cell25.clone();
        cn.edu.gtiit.game2048.Cell cell27 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Cell cell29 = cell27.clone();
        java.lang.String str30 = cell27.toString();
        boolean boolean31 = cell27.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str33 = cell32.toString();
        java.lang.String str34 = cell32.toString();
        java.lang.String str35 = cell32.toString();
        boolean boolean36 = cell27.canMergeWith(cell32);
        cn.edu.gtiit.game2048.Cell cell37 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str38 = cell37.toString();
        cn.edu.gtiit.game2048.Cell cell39 = cell37.clone();
        java.lang.String str40 = cell39.toString();
        boolean boolean41 = cell27.canMergeWith(cell39);
        boolean boolean42 = cell25.canMergeWith(cell39);
        boolean boolean43 = cell16.canMergeWith(cell39);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) '#', (-1), cell16);
    }

    @Test
    public void test146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test146");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int11 = position10.col();
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell13 = cell12.clone();
        boolean boolean14 = position10.equals((java.lang.Object) cell13);
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        boolean boolean18 = cell17.isEmpty();
        boolean boolean19 = cell13.canMergeWith(cell17);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) (short) 1, 2048, cell13);
    }

    @Test
    public void test147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test147");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 0, (long) 1073741824);
    }

    @Test
    public void test148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test148");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int10 = position9.col();
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell12 = cell11.clone();
        boolean boolean13 = position9.equals((java.lang.Object) cell12);
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        boolean boolean17 = cell16.isEmpty();
        boolean boolean18 = cell12.canMergeWith(cell16);
        cn.edu.gtiit.game2048.Cell cell19 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell22 = cell21.clone();
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        java.lang.String str26 = cell23.toString();
        boolean boolean27 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Cell cell28 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str29 = cell28.toString();
        java.lang.String str30 = cell28.toString();
        java.lang.String str31 = cell28.toString();
        boolean boolean32 = cell23.canMergeWith(cell28);
        cn.edu.gtiit.game2048.Cell cell33 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str34 = cell33.toString();
        cn.edu.gtiit.game2048.Cell cell35 = cell33.clone();
        java.lang.String str36 = cell35.toString();
        boolean boolean37 = cell23.canMergeWith(cell35);
        boolean boolean38 = cell21.canMergeWith(cell35);
        boolean boolean39 = cell12.canMergeWith(cell35);
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean40 = board2.equals((java.lang.Object) cell12);
    }

    @Test
    public void test149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test149");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        boolean boolean10 = cell7.isEmpty();
        java.lang.Object obj11 = null;
        boolean boolean12 = cell7.equals(obj11);
        cn.edu.gtiit.game2048.Cell cell13 = cell7.clone();
        boolean boolean14 = cell7.isEmpty();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) (short) -1, 97, cell7);
    }

    @Test
    public void test150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test150");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        boolean boolean7 = cell4.isEmpty();
        java.lang.Object obj8 = null;
        boolean boolean9 = cell4.equals(obj8);
        cn.edu.gtiit.game2048.Cell cell10 = cell4.clone();
        int int11 = cell10.getValue();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell12 = cell0.mergeWith(cell10);
    }

    @Test
    public void test151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test151");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell4.toString();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell8 = cell0.mergeWith(cell4);
    }

    @Test
    public void test152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test152");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, (long) (short) 1);
    }

    @Test
    public void test153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test153");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean10 = board9.moveLeft();
        boolean boolean11 = board2.equals((java.lang.Object) board9);
        boolean boolean12 = board9.moveDown();
        boolean boolean13 = board9.moveUp();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet14 = board9.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet14, and board2.", !(board2.equals(positionSet14) && positionSet14.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test154");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int5 = board4.getSize();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board4);
        boolean boolean7 = cell0.equals((java.lang.Object) board6);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board4.", cell0.equals(board4) == board4.equals(cell0));
    }

    @Test
    public void test155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test155");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        java.lang.String str4 = cell2.toString();
        boolean boolean6 = cell2.equals((java.lang.Object) 10L);
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        cn.edu.gtiit.game2048.Cell cell10 = cell9.clone();
        boolean boolean11 = cell9.isEmpty();
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell16 = cell15.clone();
        int int17 = cell16.getValue();
        boolean boolean18 = cell9.canMergeWith(cell16);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell19 = cell2.mergeWith(cell9);
    }

    @Test
    public void test156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test156");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        boolean boolean6 = cell5.isEmpty();
        boolean boolean7 = cell0.canMergeWith(cell5);
        cn.edu.gtiit.game2048.Cell cell8 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell10 = cell8.clone();
        java.lang.String str11 = cell8.toString();
        boolean boolean12 = cell8.isEmpty();
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        java.lang.String str15 = cell13.toString();
        java.lang.String str16 = cell13.toString();
        boolean boolean17 = cell8.canMergeWith(cell13);
        cn.edu.gtiit.game2048.Cell cell18 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Cell cell20 = cell18.clone();
        java.lang.String str21 = cell20.toString();
        boolean boolean22 = cell8.canMergeWith(cell20);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell23 = cell5.mergeWith(cell8);
    }

    @Test
    public void test157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test157");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        java.lang.String str4 = cell2.toString();
        int int5 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell6 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        java.lang.String str9 = cell6.toString();
        java.lang.String str10 = cell6.toString();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell11 = cell2.mergeWith(cell6);
    }

    @Test
    public void test158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test158");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        int int10 = board8.getScore();
        boolean boolean11 = board2.equals((java.lang.Object) board8);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell14 = board2.getCell(10, 2048);
    }

    @Test
    public void test159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test159");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) 35);
        cn.edu.gtiit.game2048.Cell cell5 = board2.getCell((int) (byte) 0, (int) (short) 1);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell5, and board2.", !(board2.equals(cell5) && cell5.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test160");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        int int5 = board2.getScore();
        java.lang.Class<?> wildcardClass6 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass6, and board2.", !(board2.equals(wildcardClass6) && wildcardClass6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test161");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board8.moveUp();
        boolean boolean10 = board2.equals((java.lang.Object) board8);
        java.lang.Class<?> wildcardClass11 = board8.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass11, and board2.", !(board2.equals(wildcardClass11) && wildcardClass11.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test162");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int3 = position2.col();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveRight();
        boolean boolean9 = board6.moveDown();
        int int10 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(board13);
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board17);
        boolean boolean19 = board17.moveLeft();
        int int20 = board17.getMaxValue();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board(board23);
        int int25 = board23.getScore();
        boolean boolean26 = board17.equals((java.lang.Object) board23);
        boolean boolean27 = board14.equals((java.lang.Object) board23);
        boolean boolean28 = board23.moveLeft();
        boolean boolean29 = board23.moveDown();
        boolean boolean30 = board23.isFull();
        boolean boolean31 = board6.equals((java.lang.Object) board23);
        boolean boolean32 = position2.equals((java.lang.Object) board23);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board6.", position2.equals(board6) == board6.equals(position2));
    }

    @Test
    public void test163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test163");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.addRandomTile();
        int int9 = board2.getSize();
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, (int) (byte) 1);
        java.lang.Class<?> wildcardClass13 = position12.getClass();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean14 = board2.equals((java.lang.Object) position12);
    }

    @Test
    public void test164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test164");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        java.lang.Class<?> wildcardClass7 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass7, and board2.", !(board2.equals(wildcardClass7) && wildcardClass7.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test165");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        java.lang.Class<?> wildcardClass12 = board9.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass12, and board2.", !(board2.equals(wildcardClass12) && wildcardClass12.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test166");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.isWinningBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet8 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet8, and board2.", !(board2.equals(positionSet8) && positionSet8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test167");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 97);
        boolean boolean3 = board2.addRandomTile();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean5 = board2.equals((java.lang.Object) 1.0f);
    }

    @Test
    public void test168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test168");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.moveLeft();
        boolean boolean18 = board12.moveRight();
        boolean boolean19 = board12.isLosingBoard();
        boolean boolean20 = board12.hasEmptyCells();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell23 = board12.getCell((int) '4', 35);
    }

    @Test
    public void test169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test169");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        boolean boolean13 = cell10.isEmpty();
        java.lang.Object obj14 = null;
        boolean boolean15 = cell10.equals(obj14);
        java.lang.String str16 = cell10.toString();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) (short) 1, 52, cell10);
    }

    @Test
    public void test170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test170");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean10 = board9.moveLeft();
        boolean boolean11 = board2.equals((java.lang.Object) board9);
        boolean boolean12 = board9.moveUp();
        boolean boolean13 = board9.isLosingBoard();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board9.move(direction14);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction14.", board2.equals(direction14) == direction14.equals(board2));
    }

    @Test
    public void test171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test171");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isLosingBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board9.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet11, and board2.", !(board2.equals(positionSet11) && positionSet11.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test172");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.moveLeft();
        boolean boolean18 = board12.moveRight();
        boolean boolean19 = board12.isLosingBoard();
        boolean boolean20 = board12.hasEmptyCells();
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        java.lang.String str26 = cell23.toString();
        boolean boolean27 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Cell cell28 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str29 = cell28.toString();
        java.lang.String str30 = cell28.toString();
        java.lang.String str31 = cell28.toString();
        boolean boolean32 = cell23.canMergeWith(cell28);
        cn.edu.gtiit.game2048.Cell cell33 = cell28.clone();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board12.setCell((int) (short) -1, (-1), cell28);
    }

    @Test
    public void test173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test173");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell2.canMergeWith(cell6);
        int int9 = cell2.getValue();
        int int10 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        boolean boolean14 = cell11.isEmpty();
        java.lang.Object obj15 = null;
        boolean boolean16 = cell11.equals(obj15);
        cn.edu.gtiit.game2048.Cell cell17 = cell11.clone();
        boolean boolean18 = cell11.isEmpty();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell19 = cell2.mergeWith(cell11);
    }

    @Test
    public void test174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test174");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        int int5 = board2.getScore();
        int int6 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell9.clone();
        java.lang.String str12 = cell9.toString();
        boolean boolean13 = cell9.isEmpty();
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        java.lang.String str16 = cell14.toString();
        java.lang.String str17 = cell14.toString();
        boolean boolean18 = cell9.canMergeWith(cell14);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell(52, 1, cell14);
    }

    @Test
    public void test175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test175");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet8 = board7.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet8, and board2.", !(board2.equals(positionSet8) && positionSet8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test176");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) -1);
    }

    @Test
    public void test177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test177");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean8 = board2.move(direction7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction7.", board2.equals(direction7) == direction7.equals(board2));
    }

    @Test
    public void test178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test178");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board13.getSize();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, (long) ' ');
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean18 = board13.equals((java.lang.Object) ' ');
    }

    @Test
    public void test179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test179");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        boolean boolean7 = cell4.isEmpty();
        java.lang.Object obj8 = null;
        boolean boolean9 = cell4.equals(obj8);
        cn.edu.gtiit.game2048.Cell cell10 = cell4.clone();
        boolean boolean11 = cell3.canMergeWith(cell10);
        int int12 = cell10.getValue();
        int int13 = cell10.getValue();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board16);
        boolean boolean18 = board17.moveUp();
        boolean boolean19 = board17.isWinningBoard();
        boolean boolean20 = board17.moveLeft();
        boolean boolean21 = cell10.equals((java.lang.Object) boolean20);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board16.", cell0.equals(board16) == board16.equals(cell0));
    }

    @Test
    public void test180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test180");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.hasEmptyCells();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell7 = board3.getCell((int) (short) 100, (int) (short) 10);
    }

    @Test
    public void test181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test181");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        int int3 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        java.lang.String str6 = cell4.toString();
        java.lang.String str7 = cell4.toString();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell8 = cell2.mergeWith(cell4);
    }

    @Test
    public void test182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test182");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.isFull();
        boolean boolean11 = board2.isFull();
        cn.edu.gtiit.game2048.Board.Direction direction12 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean13 = board2.move(direction12);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction12.", board2.equals(direction12) == direction12.equals(board2));
    }

    @Test
    public void test183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test183");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet7, and board2.", !(board2.equals(positionSet7) && positionSet7.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test184");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) 35);
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean9 = board3.equals((java.lang.Object) (short) 100);
    }

    @Test
    public void test185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test185");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.isWinningBoard();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell((int) '#', 52);
    }

    @Test
    public void test186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test186");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, (int) (short) 0);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board5);
        boolean boolean7 = board5.moveRight();
        boolean boolean8 = board5.isWinningBoard();
        boolean boolean9 = board5.moveRight();
        boolean boolean10 = board5.moveDown();
        boolean boolean11 = position2.equals((java.lang.Object) boolean10);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board5.", position2.equals(board5) == board5.equals(position2));
    }

    @Test
    public void test187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test187");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell0.toString();
        boolean boolean4 = cell0.isEmpty();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        java.lang.String str7 = cell5.toString();
        java.lang.String str8 = cell5.toString();
        boolean boolean9 = cell0.canMergeWith(cell5);
        cn.edu.gtiit.game2048.Cell cell10 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell10.canMergeWith(cell12);
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        cn.edu.gtiit.game2048.Cell cell17 = cell16.clone();
        java.lang.String str18 = cell16.toString();
        cn.edu.gtiit.game2048.Board.Position position21 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int22 = position21.col();
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell24 = cell23.clone();
        boolean boolean25 = position21.equals((java.lang.Object) cell24);
        cn.edu.gtiit.game2048.Cell cell26 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str27 = cell26.toString();
        cn.edu.gtiit.game2048.Cell cell28 = cell26.clone();
        boolean boolean29 = cell28.isEmpty();
        boolean boolean30 = cell24.canMergeWith(cell28);
        cn.edu.gtiit.game2048.Cell cell31 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str32 = cell31.toString();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        cn.edu.gtiit.game2048.Cell cell34 = cell33.clone();
        cn.edu.gtiit.game2048.Cell cell35 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str36 = cell35.toString();
        cn.edu.gtiit.game2048.Cell cell37 = cell35.clone();
        java.lang.String str38 = cell35.toString();
        boolean boolean39 = cell35.isEmpty();
        cn.edu.gtiit.game2048.Cell cell40 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str41 = cell40.toString();
        java.lang.String str42 = cell40.toString();
        java.lang.String str43 = cell40.toString();
        boolean boolean44 = cell35.canMergeWith(cell40);
        cn.edu.gtiit.game2048.Cell cell45 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str46 = cell45.toString();
        cn.edu.gtiit.game2048.Cell cell47 = cell45.clone();
        java.lang.String str48 = cell47.toString();
        boolean boolean49 = cell35.canMergeWith(cell47);
        boolean boolean50 = cell33.canMergeWith(cell47);
        boolean boolean51 = cell24.canMergeWith(cell47);
        boolean boolean52 = cell16.canMergeWith(cell47);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell53 = cell10.mergeWith(cell47);
    }

    @Test
    public void test188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test188");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean5 = board2.move(direction4);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction4.", board2.equals(direction4) == direction4.equals(board2));
    }

    @Test
    public void test189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test189");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        int int8 = board7.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board7.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet9, and board2.", !(board2.equals(positionSet9) && positionSet9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test190");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet3 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet3, and board2.", !(board2.equals(positionSet3) && positionSet3.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test191");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isLosingBoard();
        java.lang.Class<?> wildcardClass11 = board9.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass11, and board2.", !(board2.equals(wildcardClass11) && wildcardClass11.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test192");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell4.toString();
        boolean boolean8 = cell0.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(2048);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell11 = cell0.mergeWith(cell10);
    }

    @Test
    public void test193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test193");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.addRandomTile();
        boolean boolean13 = board9.moveUp();
        cn.edu.gtiit.game2048.Cell cell16 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        boolean boolean19 = cell16.isEmpty();
        java.lang.Object obj20 = null;
        boolean boolean21 = cell16.equals(obj20);
        cn.edu.gtiit.game2048.Cell cell22 = cell16.clone();
        boolean boolean23 = cell16.isEmpty();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board9.setCell((int) (short) -1, 2048, cell16);
    }

    @Test
    public void test194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test194");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell8 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell10 = cell8.clone();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) '4', (int) (byte) 100, cell10);
    }

    @Test
    public void test195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test195");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) -1, (long) 52);
    }

    @Test
    public void test196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test196");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean6 = board2.move(direction5);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction5.", board2.equals(direction5) == direction5.equals(board2));
    }

    @Test
    public void test197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test197");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        boolean boolean13 = cell12.isEmpty();
        java.lang.String str14 = cell12.toString();
        boolean boolean15 = cell12.isEmpty();
        board2.setCell((int) (byte) 0, (int) (byte) 10, cell12);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell10.", board2.equals(cell10) == cell10.equals(board2));
    }

    @Test
    public void test198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test198");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean13 = board2.moveUp();
        cn.edu.gtiit.game2048.Cell cell16 = board2.getCell(35, 2);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell16, and board2.", !(board2.equals(cell16) && cell16.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test199");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        java.lang.Class<?> wildcardClass6 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass6, and board2.", !(board2.equals(wildcardClass6) && wildcardClass6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test200");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.isFull();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet10 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet10, and board2.", !(board2.equals(positionSet10) && positionSet10.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test201");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell6 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        java.lang.String str9 = cell6.toString();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell10 = cell0.mergeWith(cell6);
    }

    @Test
    public void test202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test202");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        int int9 = board7.getScore();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean11 = board7.moveLeft();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean13 = board7.isLosingBoard();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean15 = board14.hasEmptyCells();
        boolean boolean16 = position2.equals((java.lang.Object) board14);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board7.", position2.equals(board7) == board7.equals(position2));
    }

    @Test
    public void test203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test203");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(97);
    }

    @Test
    public void test204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test204");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.addRandomTile();
        int int13 = board9.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board9.getCell(0, 1);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell16, and board2.", !(board2.equals(cell16) && cell16.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test205");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = board2.move(direction8);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction8.", board2.equals(direction8) == direction8.equals(board2));
    }

    @Test
    public void test206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test206");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet5 = board3.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet5, and board2.", !(board2.equals(positionSet5) && positionSet5.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test207");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        int int6 = board5.getMaxValue();
        java.lang.Class<?> wildcardClass7 = board5.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass7, and board2.", !(board2.equals(wildcardClass7) && wildcardClass7.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test208");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell8 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        int int10 = cell9.getValue();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) (byte) -1, (int) (short) 10, cell9);
    }

    @Test
    public void test209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test209");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 0, (-1L));
    }

    @Test
    public void test210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test210");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.Object obj4 = null;
        boolean boolean5 = cell0.equals(obj4);
        java.lang.String str6 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        boolean boolean10 = cell7.isEmpty();
        java.lang.String str11 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell7.clone();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell13 = cell0.mergeWith(cell7);
    }

    @Test
    public void test211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test211");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveRight();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean5 = board2.move(direction4);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction4.", board2.equals(direction4) == direction4.equals(board2));
    }

    @Test
    public void test212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test212");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int3 = position2.col();
        cn.edu.gtiit.game2048.Board.Position position6 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int7 = position6.col();
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int11 = position10.col();
        boolean boolean12 = position6.equals((java.lang.Object) int11);
        int int13 = position6.row();
        boolean boolean14 = position2.equals((java.lang.Object) int13);
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board17);
        boolean boolean19 = position2.equals((java.lang.Object) board18);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board17.", position2.equals(board17) == board17.equals(position2));
    }

    @Test
    public void test213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test213");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.isLosingBoard();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell(2048, 0);
    }

    @Test
    public void test214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test214");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell2.canMergeWith(cell6);
        cn.edu.gtiit.game2048.Cell cell9 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        boolean boolean13 = cell10.isEmpty();
        java.lang.Object obj14 = null;
        boolean boolean15 = cell10.equals(obj14);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell16 = cell6.mergeWith(cell10);
    }

    @Test
    public void test215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test215");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell2.canMergeWith(cell6);
        int int9 = cell2.getValue();
        java.lang.String str10 = cell2.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        java.lang.String str17 = cell14.toString();
        java.lang.String str18 = cell14.toString();
        boolean boolean19 = cell11.equals((java.lang.Object) str18);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell20 = cell2.mergeWith(cell11);
    }

    @Test
    public void test216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test216");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.hasEmptyCells();
        boolean boolean7 = board3.hasEmptyCells();
        boolean boolean8 = board3.hasEmptyCells();
        boolean boolean9 = board3.moveUp();
        cn.edu.gtiit.game2048.Cell cell12 = board3.getCell((int) (short) 0, (int) (byte) 0);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell12, and board2.", !(board2.equals(cell12) && cell12.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test217");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell0.toString();
        java.lang.String str4 = cell0.toString();
        boolean boolean5 = cell0.isEmpty();
        cn.edu.gtiit.game2048.Cell cell6 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell10 = cell9.clone();
        cn.edu.gtiit.game2048.Cell cell11 = cell10.clone();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell13 = cell0.mergeWith(cell10);
    }

    @Test
    public void test218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test218");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.addRandomTile();
        int int9 = board2.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet10 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet10, and board2.", !(board2.equals(positionSet10) && positionSet10.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test219");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell19 = cell17.clone();
        boolean boolean20 = cell19.isEmpty();
        boolean boolean21 = cell14.canMergeWith(cell19);
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean22 = board13.equals((java.lang.Object) cell14);
    }

    @Test
    public void test220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test220");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.Object obj4 = null;
        boolean boolean5 = cell0.equals(obj4);
        cn.edu.gtiit.game2048.Cell cell6 = cell0.clone();
        boolean boolean7 = cell0.isEmpty();
        int int8 = cell0.getValue();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(10, (long) 35);
        boolean boolean12 = cell0.equals((java.lang.Object) 10);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board11.", cell0.equals(board11) == board11.equals(cell0));
    }

    @Test
    public void test221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test221");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        boolean boolean4 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board7.moveDown();
        boolean boolean10 = board7.moveDown();
        boolean boolean11 = board7.isFull();
        int int12 = board7.getMaxValue();
        int int13 = board7.getSize();
        boolean boolean14 = board7.isLosingBoard();
        int int15 = board7.getMaxValue();
        boolean boolean16 = cell2.equals((java.lang.Object) board7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board7.", cell0.equals(board7) == board7.equals(cell0));
    }

    @Test
    public void test222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test222");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean10 = board9.moveLeft();
        boolean boolean11 = board2.equals((java.lang.Object) board9);
        int int12 = board9.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet13 = board9.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet13, and board2.", !(board2.equals(positionSet13) && positionSet13.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test223");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell0.clone();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board8.moveRight();
        boolean boolean11 = board8.moveDown();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board14);
        boolean boolean16 = board8.equals((java.lang.Object) board15);
        int int17 = board15.getSize();
        boolean boolean18 = cell5.equals((java.lang.Object) board15);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board8.", cell0.equals(board8) == board8.equals(cell0));
    }

    @Test
    public void test224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test224");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean9 = board2.move(direction8);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction8.", board2.equals(direction8) == direction8.equals(board2));
    }

    @Test
    public void test225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test225");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        boolean boolean6 = board3.moveLeft();
        boolean boolean7 = board3.moveDown();
        boolean boolean8 = board3.moveLeft();
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        boolean boolean14 = cell11.isEmpty();
        java.lang.Object obj15 = null;
        boolean boolean16 = cell11.equals(obj15);
        cn.edu.gtiit.game2048.Cell cell17 = cell11.clone();
        boolean boolean18 = cell11.isEmpty();
        int int19 = cell11.getValue();
        board3.setCell(1, 10, cell11);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell11.", board2.equals(cell11) == cell11.equals(board2));
    }

    @Test
    public void test226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test226");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.isFull();
        java.lang.Class<?> wildcardClass18 = board12.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass18, and board2.", !(board2.equals(wildcardClass18) && wildcardClass18.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test227");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board9);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(board13);
        boolean boolean15 = board13.moveLeft();
        int int16 = board13.getMaxValue();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board(board19);
        int int21 = board19.getScore();
        boolean boolean22 = board13.equals((java.lang.Object) board19);
        boolean boolean23 = board10.equals((java.lang.Object) board19);
        boolean boolean24 = board19.moveLeft();
        boolean boolean25 = board19.moveDown();
        boolean boolean26 = board19.isFull();
        boolean boolean27 = board2.equals((java.lang.Object) board19);
        java.lang.Class<?> wildcardClass28 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass28, and board2.", !(board2.equals(wildcardClass28) && wildcardClass28.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test228");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean7 = board2.move(direction6);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction6.", board2.equals(direction6) == direction6.equals(board2));
    }

    @Test
    public void test229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test229");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveLeft();
        java.lang.Class<?> wildcardClass9 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass9, and board2.", !(board2.equals(wildcardClass9) && wildcardClass9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test230");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        int int10 = board8.getScore();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean12 = board8.moveLeft();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean14 = board8.isLosingBoard();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean16 = board15.isFull();
        boolean boolean17 = board15.isWinningBoard();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean18 = board2.equals((java.lang.Object) boolean17);
    }

    @Test
    public void test231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test231");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.Object obj4 = null;
        boolean boolean5 = cell0.equals(obj4);
        cn.edu.gtiit.game2048.Cell cell6 = cell0.clone();
        boolean boolean7 = cell0.isEmpty();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, 0L);
        int int11 = board10.getMaxValue();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board14);
        boolean boolean16 = board14.moveRight();
        boolean boolean17 = board14.moveDown();
        int int18 = board14.getMaxValue();
        boolean boolean19 = board14.isFull();
        boolean boolean20 = board10.equals((java.lang.Object) board14);
        boolean boolean21 = cell0.equals((java.lang.Object) boolean20);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board10.", cell0.equals(board10) == board10.equals(cell0));
    }

    @Test
    public void test232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test232");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        boolean boolean8 = position2.equals((java.lang.Object) (byte) 100);
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell9.clone();
        cn.edu.gtiit.game2048.Cell cell12 = cell9.clone();
        cn.edu.gtiit.game2048.Cell cell13 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell14 = cell13.clone();
        boolean boolean15 = position2.equals((java.lang.Object) cell14);
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean19 = board18.moveLeft();
        boolean boolean20 = board18.isFull();
        boolean boolean21 = board18.isLosingBoard();
        boolean boolean22 = board18.moveDown();
        boolean boolean23 = cell14.equals((java.lang.Object) boolean22);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board18.", position2.equals(board18) == board18.equals(position2));
    }

    @Test
    public void test233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test233");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        int int6 = board4.getMaxValue();
        java.lang.Class<?> wildcardClass7 = board4.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass7, and board2.", !(board2.equals(wildcardClass7) && wildcardClass7.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test234");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) (-1));
    }

    @Test
    public void test235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test235");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.moveLeft();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell15 = board9.getCell((int) (byte) 0, (int) (byte) 100);
    }

    @Test
    public void test236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test236");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.moveLeft();
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board12);
        cn.edu.gtiit.game2048.Cell cell21 = board18.getCell((int) (byte) 1, (int) (byte) 1);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell21, and board2.", !(board2.equals(cell21) && cell21.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test237");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction9 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean10 = board2.move(direction9);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction9.", board2.equals(direction9) == direction9.equals(board2));
    }

    @Test
    public void test238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test238");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        boolean boolean4 = position2.equals((java.lang.Object) (short) 0);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board7.moveLeft();
        boolean boolean10 = board7.moveUp();
        boolean boolean11 = position2.equals((java.lang.Object) board7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board7.", position2.equals(board7) == board7.equals(position2));
    }

    @Test
    public void test239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test239");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int3 = position2.col();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveRight();
        boolean boolean9 = board6.moveDown();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        boolean boolean14 = board6.equals((java.lang.Object) board13);
        int int15 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean17 = position2.equals((java.lang.Object) board6);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board6.", position2.equals(board6) == board6.equals(position2));
    }

    @Test
    public void test240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test240");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet8 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet8, and board2.", !(board2.equals(positionSet8) && positionSet8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test241");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(52, (long) (byte) 10);
        boolean boolean3 = board2.addRandomTile();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet4, and board2.", !(board2.equals(positionSet4) && positionSet4.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test242");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, (int) ' ');
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board5);
        int int7 = board5.getScore();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board5);
        boolean boolean9 = board5.moveLeft();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board5);
        int int11 = board10.getSize();
        int int12 = board10.getMaxValue();
        boolean boolean13 = board10.hasEmptyCells();
        boolean boolean14 = position2.equals((java.lang.Object) boolean13);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board5.", position2.equals(board5) == board5.equals(position2));
    }

    @Test
    public void test243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test243");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(board13);
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board17);
        boolean boolean19 = board17.moveLeft();
        int int20 = board17.getMaxValue();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board(board23);
        int int25 = board23.getScore();
        boolean boolean26 = board17.equals((java.lang.Object) board23);
        boolean boolean27 = board14.equals((java.lang.Object) board23);
        boolean boolean28 = board23.moveLeft();
        boolean boolean29 = board23.moveDown();
        boolean boolean30 = board9.equals((java.lang.Object) board23);
        java.lang.Class<?> wildcardClass31 = board23.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass31, and board2.", !(board2.equals(wildcardClass31) && wildcardClass31.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test244");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        int int8 = board7.getSize();
        java.lang.Class<?> wildcardClass9 = board7.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass9, and board2.", !(board2.equals(wildcardClass9) && wildcardClass9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test245");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        int int6 = board4.getMaxValue();
        int int7 = board4.getMaxValue();
        java.lang.Class<?> wildcardClass8 = board4.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass8, and board2.", !(board2.equals(wildcardClass8) && wildcardClass8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test246");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        boolean boolean8 = position2.equals((java.lang.Object) (byte) 100);
        int int9 = position2.col();
        java.lang.String str10 = position2.toString();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(board13);
        int int15 = board13.getScore();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board(board13);
        boolean boolean17 = board13.moveLeft();
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board13);
        boolean boolean19 = position2.equals((java.lang.Object) board13);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board13.", position2.equals(board13) == board13.equals(position2));
    }

    @Test
    public void test247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test247");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, 1073741824);
        int int3 = position2.row();
        int int4 = position2.col();
        int int5 = position2.col();
        int int6 = position2.col();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board9);
        boolean boolean11 = board9.hasEmptyCells();
        boolean boolean12 = position2.equals((java.lang.Object) boolean11);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board9.", position2.equals(board9) == board9.equals(position2));
    }

    @Test
    public void test248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test248");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.isFull();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board9.moveUp();
        boolean boolean11 = board9.isLosingBoard();
        boolean boolean12 = board9.hasEmptyCells();
        boolean boolean13 = board9.hasEmptyCells();
        boolean boolean14 = board9.hasEmptyCells();
        boolean boolean15 = board9.moveUp();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean16 = board2.equals((java.lang.Object) boolean15);
    }

    @Test
    public void test249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test249");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.hasEmptyCells();
        boolean boolean7 = board2.moveDown();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(100, 100);
    }

    @Test
    public void test250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test250");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.isFull();
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board12);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet19 = board18.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet19, and board2.", !(board2.equals(positionSet19) && positionSet19.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test251");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isFull();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet5 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet5, and board2.", !(board2.equals(positionSet5) && positionSet5.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test252");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.row();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board9);
        int int11 = board9.getScore();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board9);
        boolean boolean13 = position2.equals((java.lang.Object) board12);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board9.", position2.equals(board9) == board9.equals(position2));
    }

    @Test
    public void test253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test253");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell2.canMergeWith(cell6);
        int int9 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell15 = cell13.clone();
        boolean boolean16 = cell15.isEmpty();
        boolean boolean17 = cell10.canMergeWith(cell15);
        boolean boolean18 = cell2.canMergeWith(cell15);
        cn.edu.gtiit.game2048.Cell cell19 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        boolean boolean22 = cell21.isEmpty();
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        java.lang.String str26 = cell25.toString();
        boolean boolean27 = cell21.canMergeWith(cell25);
        int int28 = cell21.getValue();
        java.lang.String str29 = cell21.toString();
        boolean boolean30 = cell15.canMergeWith(cell21);
        cn.edu.gtiit.game2048.Cell cell31 = cell21.clone();
        cn.edu.gtiit.game2048.Cell cell32 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str33 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell34 = cell32.clone();
        boolean boolean35 = cell34.isEmpty();
        cn.edu.gtiit.game2048.Cell cell36 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str37 = cell36.toString();
        cn.edu.gtiit.game2048.Cell cell38 = cell36.clone();
        java.lang.String str39 = cell38.toString();
        boolean boolean40 = cell34.canMergeWith(cell38);
        int int41 = cell34.getValue();
        cn.edu.gtiit.game2048.Cell cell42 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str43 = cell42.toString();
        cn.edu.gtiit.game2048.Cell cell44 = cell42.clone();
        cn.edu.gtiit.game2048.Cell cell45 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str46 = cell45.toString();
        cn.edu.gtiit.game2048.Cell cell47 = cell45.clone();
        boolean boolean48 = cell47.isEmpty();
        boolean boolean49 = cell42.canMergeWith(cell47);
        boolean boolean50 = cell34.canMergeWith(cell47);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell51 = cell21.mergeWith(cell47);
    }

    @Test
    public void test254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test254");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        int int5 = board2.getScore();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.hasEmptyCells();
        java.lang.Class<?> wildcardClass8 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass8, and board2.", !(board2.equals(wildcardClass8) && wildcardClass8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test255");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int3 = position2.col();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell5 = cell4.clone();
        boolean boolean6 = position2.equals((java.lang.Object) cell5);
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        boolean boolean10 = cell9.isEmpty();
        boolean boolean11 = cell5.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cell14.clone();
        cn.edu.gtiit.game2048.Cell cell16 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        java.lang.String str19 = cell16.toString();
        boolean boolean20 = cell16.isEmpty();
        cn.edu.gtiit.game2048.Cell cell21 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str22 = cell21.toString();
        java.lang.String str23 = cell21.toString();
        java.lang.String str24 = cell21.toString();
        boolean boolean25 = cell16.canMergeWith(cell21);
        cn.edu.gtiit.game2048.Cell cell26 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str27 = cell26.toString();
        cn.edu.gtiit.game2048.Cell cell28 = cell26.clone();
        java.lang.String str29 = cell28.toString();
        boolean boolean30 = cell16.canMergeWith(cell28);
        boolean boolean31 = cell14.canMergeWith(cell28);
        boolean boolean32 = cell5.canMergeWith(cell28);
        java.lang.String str33 = cell5.toString();
        cn.edu.gtiit.game2048.Board.Position position36 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int37 = position36.col();
        cn.edu.gtiit.game2048.Cell cell38 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell39 = cell38.clone();
        boolean boolean40 = position36.equals((java.lang.Object) cell39);
        cn.edu.gtiit.game2048.Cell cell41 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str42 = cell41.toString();
        cn.edu.gtiit.game2048.Cell cell43 = cell41.clone();
        boolean boolean44 = cell43.isEmpty();
        boolean boolean45 = cell39.canMergeWith(cell43);
        cn.edu.gtiit.game2048.Cell cell46 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str47 = cell46.toString();
        cn.edu.gtiit.game2048.Cell cell48 = cell46.clone();
        cn.edu.gtiit.game2048.Cell cell49 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str50 = cell49.toString();
        cn.edu.gtiit.game2048.Cell cell51 = cell49.clone();
        boolean boolean52 = cell51.isEmpty();
        boolean boolean53 = cell46.canMergeWith(cell51);
        cn.edu.gtiit.game2048.Cell cell54 = cell51.clone();
        boolean boolean56 = cell51.equals((java.lang.Object) ' ');
        boolean boolean57 = cell43.canMergeWith(cell51);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell58 = cell5.mergeWith(cell51);
    }

    @Test
    public void test256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test256");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cell0.clone();
        cn.edu.gtiit.game2048.Board.Position position4 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean6 = position4.equals((java.lang.Object) (byte) 1);
        java.lang.String str7 = position4.toString();
        int int8 = position4.col();
        boolean boolean10 = position4.equals((java.lang.Object) (byte) 100);
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        cn.edu.gtiit.game2048.Cell cell14 = cell11.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cell14.clone();
        cn.edu.gtiit.game2048.Cell cell16 = cell15.clone();
        boolean boolean17 = position4.equals((java.lang.Object) cell16);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell18 = cell1.mergeWith(cell16);
    }

    @Test
    public void test257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test257");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.hasEmptyCells();
        boolean boolean7 = board2.hasEmptyCells();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell10 = board2.getCell((int) 'a', (int) 'a');
    }

    @Test
    public void test258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test258");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getSize();
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        java.lang.String str16 = cell14.toString();
        java.lang.String str17 = cell14.toString();
        java.lang.String str18 = cell14.toString();
        boolean boolean19 = cell14.isEmpty();
        int int20 = cell14.getValue();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) (byte) -1, (int) (short) 10, cell14);
    }

    @Test
    public void test259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test259");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(35);
    }

    @Test
    public void test260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test260");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell2.canMergeWith(cell6);
        int int9 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        cn.edu.gtiit.game2048.Cell cell13 = cell10.clone();
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        java.lang.String str17 = cell14.toString();
        boolean boolean18 = cell10.canMergeWith(cell14);
        boolean boolean20 = cell10.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell21 = cell10.clone();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell22 = cell2.mergeWith(cell21);
    }

    @Test
    public void test261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test261");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        int int3 = cell2.getValue();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.addRandomTile();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board6);
        int int10 = board6.getScore();
        boolean boolean11 = cell2.equals((java.lang.Object) int10);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board6.", cell0.equals(board6) == board6.equals(cell0));
    }

    @Test
    public void test262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test262");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        int int6 = board2.getSize();
        int int7 = board2.getScore();
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = board2.move(direction8);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction8.", board2.equals(direction8) == direction8.equals(board2));
    }

    @Test
    public void test263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test263");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell2.canMergeWith(cell6);
        int int9 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        cn.edu.gtiit.game2048.Cell cell13 = cell10.clone();
        int int14 = cell13.getValue();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell15 = cell2.mergeWith(cell13);
    }

    @Test
    public void test264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test264");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 1, (long) 1073741824);
    }

    @Test
    public void test265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test265");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) -1, (long) (short) 100);
    }

    @Test
    public void test266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test266");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, 1073741824);
        boolean boolean8 = position2.equals((java.lang.Object) (short) 10);
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, 0L);
        int int12 = board11.getMaxValue();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board(board15);
        boolean boolean17 = board15.moveRight();
        boolean boolean18 = board15.moveDown();
        int int19 = board15.getMaxValue();
        boolean boolean20 = board15.isFull();
        boolean boolean21 = board11.equals((java.lang.Object) board15);
        boolean boolean22 = position2.equals((java.lang.Object) board15);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board11.", position2.equals(board11) == board11.equals(position2));
    }

    @Test
    public void test267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test267");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.addRandomTile();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet8 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet8, and board2.", !(board2.equals(positionSet8) && positionSet8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test268");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        cn.edu.gtiit.game2048.Cell cell8 = board2.getCell(0, 1);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell8, and board2.", !(board2.equals(cell8) && cell8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test269");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int3 = position2.col();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell5 = cell4.clone();
        boolean boolean6 = position2.equals((java.lang.Object) cell5);
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        boolean boolean13 = cell12.isEmpty();
        boolean boolean14 = cell7.canMergeWith(cell12);
        boolean boolean15 = cell5.canMergeWith(cell7);
        java.lang.String str16 = cell5.toString();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board(board19);
        boolean boolean21 = board20.moveUp();
        boolean boolean22 = board20.isWinningBoard();
        boolean boolean23 = board20.moveLeft();
        boolean boolean24 = board20.moveDown();
        boolean boolean25 = board20.moveLeft();
        boolean boolean26 = cell5.equals((java.lang.Object) board20);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board19.", position2.equals(board19) == board19.equals(position2));
    }

    @Test
    public void test270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test270");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        boolean boolean6 = cell5.isEmpty();
        boolean boolean7 = cell0.canMergeWith(cell5);
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int11 = position10.col();
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell13 = cell12.clone();
        boolean boolean14 = position10.equals((java.lang.Object) cell13);
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        boolean boolean18 = cell17.isEmpty();
        boolean boolean19 = cell13.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Cell cell20 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Cell cell22 = cell20.clone();
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        boolean boolean26 = cell25.isEmpty();
        boolean boolean27 = cell20.canMergeWith(cell25);
        cn.edu.gtiit.game2048.Cell cell28 = cell25.clone();
        boolean boolean30 = cell25.equals((java.lang.Object) ' ');
        boolean boolean31 = cell17.canMergeWith(cell25);
        java.lang.Object obj32 = null;
        boolean boolean33 = cell17.equals(obj32);
        boolean boolean34 = cell17.isEmpty();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell35 = cell0.mergeWith(cell17);
    }

    @Test
    public void test271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test271");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.isLosingBoard();
        java.lang.Class<?> wildcardClass6 = board4.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass6, and board2.", !(board2.equals(wildcardClass6) && wildcardClass6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test272");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.isLosingBoard();
        java.lang.Class<?> wildcardClass8 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass8, and board2.", !(board2.equals(wildcardClass8) && wildcardClass8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test273");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(2048);
        board2.setCell((int) (byte) 1, (int) (short) 0, cell12);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell12.", board2.equals(cell12) == cell12.equals(board2));
    }

    @Test
    public void test274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test274");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Direction direction9 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean10 = board2.move(direction9);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction9.", board2.equals(direction9) == direction9.equals(board2));
    }

    @Test
    public void test275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test275");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, 1073741824);
        boolean boolean8 = position2.equals((java.lang.Object) (short) 10);
        int int9 = position2.col();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        boolean boolean13 = position2.equals((java.lang.Object) board12);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board12.", position2.equals(board12) == board12.equals(position2));
    }

    @Test
    public void test276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test276");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell8 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell10 = cell8.clone();
        boolean boolean11 = cell8.isEmpty();
        board5.setCell(35, 4, cell8);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell8.", board2.equals(cell8) == cell8.equals(board2));
    }

    @Test
    public void test277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test277");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        boolean boolean8 = position2.equals((java.lang.Object) (byte) 100);
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell9.clone();
        cn.edu.gtiit.game2048.Cell cell12 = cell9.clone();
        cn.edu.gtiit.game2048.Cell cell13 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell14 = cell13.clone();
        boolean boolean15 = position2.equals((java.lang.Object) cell14);
        cn.edu.gtiit.game2048.Cell cell16 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        cn.edu.gtiit.game2048.Cell cell19 = cell18.clone();
        cn.edu.gtiit.game2048.Cell cell20 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Cell cell22 = cell20.clone();
        java.lang.String str23 = cell20.toString();
        boolean boolean24 = cell20.isEmpty();
        cn.edu.gtiit.game2048.Cell cell25 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str26 = cell25.toString();
        java.lang.String str27 = cell25.toString();
        java.lang.String str28 = cell25.toString();
        boolean boolean29 = cell20.canMergeWith(cell25);
        cn.edu.gtiit.game2048.Cell cell30 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str31 = cell30.toString();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        java.lang.String str33 = cell32.toString();
        boolean boolean34 = cell20.canMergeWith(cell32);
        boolean boolean35 = cell18.canMergeWith(cell32);
        cn.edu.gtiit.game2048.Cell cell36 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str37 = cell36.toString();
        cn.edu.gtiit.game2048.Cell cell38 = cell36.clone();
        boolean boolean39 = cell36.isEmpty();
        java.lang.String str40 = cell36.toString();
        boolean boolean41 = cell32.equals((java.lang.Object) str40);
        int int42 = cell32.getValue();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell43 = cell14.mergeWith(cell32);
    }

    @Test
    public void test278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test278");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell4.toString();
        boolean boolean8 = cell0.canMergeWith(cell4);
        boolean boolean10 = cell0.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        int int14 = cell13.getValue();
        cn.edu.gtiit.game2048.Cell cell15 = cell13.clone();
        boolean boolean16 = cell0.canMergeWith(cell15);
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell19 = cell17.clone();
        boolean boolean20 = cell19.isEmpty();
        cn.edu.gtiit.game2048.Cell cell21 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Cell cell23 = cell21.clone();
        java.lang.String str24 = cell23.toString();
        boolean boolean25 = cell19.canMergeWith(cell23);
        int int26 = cell19.getValue();
        int int27 = cell19.getValue();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell28 = cell15.mergeWith(cell19);
    }

    @Test
    public void test279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test279");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        java.lang.Class<?> wildcardClass5 = board3.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass5, and board2.", !(board2.equals(wildcardClass5) && wildcardClass5.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test280");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int13 = position12.col();
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell15 = cell14.clone();
        boolean boolean16 = position12.equals((java.lang.Object) cell15);
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell19 = cell17.clone();
        cn.edu.gtiit.game2048.Cell cell20 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Cell cell22 = cell20.clone();
        boolean boolean23 = cell22.isEmpty();
        boolean boolean24 = cell17.canMergeWith(cell22);
        boolean boolean25 = cell15.canMergeWith(cell17);
        java.lang.String str26 = cell15.toString();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell(4, 52, cell15);
    }

    @Test
    public void test281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test281");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean10 = board9.moveLeft();
        boolean boolean11 = board2.equals((java.lang.Object) board9);
        boolean boolean12 = board9.moveDown();
        boolean boolean13 = board9.moveUp();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell16 = board9.getCell((int) 'a', (int) (byte) 100);
    }

    @Test
    public void test282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test282");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.hasEmptyCells();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell11 = board2.getCell(0, 1073741824);
    }

    @Test
    public void test283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test283");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        boolean boolean3 = board2.isLosingBoard();
        boolean boolean4 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell((int) ' ');
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell(52, (int) (byte) 1, cell8);
    }

    @Test
    public void test284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test284");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell6 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        cn.edu.gtiit.game2048.Cell cell13 = cell12.clone();
        boolean boolean14 = cell12.isEmpty();
        boolean boolean15 = cell8.canMergeWith(cell12);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell16 = cell0.mergeWith(cell8);
    }

    @Test
    public void test285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test285");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        boolean boolean8 = cell5.isEmpty();
        java.lang.Object obj9 = null;
        boolean boolean10 = cell5.equals(obj9);
        cn.edu.gtiit.game2048.Cell cell11 = cell5.clone();
        boolean boolean12 = cell5.isEmpty();
        java.lang.String str13 = cell5.toString();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) 'a', (-1), cell5);
    }

    @Test
    public void test286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test286");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.moveRight();
        java.lang.Class<?> wildcardClass10 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass10, and board2.", !(board2.equals(wildcardClass10) && wildcardClass10.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test287");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) '4');
    }

    @Test
    public void test288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test288");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        boolean boolean11 = board2.isFull();
        boolean boolean12 = board2.isFull();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell15 = board2.getCell((int) (byte) -1, (int) ' ');
    }

    @Test
    public void test289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test289");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) 35);
        cn.edu.gtiit.game2048.Cell cell5 = board2.getCell((int) (byte) 1, 4);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell5, and board2.", !(board2.equals(cell5) && cell5.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test290");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (int) (short) 10);
        int int3 = position2.col();
        int int4 = position2.row();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board7.moveRight();
        boolean boolean10 = board7.moveDown();
        int int11 = board7.getMaxValue();
        boolean boolean12 = board7.isFull();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean14 = board7.isLosingBoard();
        boolean boolean15 = position2.equals((java.lang.Object) board7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board7.", position2.equals(board7) == board7.equals(position2));
    }

    @Test
    public void test291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test291");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell17 = cell16.clone();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board12.setCell((int) (short) 100, 52, cell16);
    }

    @Test
    public void test292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test292");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, 0L);
        int int3 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveRight();
        boolean boolean9 = board6.moveDown();
        int int10 = board6.getMaxValue();
        boolean boolean11 = board6.isFull();
        boolean boolean12 = board2.equals((java.lang.Object) board6);
        cn.edu.gtiit.game2048.Cell cell15 = board6.getCell((int) (byte) 10, (int) (short) 1);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell15, and board2.", !(board2.equals(cell15) && cell15.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test293");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        boolean boolean6 = board3.moveLeft();
        boolean boolean7 = board3.moveLeft();
        java.lang.Class<?> wildcardClass8 = board3.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass8, and board2.", !(board2.equals(wildcardClass8) && wildcardClass8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test294");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(board13);
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board17);
        boolean boolean19 = board17.moveLeft();
        int int20 = board17.getMaxValue();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board(board23);
        int int25 = board23.getScore();
        boolean boolean26 = board17.equals((java.lang.Object) board23);
        boolean boolean27 = board14.equals((java.lang.Object) board23);
        boolean boolean28 = board23.moveLeft();
        boolean boolean29 = board23.moveDown();
        boolean boolean30 = board9.equals((java.lang.Object) board23);
        boolean boolean31 = board23.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction32 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean33 = board23.move(direction32);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction32.", board2.equals(direction32) == direction32.equals(board2));
    }

    @Test
    public void test295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test295");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 97);
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell8 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell9.clone();
        java.lang.String str12 = cell9.toString();
        boolean boolean13 = cell5.canMergeWith(cell9);
        boolean boolean15 = cell5.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell16 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        cn.edu.gtiit.game2048.Cell cell19 = cell18.clone();
        java.lang.String str20 = cell18.toString();
        cn.edu.gtiit.game2048.Board.Position position23 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int24 = position23.col();
        cn.edu.gtiit.game2048.Cell cell25 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell26 = cell25.clone();
        boolean boolean27 = position23.equals((java.lang.Object) cell26);
        cn.edu.gtiit.game2048.Cell cell28 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str29 = cell28.toString();
        cn.edu.gtiit.game2048.Cell cell30 = cell28.clone();
        boolean boolean31 = cell30.isEmpty();
        boolean boolean32 = cell26.canMergeWith(cell30);
        cn.edu.gtiit.game2048.Cell cell33 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str34 = cell33.toString();
        cn.edu.gtiit.game2048.Cell cell35 = cell33.clone();
        cn.edu.gtiit.game2048.Cell cell36 = cell35.clone();
        cn.edu.gtiit.game2048.Cell cell37 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str38 = cell37.toString();
        cn.edu.gtiit.game2048.Cell cell39 = cell37.clone();
        java.lang.String str40 = cell37.toString();
        boolean boolean41 = cell37.isEmpty();
        cn.edu.gtiit.game2048.Cell cell42 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str43 = cell42.toString();
        java.lang.String str44 = cell42.toString();
        java.lang.String str45 = cell42.toString();
        boolean boolean46 = cell37.canMergeWith(cell42);
        cn.edu.gtiit.game2048.Cell cell47 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str48 = cell47.toString();
        cn.edu.gtiit.game2048.Cell cell49 = cell47.clone();
        java.lang.String str50 = cell49.toString();
        boolean boolean51 = cell37.canMergeWith(cell49);
        boolean boolean52 = cell35.canMergeWith(cell49);
        boolean boolean53 = cell26.canMergeWith(cell49);
        boolean boolean54 = cell18.canMergeWith(cell49);
        boolean boolean55 = cell5.canMergeWith(cell49);
        board2.setCell((int) (short) 1, (int) (byte) 0, cell5);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell5.", board2.equals(cell5) == cell5.equals(board2));
    }

    @Test
    public void test296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test296");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell15 = cell13.clone();
        cn.edu.gtiit.game2048.Cell cell16 = cell15.clone();
        boolean boolean17 = cell15.isEmpty();
        int int18 = cell15.getValue();
        cn.edu.gtiit.game2048.Cell cell19 = cell15.clone();
        board2.setCell(0, (int) ' ', cell15);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell13.", board2.equals(cell13) == cell13.equals(board2));
    }

    @Test
    public void test297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test297");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        boolean boolean10 = cell7.isEmpty();
        java.lang.Object obj11 = null;
        boolean boolean12 = cell7.equals(obj11);
        cn.edu.gtiit.game2048.Cell cell13 = cell7.clone();
        boolean boolean14 = cell7.isEmpty();
        int int15 = cell7.getValue();
        cn.edu.gtiit.game2048.Cell cell16 = cell7.clone();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) 'a', (int) 'a', cell16);
    }

    @Test
    public void test298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test298");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        boolean boolean8 = board2.isFull();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet9, and board2.", !(board2.equals(positionSet9) && positionSet9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test299");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell6 = cell5.clone();
        java.lang.String str7 = cell5.toString();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean8 = board2.equals((java.lang.Object) cell5);
    }

    @Test
    public void test300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test300");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean11 = board9.equals((java.lang.Object) "(10, 1073741824)");
    }

    @Test
    public void test301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test301");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(board13);
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board17);
        boolean boolean19 = board17.moveLeft();
        int int20 = board17.getMaxValue();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board(board23);
        int int25 = board23.getScore();
        boolean boolean26 = board17.equals((java.lang.Object) board23);
        boolean boolean27 = board14.equals((java.lang.Object) board23);
        boolean boolean28 = board23.moveLeft();
        boolean boolean29 = board23.moveDown();
        boolean boolean30 = board9.equals((java.lang.Object) board23);
        boolean boolean31 = board9.isLosingBoard();
        int int32 = board9.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction33 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean34 = board9.move(direction33);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction33.", board2.equals(direction33) == direction33.equals(board2));
    }

    @Test
    public void test302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test302");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, 0);
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean12 = position10.equals((java.lang.Object) direction11);
        boolean boolean13 = board2.move(direction11);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and position10.", board2.equals(position10) == position10.equals(board2));
    }

    @Test
    public void test303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test303");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(10, 1073741824);
        int int3 = position2.col();
        int int4 = position2.row();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        boolean boolean8 = cell7.isEmpty();
        java.lang.String str9 = cell7.toString();
        boolean boolean10 = position2.equals((java.lang.Object) cell7);
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        cn.edu.gtiit.game2048.Cell cell14 = cell11.clone();
        boolean boolean15 = cell7.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Cell cell16 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        cn.edu.gtiit.game2048.Cell cell19 = cell18.clone();
        boolean boolean21 = cell19.equals((java.lang.Object) (short) -1);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell22 = cell14.mergeWith(cell19);
    }

    @Test
    public void test304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test304");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        java.lang.Class<?> wildcardClass7 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass7, and board2.", !(board2.equals(wildcardClass7) && wildcardClass7.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test305");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.isWinningBoard();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int11 = position10.col();
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell13 = cell12.clone();
        boolean boolean14 = position10.equals((java.lang.Object) cell13);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) (short) 0, (int) (short) 100, cell13);
    }

    @Test
    public void test306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test306");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveUp();
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        cn.edu.gtiit.game2048.Cell cell14 = cell11.clone();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) '#', 52, cell14);
    }

    @Test
    public void test307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test307");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveUp();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (byte) -1, 1);
    }

    @Test
    public void test308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test308");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell4.toString();
        boolean boolean8 = cell0.canMergeWith(cell4);
        boolean boolean10 = cell0.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell11 = cell0.clone();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board14);
        boolean boolean16 = board14.isFull();
        boolean boolean17 = board14.isWinningBoard();
        boolean boolean18 = cell0.equals((java.lang.Object) boolean17);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board14.", cell0.equals(board14) == board14.equals(cell0));
    }

    @Test
    public void test309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test309");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, 0);
        java.lang.String str3 = position2.toString();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveRight();
        int int9 = board6.getSize();
        boolean boolean10 = board6.isWinningBoard();
        int int11 = board6.getMaxValue();
        boolean boolean12 = position2.equals((java.lang.Object) int11);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board6.", position2.equals(board6) == board6.equals(position2));
    }

    @Test
    public void test310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test310");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean8 = board2.move(direction7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction7.", board2.equals(direction7) == direction7.equals(board2));
    }

    @Test
    public void test311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test311");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        boolean boolean9 = board6.moveUp();
        boolean boolean10 = board6.moveLeft();
        int int11 = board6.getScore();
        boolean boolean12 = board6.isLosingBoard();
        boolean boolean13 = board2.equals((java.lang.Object) board6);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet14 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet14, and board2.", !(board2.equals(positionSet14) && positionSet14.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test312");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.hasEmptyCells();
        java.lang.Class<?> wildcardClass8 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass8, and board2.", !(board2.equals(wildcardClass8) && wildcardClass8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test313");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(board13);
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board17);
        boolean boolean19 = board17.moveLeft();
        int int20 = board17.getMaxValue();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board(board23);
        int int25 = board23.getScore();
        boolean boolean26 = board17.equals((java.lang.Object) board23);
        boolean boolean27 = board14.equals((java.lang.Object) board23);
        boolean boolean28 = board23.moveLeft();
        boolean boolean29 = board23.moveDown();
        boolean boolean30 = board9.equals((java.lang.Object) board23);
        boolean boolean31 = board9.isLosingBoard();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell34 = board9.getCell((int) 'a', 0);
    }

    @Test
    public void test314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test314");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, 0);
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean12 = position10.equals((java.lang.Object) direction11);
        boolean boolean13 = board2.move(direction11);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and position10.", board2.equals(position10) == position10.equals(board2));
    }

    @Test
    public void test315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test315");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.addRandomTile();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet9, and board2.", !(board2.equals(positionSet9) && positionSet9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test316");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        java.lang.String str7 = position2.toString();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        boolean boolean11 = board10.isLosingBoard();
        boolean boolean12 = board10.isLosingBoard();
        int int13 = board10.getMaxValue();
        boolean boolean14 = board10.isFull();
        boolean boolean15 = position2.equals((java.lang.Object) board10);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board10.", position2.equals(board10) == board10.equals(position2));
    }

    @Test
    public void test317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test317");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell13 = board10.getCell(1073741824, 0);
    }

    @Test
    public void test318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test318");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board11);
        boolean boolean13 = board11.moveLeft();
        int int14 = board11.getSize();
        boolean boolean15 = board11.isWinningBoard();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board(board11);
        boolean boolean17 = board16.hasEmptyCells();
        boolean boolean18 = board16.moveRight();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean19 = board2.equals((java.lang.Object) boolean18);
    }

    @Test
    public void test319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test319");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) -1, (long) (short) 100);
    }

    @Test
    public void test320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test320");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet6 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet6, and board2.", !(board2.equals(positionSet6) && positionSet6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test321");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        int int9 = board2.getScore();
        java.lang.Class<?> wildcardClass10 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass10, and board2.", !(board2.equals(wildcardClass10) && wildcardClass10.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test322");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean9 = board2.move(direction8);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction8.", board2.equals(direction8) == direction8.equals(board2));
    }

    @Test
    public void test323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test323");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        boolean boolean6 = board4.hasEmptyCells();
        cn.edu.gtiit.game2048.Cell cell9 = board4.getCell(0, 0);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell9, and board2.", !(board2.equals(cell9) && cell9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test324");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        boolean boolean3 = board2.isLosingBoard();
        boolean boolean4 = board2.isLosingBoard();
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean7 = board2.move(direction6);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction6.", board2.equals(direction6) == direction6.equals(board2));
    }

    @Test
    public void test325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test325");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) -1, (long) 10);
    }

    @Test
    public void test326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test326");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveLeft();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet7, and board2.", !(board2.equals(positionSet7) && positionSet7.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test327");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 1, (long) (byte) -1);
    }

    @Test
    public void test328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test328");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveUp();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean8 = board2.move(direction7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction7.", board2.equals(direction7) == direction7.equals(board2));
    }

    @Test
    public void test329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test329");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) -1);
    }

    @Test
    public void test330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test330");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.isWinningBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet9, and board2.", !(board2.equals(positionSet9) && positionSet9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test331");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = board7.move(direction8);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction8.", board2.equals(direction8) == direction8.equals(board2));
    }

    @Test
    public void test332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test332");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        int int5 = board2.getScore();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int10 = position9.col();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean11 = board2.equals((java.lang.Object) int10);
    }

    @Test
    public void test333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test333");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.isWinningBoard();
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board.Direction direction9 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean10 = board2.move(direction9);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction9.", board2.equals(direction9) == direction9.equals(board2));
    }

    @Test
    public void test334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test334");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        boolean boolean6 = board4.hasEmptyCells();
        cn.edu.gtiit.game2048.Cell cell9 = board4.getCell(3, 0);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell9, and board2.", !(board2.equals(cell9) && cell9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test335");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean9 = board2.move(direction8);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction8.", board2.equals(direction8) == direction8.equals(board2));
    }

    @Test
    public void test336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test336");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell10 = null;
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell(97, 1, cell10);
    }

    @Test
    public void test337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test337");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        int int7 = board2.getSize();
        boolean boolean8 = board2.moveLeft();
        int int9 = board2.getMaxValue();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet10 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet10, and board2.", !(board2.equals(positionSet10) && positionSet10.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test338");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isFull();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board7.moveRight();
        boolean boolean10 = board7.isLosingBoard();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean12 = board2.equals((java.lang.Object) board7);
        boolean boolean13 = board2.addRandomTile();
        boolean boolean14 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell19 = cell17.clone();
        cn.edu.gtiit.game2048.Cell cell20 = cell19.clone();
        java.lang.String str21 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell22 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell23 = cell22.clone();
        cn.edu.gtiit.game2048.Cell cell24 = cell23.clone();
        boolean boolean25 = cell19.canMergeWith(cell24);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell(1073741824, (int) (short) -1, cell24);
    }

    @Test
    public void test339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test339");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        int int5 = board2.getScore();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board6.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet7, and board2.", !(board2.equals(positionSet7) && positionSet7.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test340");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int3 = position2.col();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell5 = cell4.clone();
        boolean boolean6 = position2.equals((java.lang.Object) cell5);
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        boolean boolean10 = cell9.isEmpty();
        boolean boolean11 = cell5.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell16 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        java.lang.String str19 = cell16.toString();
        boolean boolean20 = cell12.canMergeWith(cell16);
        boolean boolean22 = cell12.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        int int26 = cell25.getValue();
        cn.edu.gtiit.game2048.Cell cell27 = cell25.clone();
        boolean boolean28 = cell12.canMergeWith(cell27);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell29 = cell5.mergeWith(cell27);
    }

    @Test
    public void test341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test341");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet9, and board2.", !(board2.equals(positionSet9) && positionSet9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test342");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        boolean boolean4 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell8 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        int int10 = cell9.getValue();
        boolean boolean11 = cell2.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board14);
        boolean boolean16 = board15.moveUp();
        boolean boolean17 = cell9.equals((java.lang.Object) board15);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board14.", cell0.equals(board14) == board14.equals(cell0));
    }

    @Test
    public void test343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test343");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.addRandomTile();
        int int9 = board2.getSize();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell15 = cell13.clone();
        boolean boolean16 = cell13.isEmpty();
        java.lang.Object obj17 = null;
        boolean boolean18 = cell13.equals(obj17);
        cn.edu.gtiit.game2048.Cell cell19 = cell13.clone();
        boolean boolean20 = cell13.isEmpty();
        board2.setCell(0, (int) (short) 1, cell13);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell13.", board2.equals(cell13) == cell13.equals(board2));
    }

    @Test
    public void test344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test344");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.isLosingBoard();
        boolean boolean7 = board3.moveUp();
        boolean boolean8 = board3.moveRight();
        cn.edu.gtiit.game2048.Board.Position position11 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean13 = position11.equals((java.lang.Object) (byte) 1);
        cn.edu.gtiit.game2048.Board.Position position16 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        boolean boolean17 = position11.equals((java.lang.Object) 0);
        java.lang.String str18 = position11.toString();
        int int19 = position11.row();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean20 = board3.equals((java.lang.Object) position11);
    }

    @Test
    public void test345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test345");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean7 = board2.move(direction6);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction6.", board2.equals(direction6) == direction6.equals(board2));
    }

    @Test
    public void test346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test346");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board5.moveUp();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board9);
        boolean boolean11 = board9.moveDown();
        boolean boolean12 = board9.moveDown();
        boolean boolean13 = board9.isFull();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean17 = board16.moveLeft();
        boolean boolean18 = board9.equals((java.lang.Object) board16);
        boolean boolean19 = board5.equals((java.lang.Object) board9);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell22 = board9.getCell(2, 97);
    }

    @Test
    public void test347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test347");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.addRandomTile();
        boolean boolean13 = board9.moveUp();
        int int14 = board9.getScore();
        boolean boolean15 = board9.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board(board9);
        cn.edu.gtiit.game2048.Cell cell19 = board16.getCell((int) '#', (int) (short) 0);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell19, and board2.", !(board2.equals(cell19) && cell19.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test348");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell4 = cell1.mergeWith(cell3);
    }

    @Test
    public void test349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test349");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        int int12 = board2.getMaxValue();
        int int13 = board2.getMaxValue();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell16 = board2.getCell((-1), 0);
    }

    @Test
    public void test350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test350");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean10 = board9.moveLeft();
        boolean boolean11 = board2.equals((java.lang.Object) board9);
        boolean boolean12 = board9.moveUp();
        boolean boolean13 = board9.isFull();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board9.move(direction14);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction14.", board2.equals(direction14) == direction14.equals(board2));
    }

    @Test
    public void test351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test351");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isWinningBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet7, and board2.", !(board2.equals(positionSet7) && positionSet7.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test352");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int13 = position12.col();
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell15 = cell14.clone();
        boolean boolean16 = position12.equals((java.lang.Object) cell15);
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell19 = cell17.clone();
        cn.edu.gtiit.game2048.Cell cell20 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Cell cell22 = cell20.clone();
        boolean boolean23 = cell22.isEmpty();
        boolean boolean24 = cell17.canMergeWith(cell22);
        boolean boolean25 = cell15.canMergeWith(cell17);
        java.lang.String str26 = cell15.toString();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell(52, (int) (short) 1, cell15);
    }

    @Test
    public void test353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test353");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) 1);
    }

    @Test
    public void test354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test354");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveUp();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell11 = board2.getCell((int) (short) 100, 3);
    }

    @Test
    public void test355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test355");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell2.canMergeWith(cell6);
        int int9 = cell2.getValue();
        java.lang.String str10 = cell2.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell12 = cell11.clone();
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell15 = cell13.clone();
        java.lang.String str16 = cell13.toString();
        java.lang.String str17 = cell13.toString();
        int int18 = cell13.getValue();
        boolean boolean19 = cell12.canMergeWith(cell13);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell20 = cell2.mergeWith(cell12);
    }

    @Test
    public void test356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test356");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (-1L));
    }

    @Test
    public void test357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test357");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell0.toString();
        boolean boolean4 = cell0.isEmpty();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        java.lang.String str7 = cell5.toString();
        java.lang.String str8 = cell5.toString();
        boolean boolean9 = cell0.canMergeWith(cell5);
        cn.edu.gtiit.game2048.Cell cell10 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell10.canMergeWith(cell12);
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board16);
        boolean boolean18 = board17.hasEmptyCells();
        boolean boolean19 = cell12.equals((java.lang.Object) board17);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board16.", cell0.equals(board16) == board16.equals(cell0));
    }

    @Test
    public void test358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test358");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.isFull();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean7 = board2.move(direction6);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction6.", board2.equals(direction6) == direction6.equals(board2));
    }

    @Test
    public void test359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test359");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet6 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet6, and board2.", !(board2.equals(positionSet6) && positionSet6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test360");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        boolean boolean7 = cell4.isEmpty();
        java.lang.Object obj8 = null;
        boolean boolean9 = cell4.equals(obj8);
        cn.edu.gtiit.game2048.Cell cell10 = cell4.clone();
        boolean boolean11 = cell3.canMergeWith(cell10);
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        java.lang.String str14 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        boolean boolean18 = cell15.isEmpty();
        java.lang.String str19 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell20 = cell15.clone();
        boolean boolean21 = cell12.canMergeWith(cell20);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell22 = cell10.mergeWith(cell12);
    }

    @Test
    public void test361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test361");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getSize();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        cn.edu.gtiit.game2048.Cell cell13 = cell10.clone();
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        java.lang.String str17 = cell14.toString();
        boolean boolean18 = cell10.canMergeWith(cell14);
        boolean boolean20 = cell10.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell21 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Cell cell23 = cell21.clone();
        cn.edu.gtiit.game2048.Cell cell24 = cell23.clone();
        java.lang.String str25 = cell23.toString();
        cn.edu.gtiit.game2048.Board.Position position28 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int29 = position28.col();
        cn.edu.gtiit.game2048.Cell cell30 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell31 = cell30.clone();
        boolean boolean32 = position28.equals((java.lang.Object) cell31);
        cn.edu.gtiit.game2048.Cell cell33 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str34 = cell33.toString();
        cn.edu.gtiit.game2048.Cell cell35 = cell33.clone();
        boolean boolean36 = cell35.isEmpty();
        boolean boolean37 = cell31.canMergeWith(cell35);
        cn.edu.gtiit.game2048.Cell cell38 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str39 = cell38.toString();
        cn.edu.gtiit.game2048.Cell cell40 = cell38.clone();
        cn.edu.gtiit.game2048.Cell cell41 = cell40.clone();
        cn.edu.gtiit.game2048.Cell cell42 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str43 = cell42.toString();
        cn.edu.gtiit.game2048.Cell cell44 = cell42.clone();
        java.lang.String str45 = cell42.toString();
        boolean boolean46 = cell42.isEmpty();
        cn.edu.gtiit.game2048.Cell cell47 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str48 = cell47.toString();
        java.lang.String str49 = cell47.toString();
        java.lang.String str50 = cell47.toString();
        boolean boolean51 = cell42.canMergeWith(cell47);
        cn.edu.gtiit.game2048.Cell cell52 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str53 = cell52.toString();
        cn.edu.gtiit.game2048.Cell cell54 = cell52.clone();
        java.lang.String str55 = cell54.toString();
        boolean boolean56 = cell42.canMergeWith(cell54);
        boolean boolean57 = cell40.canMergeWith(cell54);
        boolean boolean58 = cell31.canMergeWith(cell54);
        boolean boolean59 = cell23.canMergeWith(cell54);
        boolean boolean60 = cell10.canMergeWith(cell54);
        boolean boolean61 = cell54.isEmpty();
        int int62 = cell54.getValue();
        cn.edu.gtiit.game2048.Cell cell63 = cell54.clone();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell(10, 2048, cell54);
    }

    @Test
    public void test362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test362");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        java.lang.String str4 = cell0.toString();
        boolean boolean5 = cell0.isEmpty();
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int9 = position8.col();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell11 = cell10.clone();
        boolean boolean12 = position8.equals((java.lang.Object) cell11);
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell15 = cell13.clone();
        boolean boolean16 = cell15.isEmpty();
        boolean boolean17 = cell11.canMergeWith(cell15);
        cn.edu.gtiit.game2048.Cell cell18 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Cell cell20 = cell18.clone();
        cn.edu.gtiit.game2048.Cell cell21 = cell20.clone();
        cn.edu.gtiit.game2048.Cell cell22 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str23 = cell22.toString();
        cn.edu.gtiit.game2048.Cell cell24 = cell22.clone();
        java.lang.String str25 = cell22.toString();
        boolean boolean26 = cell22.isEmpty();
        cn.edu.gtiit.game2048.Cell cell27 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        java.lang.String str29 = cell27.toString();
        java.lang.String str30 = cell27.toString();
        boolean boolean31 = cell22.canMergeWith(cell27);
        cn.edu.gtiit.game2048.Cell cell32 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str33 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell34 = cell32.clone();
        java.lang.String str35 = cell34.toString();
        boolean boolean36 = cell22.canMergeWith(cell34);
        boolean boolean37 = cell20.canMergeWith(cell34);
        boolean boolean38 = cell11.canMergeWith(cell34);
        int int39 = cell34.getValue();
        boolean boolean40 = cell0.equals((java.lang.Object) cell34);
        cn.edu.gtiit.game2048.Board board43 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int44 = board43.getSize();
        cn.edu.gtiit.game2048.Board board45 = new cn.edu.gtiit.game2048.Board(board43);
        boolean boolean46 = board45.moveDown();
        boolean boolean47 = board45.moveDown();
        boolean boolean48 = board45.moveLeft();
        boolean boolean49 = cell0.equals((java.lang.Object) boolean48);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board43.", cell0.equals(board43) == board43.equals(cell0));
    }

    @Test
    public void test363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test363");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean3 = board2.moveDown();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean5 = board2.move(direction4);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction4.", board2.equals(direction4) == direction4.equals(board2));
    }

    @Test
    public void test364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test364");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 100);
    }

    @Test
    public void test365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test365");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.moveLeft();
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board12);
        cn.edu.gtiit.game2048.Board.Position position21 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int22 = position21.col();
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell24 = cell23.clone();
        boolean boolean25 = position21.equals((java.lang.Object) cell24);
        cn.edu.gtiit.game2048.Cell cell26 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str27 = cell26.toString();
        cn.edu.gtiit.game2048.Cell cell28 = cell26.clone();
        boolean boolean29 = cell28.isEmpty();
        boolean boolean30 = cell24.canMergeWith(cell28);
        cn.edu.gtiit.game2048.Cell cell31 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str32 = cell31.toString();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        cn.edu.gtiit.game2048.Cell cell34 = cell33.clone();
        cn.edu.gtiit.game2048.Cell cell35 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str36 = cell35.toString();
        cn.edu.gtiit.game2048.Cell cell37 = cell35.clone();
        java.lang.String str38 = cell35.toString();
        boolean boolean39 = cell35.isEmpty();
        cn.edu.gtiit.game2048.Cell cell40 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str41 = cell40.toString();
        java.lang.String str42 = cell40.toString();
        java.lang.String str43 = cell40.toString();
        boolean boolean44 = cell35.canMergeWith(cell40);
        cn.edu.gtiit.game2048.Cell cell45 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str46 = cell45.toString();
        cn.edu.gtiit.game2048.Cell cell47 = cell45.clone();
        java.lang.String str48 = cell47.toString();
        boolean boolean49 = cell35.canMergeWith(cell47);
        boolean boolean50 = cell33.canMergeWith(cell47);
        boolean boolean51 = cell24.canMergeWith(cell47);
        cn.edu.gtiit.game2048.Cell cell52 = cell47.clone();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean53 = board18.equals((java.lang.Object) cell47);
    }

    @Test
    public void test366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test366");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = board7.move(direction8);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction8.", board2.equals(direction8) == direction8.equals(board2));
    }

    @Test
    public void test367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test367");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveRight();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet4, and board2.", !(board2.equals(positionSet4) && positionSet4.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test368");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.moveLeft();
        boolean boolean18 = board12.moveRight();
        boolean boolean19 = board12.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell20 = cn.edu.gtiit.game2048.Cell.EMPTY;
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean21 = board12.equals((java.lang.Object) cell20);
    }

    @Test
    public void test369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test369");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet7, and board2.", !(board2.equals(positionSet7) && positionSet7.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test370");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean6 = board5.moveLeft();
        boolean boolean7 = board5.isFull();
        boolean boolean8 = board5.isLosingBoard();
        boolean boolean9 = board5.moveDown();
        boolean boolean10 = cell0.equals((java.lang.Object) boolean9);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board5.", cell0.equals(board5) == board5.equals(cell0));
    }

    @Test
    public void test371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test371");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        boolean boolean4 = cell0.isEmpty();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board7.moveLeft();
        int int10 = board7.getSize();
        boolean boolean11 = board7.addRandomTile();
        boolean boolean12 = cell0.equals((java.lang.Object) board7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board7.", cell0.equals(board7) == board7.equals(cell0));
    }

    @Test
    public void test372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test372");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.isFull();
        boolean boolean18 = board12.moveUp();
        cn.edu.gtiit.game2048.Board.Direction direction19 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean20 = board12.move(direction19);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction19.", board2.equals(direction19) == direction19.equals(board2));
    }

    @Test
    public void test373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test373");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveLeft();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell10 = board2.getCell((int) (short) 10, 1073741824);
    }

    @Test
    public void test374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test374");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cell0.clone();
        int int2 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell6 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell7 = cell6.clone();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell8 = cell0.mergeWith(cell7);
    }

    @Test
    public void test375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test375");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell8 = board2.getCell(100, 2048);
    }

    @Test
    public void test376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test376");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        boolean boolean11 = board2.isFull();
        boolean boolean12 = board2.isFull();
        int int13 = board2.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet14 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet14, and board2.", !(board2.equals(positionSet14) && positionSet14.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test377");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.hasEmptyCells();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell13 = board9.getCell((int) (byte) 100, (int) '#');
    }

    @Test
    public void test378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test378");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        boolean boolean14 = board12.moveLeft();
        int int15 = board12.getSize();
        boolean boolean16 = board12.isWinningBoard();
        boolean boolean17 = board2.equals((java.lang.Object) board12);
        cn.edu.gtiit.game2048.Board.Position position22 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int23 = position22.col();
        cn.edu.gtiit.game2048.Cell cell24 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell25 = cell24.clone();
        boolean boolean26 = position22.equals((java.lang.Object) cell25);
        cn.edu.gtiit.game2048.Cell cell27 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Cell cell29 = cell27.clone();
        boolean boolean30 = cell29.isEmpty();
        boolean boolean31 = cell25.canMergeWith(cell29);
        java.lang.String str32 = cell25.toString();
        cn.edu.gtiit.game2048.Board.Position position35 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (int) (short) 10);
        int int36 = position35.col();
        int int37 = position35.row();
        int int38 = position35.row();
        int int39 = position35.row();
        boolean boolean40 = cell25.equals((java.lang.Object) position35);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) (short) -1, (int) (short) 100, cell25);
    }

    @Test
    public void test379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test379");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        java.lang.String str4 = cell0.toString();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board8.moveUp();
        boolean boolean10 = board8.isLosingBoard();
        boolean boolean11 = board8.hasEmptyCells();
        boolean boolean12 = board8.moveRight();
        boolean boolean13 = cell0.equals((java.lang.Object) boolean12);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board7.", cell0.equals(board7) == board7.equals(cell0));
    }

    @Test
    public void test380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test380");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        java.lang.String str5 = position2.toString();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean9 = board8.hasEmptyCells();
        boolean boolean10 = board8.isFull();
        boolean boolean11 = board8.moveLeft();
        boolean boolean12 = position2.equals((java.lang.Object) boolean11);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board8.", position2.equals(board8) == board8.equals(position2));
    }

    @Test
    public void test381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test381");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(35, 2048);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board7.addRandomTile();
        int int10 = board7.getSize();
        int int11 = board7.getSize();
        int int12 = board7.getMaxValue();
        int int13 = board7.getScore();
        boolean boolean14 = position2.equals((java.lang.Object) board7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board7.", position2.equals(board7) == board7.equals(position2));
    }

    @Test
    public void test382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test382");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, 1073741824);
        int int3 = position2.row();
        int int4 = position2.col();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = board7.isFull();
        int int10 = board7.getScore();
        boolean boolean11 = board7.moveRight();
        boolean boolean12 = position2.equals((java.lang.Object) boolean11);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board7.", position2.equals(board7) == board7.equals(position2));
    }

    @Test
    public void test383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test383");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean10 = board9.moveLeft();
        boolean boolean11 = board2.equals((java.lang.Object) board9);
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        java.lang.String str17 = cell16.toString();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell(2048, 0, cell16);
    }

    @Test
    public void test384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test384");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        int int5 = position2.col();
        int int6 = position2.col();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board9);
        boolean boolean11 = board9.moveRight();
        int int12 = board9.getSize();
        boolean boolean13 = board9.moveLeft();
        int int14 = board9.getScore();
        boolean boolean15 = position2.equals((java.lang.Object) int14);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board9.", position2.equals(board9) == board9.equals(position2));
    }

    @Test
    public void test385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test385");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.row();
        int int7 = position2.col();
        int int8 = position2.row();
        cn.edu.gtiit.game2048.Board.Position position11 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean13 = position11.equals((java.lang.Object) (byte) 1);
        int int14 = position11.col();
        int int15 = position11.col();
        boolean boolean16 = position2.equals((java.lang.Object) int15);
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board(board19);
        boolean boolean21 = board19.moveRight();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board(board19);
        boolean boolean23 = board19.hasEmptyCells();
        int int24 = board19.getScore();
        boolean boolean25 = position2.equals((java.lang.Object) board19);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board19.", position2.equals(board19) == board19.equals(position2));
    }

    @Test
    public void test386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test386");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.moveDown();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean8 = board2.move(direction7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction7.", board2.equals(direction7) == direction7.equals(board2));
    }

    @Test
    public void test387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test387");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        boolean boolean11 = board2.isFull();
        boolean boolean12 = board2.isFull();
        boolean boolean13 = board2.isLosingBoard();
        int int14 = board2.getMaxValue();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet15 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet15, and board2.", !(board2.equals(positionSet15) && positionSet15.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test388");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board7.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board7.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet9, and board2.", !(board2.equals(positionSet9) && positionSet9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test389");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.moveLeft();
        boolean boolean18 = board12.isWinningBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet19 = board12.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet19, and board2.", !(board2.equals(positionSet19) && positionSet19.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test390");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, 0L);
        int int3 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveRight();
        boolean boolean9 = board6.moveDown();
        int int10 = board6.getMaxValue();
        boolean boolean11 = board6.isFull();
        boolean boolean12 = board2.equals((java.lang.Object) board6);
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        cn.edu.gtiit.game2048.Cell cell19 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        java.lang.String str22 = cell19.toString();
        boolean boolean23 = cell19.isEmpty();
        cn.edu.gtiit.game2048.Cell cell24 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str25 = cell24.toString();
        java.lang.String str26 = cell24.toString();
        java.lang.String str27 = cell24.toString();
        boolean boolean28 = cell19.canMergeWith(cell24);
        cn.edu.gtiit.game2048.Cell cell29 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str30 = cell29.toString();
        cn.edu.gtiit.game2048.Cell cell31 = cell29.clone();
        java.lang.String str32 = cell31.toString();
        boolean boolean33 = cell19.canMergeWith(cell31);
        boolean boolean34 = cell17.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell35 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str36 = cell35.toString();
        cn.edu.gtiit.game2048.Cell cell37 = cell35.clone();
        cn.edu.gtiit.game2048.Cell cell38 = cell35.clone();
        cn.edu.gtiit.game2048.Cell cell39 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str40 = cell39.toString();
        cn.edu.gtiit.game2048.Cell cell41 = cell39.clone();
        java.lang.String str42 = cell39.toString();
        boolean boolean43 = cell35.canMergeWith(cell39);
        boolean boolean45 = cell35.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell46 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str47 = cell46.toString();
        cn.edu.gtiit.game2048.Cell cell48 = cell46.clone();
        cn.edu.gtiit.game2048.Cell cell49 = cell48.clone();
        java.lang.String str50 = cell48.toString();
        cn.edu.gtiit.game2048.Board.Position position53 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int54 = position53.col();
        cn.edu.gtiit.game2048.Cell cell55 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell56 = cell55.clone();
        boolean boolean57 = position53.equals((java.lang.Object) cell56);
        cn.edu.gtiit.game2048.Cell cell58 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str59 = cell58.toString();
        cn.edu.gtiit.game2048.Cell cell60 = cell58.clone();
        boolean boolean61 = cell60.isEmpty();
        boolean boolean62 = cell56.canMergeWith(cell60);
        cn.edu.gtiit.game2048.Cell cell63 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str64 = cell63.toString();
        cn.edu.gtiit.game2048.Cell cell65 = cell63.clone();
        cn.edu.gtiit.game2048.Cell cell66 = cell65.clone();
        cn.edu.gtiit.game2048.Cell cell67 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str68 = cell67.toString();
        cn.edu.gtiit.game2048.Cell cell69 = cell67.clone();
        java.lang.String str70 = cell67.toString();
        boolean boolean71 = cell67.isEmpty();
        cn.edu.gtiit.game2048.Cell cell72 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str73 = cell72.toString();
        java.lang.String str74 = cell72.toString();
        java.lang.String str75 = cell72.toString();
        boolean boolean76 = cell67.canMergeWith(cell72);
        cn.edu.gtiit.game2048.Cell cell77 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str78 = cell77.toString();
        cn.edu.gtiit.game2048.Cell cell79 = cell77.clone();
        java.lang.String str80 = cell79.toString();
        boolean boolean81 = cell67.canMergeWith(cell79);
        boolean boolean82 = cell65.canMergeWith(cell79);
        boolean boolean83 = cell56.canMergeWith(cell79);
        boolean boolean84 = cell48.canMergeWith(cell79);
        boolean boolean85 = cell35.canMergeWith(cell79);
        java.lang.String str86 = cell79.toString();
        boolean boolean87 = cell31.canMergeWith(cell79);
        board6.setCell(2, 3, cell31);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell15.", board2.equals(cell15) == cell15.equals(board2));
    }

    @Test
    public void test391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test391");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        int int12 = board2.getMaxValue();
        int int13 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Cell cell16 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        cn.edu.gtiit.game2048.Cell cell19 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        boolean boolean22 = cell21.isEmpty();
        boolean boolean23 = cell16.canMergeWith(cell21);
        cn.edu.gtiit.game2048.Cell cell24 = cell21.clone();
        boolean boolean26 = cell21.equals((java.lang.Object) ' ');
        cn.edu.gtiit.game2048.Board.Position position29 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean31 = position29.equals((java.lang.Object) (byte) 1);
        java.lang.String str32 = position29.toString();
        int int33 = position29.col();
        boolean boolean35 = position29.equals((java.lang.Object) (byte) 100);
        boolean boolean37 = position29.equals((java.lang.Object) 1.0d);
        cn.edu.gtiit.game2048.Cell cell38 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str39 = cell38.toString();
        cn.edu.gtiit.game2048.Cell cell40 = cell38.clone();
        cn.edu.gtiit.game2048.Cell cell41 = cell38.clone();
        cn.edu.gtiit.game2048.Cell cell42 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str43 = cell42.toString();
        cn.edu.gtiit.game2048.Cell cell44 = cell42.clone();
        java.lang.String str45 = cell42.toString();
        boolean boolean46 = cell38.canMergeWith(cell42);
        boolean boolean48 = cell38.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell49 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str50 = cell49.toString();
        cn.edu.gtiit.game2048.Cell cell51 = cell49.clone();
        cn.edu.gtiit.game2048.Cell cell52 = cell51.clone();
        java.lang.String str53 = cell51.toString();
        cn.edu.gtiit.game2048.Board.Position position56 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int57 = position56.col();
        cn.edu.gtiit.game2048.Cell cell58 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell59 = cell58.clone();
        boolean boolean60 = position56.equals((java.lang.Object) cell59);
        cn.edu.gtiit.game2048.Cell cell61 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str62 = cell61.toString();
        cn.edu.gtiit.game2048.Cell cell63 = cell61.clone();
        boolean boolean64 = cell63.isEmpty();
        boolean boolean65 = cell59.canMergeWith(cell63);
        cn.edu.gtiit.game2048.Cell cell66 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str67 = cell66.toString();
        cn.edu.gtiit.game2048.Cell cell68 = cell66.clone();
        cn.edu.gtiit.game2048.Cell cell69 = cell68.clone();
        cn.edu.gtiit.game2048.Cell cell70 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str71 = cell70.toString();
        cn.edu.gtiit.game2048.Cell cell72 = cell70.clone();
        java.lang.String str73 = cell70.toString();
        boolean boolean74 = cell70.isEmpty();
        cn.edu.gtiit.game2048.Cell cell75 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str76 = cell75.toString();
        java.lang.String str77 = cell75.toString();
        java.lang.String str78 = cell75.toString();
        boolean boolean79 = cell70.canMergeWith(cell75);
        cn.edu.gtiit.game2048.Cell cell80 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str81 = cell80.toString();
        cn.edu.gtiit.game2048.Cell cell82 = cell80.clone();
        java.lang.String str83 = cell82.toString();
        boolean boolean84 = cell70.canMergeWith(cell82);
        boolean boolean85 = cell68.canMergeWith(cell82);
        boolean boolean86 = cell59.canMergeWith(cell82);
        boolean boolean87 = cell51.canMergeWith(cell82);
        boolean boolean88 = cell38.canMergeWith(cell82);
        java.lang.String str89 = cell82.toString();
        boolean boolean90 = position29.equals((java.lang.Object) cell82);
        boolean boolean91 = cell82.isEmpty();
        boolean boolean92 = cell82.isEmpty();
        boolean boolean93 = cell21.canMergeWith(cell82);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell(2048, (int) (short) 100, cell82);
    }

    @Test
    public void test392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test392");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board.Position position13 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean15 = position13.equals((java.lang.Object) (byte) 1);
        java.lang.String str16 = position13.toString();
        int int17 = position13.col();
        boolean boolean19 = position13.equals((java.lang.Object) (byte) 100);
        cn.edu.gtiit.game2048.Cell cell20 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Cell cell22 = cell20.clone();
        cn.edu.gtiit.game2048.Cell cell23 = cell20.clone();
        cn.edu.gtiit.game2048.Cell cell24 = cell23.clone();
        cn.edu.gtiit.game2048.Cell cell25 = cell24.clone();
        boolean boolean26 = position13.equals((java.lang.Object) cell25);
        cn.edu.gtiit.game2048.Cell cell27 = cell25.clone();
        board2.setCell(10, (int) ' ', cell27);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and position13.", board2.equals(position13) == position13.equals(board2));
    }

    @Test
    public void test393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test393");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        int int12 = board2.getSize();
        boolean boolean13 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board16);
        boolean boolean18 = board16.moveRight();
        boolean boolean19 = board16.isWinningBoard();
        boolean boolean20 = board16.isLosingBoard();
        boolean boolean21 = board16.moveRight();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board(board16);
        boolean boolean23 = board22.isWinningBoard();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean24 = board2.equals((java.lang.Object) boolean23);
    }

    @Test
    public void test394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test394");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        boolean boolean6 = board3.moveLeft();
        boolean boolean7 = board3.isFull();
        java.lang.Class<?> wildcardClass8 = board3.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass8, and board2.", !(board2.equals(wildcardClass8) && wildcardClass8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test395");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        int int12 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell19 = cell18.clone();
        cn.edu.gtiit.game2048.Cell cell20 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell21 = cell20.clone();
        board2.setCell(3, 0, cell20);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell15.", board2.equals(cell15) == cell15.equals(board2));
    }

    @Test
    public void test396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test396");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) '4', 10);
    }

    @Test
    public void test397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test397");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) (-1));
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Position position6 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, 0);
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean8 = position6.equals((java.lang.Object) direction7);
        boolean boolean9 = board2.move(direction7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and position6.", board2.equals(position6) == position6.equals(board2));
    }

    @Test
    public void test398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test398");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 97);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean7 = board5.move(direction6);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction6.", board2.equals(direction6) == direction6.equals(board2));
    }

    @Test
    public void test399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test399");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        int int6 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell8 = cell7.clone();
        int int9 = cell7.getValue();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean10 = board2.equals((java.lang.Object) cell7);
    }

    @Test
    public void test400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test400");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 52);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board5);
        boolean boolean7 = board5.moveRight();
        boolean boolean8 = board5.moveDown();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board11);
        boolean boolean13 = board5.equals((java.lang.Object) board12);
        int int14 = board12.getSize();
        boolean boolean15 = board12.addRandomTile();
        boolean boolean16 = board12.moveLeft();
        boolean boolean17 = board12.moveUp();
        boolean boolean18 = position2.equals((java.lang.Object) boolean17);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board5.", position2.equals(board5) == board5.equals(position2));
    }

    @Test
    public void test401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test401");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell9.clone();
        cn.edu.gtiit.game2048.Cell cell12 = cell11.clone();
        boolean boolean13 = cell11.isEmpty();
        boolean boolean14 = cell7.canMergeWith(cell11);
        boolean boolean15 = cell4.canMergeWith(cell11);
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean19 = board18.hasEmptyCells();
        boolean boolean20 = board18.isFull();
        boolean boolean21 = board18.moveLeft();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board(board18);
        boolean boolean23 = board18.isWinningBoard();
        boolean boolean24 = cell11.equals((java.lang.Object) board18);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board18.", cell0.equals(board18) == board18.equals(cell0));
    }

    @Test
    public void test402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test402");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Cell cell11 = board2.getCell(4, (int) '#');
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell11, and board2.", !(board2.equals(cell11) && cell11.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test403");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.isFull();
        boolean boolean18 = board12.moveUp();
        boolean boolean19 = board12.moveLeft();
        java.lang.Class<?> wildcardClass20 = board12.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass20, and board2.", !(board2.equals(wildcardClass20) && wildcardClass20.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test404");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.hasEmptyCells();
        boolean boolean5 = board3.isLosingBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet6 = board3.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet6, and board2.", !(board2.equals(positionSet6) && positionSet6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test405");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.isWinningBoard();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell11 = board2.getCell(100, (int) (byte) -1);
    }

    @Test
    public void test406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test406");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board8.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet9, and board2.", !(board2.equals(positionSet9) && positionSet9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test407");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        boolean boolean8 = board2.isLosingBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet9, and board2.", !(board2.equals(positionSet9) && positionSet9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test408");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 1);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board5);
        boolean boolean7 = board5.moveRight();
        boolean boolean8 = board5.isWinningBoard();
        boolean boolean9 = board5.isLosingBoard();
        boolean boolean10 = board5.moveRight();
        boolean boolean11 = board5.isLosingBoard();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board5);
        boolean boolean13 = board5.moveUp();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean14 = board2.equals((java.lang.Object) boolean13);
    }

    @Test
    public void test409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test409");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        boolean boolean3 = board2.isLosingBoard();
        boolean boolean4 = board2.isLosingBoard();
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell6 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell9.clone();
        boolean boolean12 = cell11.isEmpty();
        boolean boolean13 = cell6.canMergeWith(cell11);
        cn.edu.gtiit.game2048.Cell cell14 = cell11.clone();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean15 = board2.equals((java.lang.Object) cell14);
    }

    @Test
    public void test410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test410");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, 0);
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell6 = cell3.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = position2.equals((java.lang.Object) cell6);
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell10 = cell9.clone();
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        java.lang.String str14 = cell11.toString();
        java.lang.String str15 = cell11.toString();
        int int16 = cell11.getValue();
        boolean boolean17 = cell10.canMergeWith(cell11);
        boolean boolean18 = cell6.canMergeWith(cell11);
        cn.edu.gtiit.game2048.Cell cell19 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        java.lang.String str22 = cell19.toString();
        java.lang.String str23 = cell19.toString();
        boolean boolean24 = cell19.isEmpty();
        cn.edu.gtiit.game2048.Cell cell25 = cell19.clone();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell26 = cell6.mergeWith(cell19);
    }

    @Test
    public void test411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test411");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        boolean boolean3 = board2.isLosingBoard();
        boolean boolean4 = board2.isLosingBoard();
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, 0);
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean12 = position10.equals((java.lang.Object) direction11);
        boolean boolean13 = board2.move(direction11);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and position10.", board2.equals(position10) == position10.equals(board2));
    }

    @Test
    public void test412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test412");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean7 = board2.move(direction6);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction6.", board2.equals(direction6) == direction6.equals(board2));
    }

    @Test
    public void test413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test413");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isFull();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board7.moveRight();
        boolean boolean10 = board7.isLosingBoard();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean12 = board2.equals((java.lang.Object) board7);
        boolean boolean13 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell16 = board2.getCell((int) (byte) 0, (int) '#');
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell16, and board2.", !(board2.equals(cell16) && cell16.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test414");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean10 = board9.moveLeft();
        boolean boolean11 = board2.equals((java.lang.Object) board9);
        boolean boolean12 = board9.moveDown();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell15 = board9.getCell((int) (byte) 100, (int) (short) 10);
    }

    @Test
    public void test415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test415");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        boolean boolean8 = position2.equals((java.lang.Object) (byte) 100);
        int int9 = position2.col();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        boolean boolean14 = board12.moveRight();
        boolean boolean15 = board12.isWinningBoard();
        boolean boolean16 = board12.isLosingBoard();
        boolean boolean17 = board12.moveRight();
        boolean boolean18 = position2.equals((java.lang.Object) board12);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board12.", position2.equals(board12) == board12.equals(position2));
    }

    @Test
    public void test416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test416");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 10);
    }

    @Test
    public void test417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test417");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int10 = position9.col();
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell12 = cell11.clone();
        boolean boolean13 = position9.equals((java.lang.Object) cell12);
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        boolean boolean17 = cell16.isEmpty();
        boolean boolean18 = cell12.canMergeWith(cell16);
        cn.edu.gtiit.game2048.Cell cell19 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell22 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str23 = cell22.toString();
        cn.edu.gtiit.game2048.Cell cell24 = cell22.clone();
        boolean boolean25 = cell24.isEmpty();
        boolean boolean26 = cell19.canMergeWith(cell24);
        cn.edu.gtiit.game2048.Cell cell27 = cell24.clone();
        boolean boolean29 = cell24.equals((java.lang.Object) ' ');
        boolean boolean30 = cell16.canMergeWith(cell24);
        boolean boolean31 = cell16.isEmpty();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean32 = board2.equals((java.lang.Object) cell16);
    }

    @Test
    public void test418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test418");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell5 = cell4.clone();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(52, (long) '4');
        boolean boolean9 = cell4.equals((java.lang.Object) '4');
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board8.", cell0.equals(board8) == board8.equals(cell0));
    }

    @Test
    public void test419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test419");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.moveLeft();
        java.lang.Class<?> wildcardClass6 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass6, and board2.", !(board2.equals(wildcardClass6) && wildcardClass6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test420");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 2048);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell5 = board2.getCell(0, (int) (byte) 10);
    }

    @Test
    public void test421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test421");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        java.lang.String str14 = cell11.toString();
        java.lang.String str15 = cell11.toString();
        boolean boolean16 = cell11.isEmpty();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) 'a', (int) (short) 100, cell11);
    }

    @Test
    public void test422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test422");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet9, and board2.", !(board2.equals(positionSet9) && positionSet9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test423");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, 0L);
        boolean boolean3 = board2.isLosingBoard();
        int int4 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position(10, 1073741824);
        int int8 = position7.col();
        java.lang.String str9 = position7.toString();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean10 = board2.equals((java.lang.Object) str9);
    }

    @Test
    public void test424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test424");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        cn.edu.gtiit.game2048.Cell cell13 = cell12.clone();
        java.lang.String str14 = cell12.toString();
        boolean boolean16 = cell12.equals((java.lang.Object) 10L);
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        java.lang.String str19 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell20 = cell17.clone();
        cn.edu.gtiit.game2048.Cell cell21 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Cell cell23 = cell21.clone();
        boolean boolean24 = cell21.isEmpty();
        java.lang.Object obj25 = null;
        boolean boolean26 = cell21.equals(obj25);
        cn.edu.gtiit.game2048.Cell cell27 = cell21.clone();
        boolean boolean28 = cell20.canMergeWith(cell27);
        boolean boolean29 = cell12.canMergeWith(cell27);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell(2048, (int) '#', cell12);
    }

    @Test
    public void test425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test425");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) 0);
    }

    @Test
    public void test426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test426");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 0, 52);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board5);
        int int7 = board5.getScore();
        boolean boolean8 = board5.moveLeft();
        boolean boolean9 = board5.isFull();
        boolean boolean10 = board5.isLosingBoard();
        boolean boolean11 = position2.equals((java.lang.Object) board5);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board5.", position2.equals(board5) == board5.equals(position2));
    }

    @Test
    public void test427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test427");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.row();
        int int7 = position2.col();
        int int8 = position2.row();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board11);
        boolean boolean13 = board11.moveLeft();
        int int14 = board11.getSize();
        boolean boolean15 = board11.moveLeft();
        boolean boolean16 = board11.moveLeft();
        boolean boolean17 = position2.equals((java.lang.Object) boolean16);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board11.", position2.equals(board11) == board11.equals(position2));
    }

    @Test
    public void test428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test428");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) 97);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell5 = board2.getCell((int) (byte) 0, (int) (short) 100);
    }

    @Test
    public void test429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test429");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.addRandomTile();
        boolean boolean13 = board9.moveUp();
        int int14 = board9.getScore();
        boolean boolean15 = board9.hasEmptyCells();
        boolean boolean16 = board9.hasEmptyCells();
        cn.edu.gtiit.game2048.Board.Direction direction17 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean18 = board9.move(direction17);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction17.", board2.equals(direction17) == direction17.equals(board2));
    }

    @Test
    public void test430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test430");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 97);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell6 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        int int9 = cell8.getValue();
        cn.edu.gtiit.game2048.Cell cell10 = cell8.clone();
        int int11 = cell10.getValue();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) (byte) 0, 100, cell10);
    }

    @Test
    public void test431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test431");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        boolean boolean4 = cell3.isEmpty();
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int8 = position7.col();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell10 = cell9.clone();
        boolean boolean11 = position7.equals((java.lang.Object) cell10);
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        boolean boolean18 = cell17.isEmpty();
        boolean boolean19 = cell12.canMergeWith(cell17);
        boolean boolean20 = cell10.canMergeWith(cell12);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell21 = cell3.mergeWith(cell12);
    }

    @Test
    public void test432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test432");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board7.moveRight();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board7.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet9, and board2.", !(board2.equals(positionSet9) && positionSet9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test433");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        int int3 = position2.row();
        java.lang.String str4 = position2.toString();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board7.moveLeft();
        boolean boolean10 = board7.moveUp();
        boolean boolean11 = board7.moveLeft();
        int int12 = board7.getScore();
        int int13 = board7.getMaxValue();
        int int14 = board7.getScore();
        boolean boolean15 = position2.equals((java.lang.Object) board7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board7.", position2.equals(board7) == board7.equals(position2));
    }

    @Test
    public void test434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test434");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 2048);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet3 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet3, and board2.", !(board2.equals(positionSet3) && positionSet3.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test435");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        boolean boolean4 = cell3.isEmpty();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        int int6 = cell5.getValue();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board9);
        boolean boolean11 = board9.moveRight();
        boolean boolean12 = board9.moveDown();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board(board15);
        boolean boolean17 = board9.equals((java.lang.Object) board16);
        boolean boolean18 = board9.isFull();
        boolean boolean19 = board9.addRandomTile();
        boolean boolean20 = cell5.equals((java.lang.Object) boolean19);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on cell0 and board9.", cell0.equals(board9) == board9.equals(cell0));
    }

    @Test
    public void test436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test436");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean8 = board2.move(direction7);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction7.", board2.equals(direction7) == direction7.equals(board2));
    }

    @Test
    public void test437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test437");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.hasEmptyCells();
        boolean boolean7 = board3.hasEmptyCells();
        boolean boolean8 = board3.hasEmptyCells();
        java.lang.Class<?> wildcardClass9 = board3.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass9, and board2.", !(board2.equals(wildcardClass9) && wildcardClass9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test438");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.isLosingBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet6 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet6, and board2.", !(board2.equals(positionSet6) && positionSet6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test439");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isLosingBoard();
        int int8 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board.Position position11 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean13 = position11.equals((java.lang.Object) (byte) 1);
        java.lang.String str14 = position11.toString();
        int int15 = position11.col();
        boolean boolean17 = position11.equals((java.lang.Object) (byte) 100);
        boolean boolean19 = position11.equals((java.lang.Object) 1.0d);
        cn.edu.gtiit.game2048.Cell cell20 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Cell cell22 = cell20.clone();
        cn.edu.gtiit.game2048.Cell cell23 = cell20.clone();
        cn.edu.gtiit.game2048.Cell cell24 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str25 = cell24.toString();
        cn.edu.gtiit.game2048.Cell cell26 = cell24.clone();
        java.lang.String str27 = cell24.toString();
        boolean boolean28 = cell20.canMergeWith(cell24);
        boolean boolean30 = cell20.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell31 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str32 = cell31.toString();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        cn.edu.gtiit.game2048.Cell cell34 = cell33.clone();
        java.lang.String str35 = cell33.toString();
        cn.edu.gtiit.game2048.Board.Position position38 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int39 = position38.col();
        cn.edu.gtiit.game2048.Cell cell40 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell41 = cell40.clone();
        boolean boolean42 = position38.equals((java.lang.Object) cell41);
        cn.edu.gtiit.game2048.Cell cell43 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str44 = cell43.toString();
        cn.edu.gtiit.game2048.Cell cell45 = cell43.clone();
        boolean boolean46 = cell45.isEmpty();
        boolean boolean47 = cell41.canMergeWith(cell45);
        cn.edu.gtiit.game2048.Cell cell48 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str49 = cell48.toString();
        cn.edu.gtiit.game2048.Cell cell50 = cell48.clone();
        cn.edu.gtiit.game2048.Cell cell51 = cell50.clone();
        cn.edu.gtiit.game2048.Cell cell52 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str53 = cell52.toString();
        cn.edu.gtiit.game2048.Cell cell54 = cell52.clone();
        java.lang.String str55 = cell52.toString();
        boolean boolean56 = cell52.isEmpty();
        cn.edu.gtiit.game2048.Cell cell57 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str58 = cell57.toString();
        java.lang.String str59 = cell57.toString();
        java.lang.String str60 = cell57.toString();
        boolean boolean61 = cell52.canMergeWith(cell57);
        cn.edu.gtiit.game2048.Cell cell62 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str63 = cell62.toString();
        cn.edu.gtiit.game2048.Cell cell64 = cell62.clone();
        java.lang.String str65 = cell64.toString();
        boolean boolean66 = cell52.canMergeWith(cell64);
        boolean boolean67 = cell50.canMergeWith(cell64);
        boolean boolean68 = cell41.canMergeWith(cell64);
        boolean boolean69 = cell33.canMergeWith(cell64);
        boolean boolean70 = cell20.canMergeWith(cell64);
        java.lang.String str71 = cell64.toString();
        boolean boolean72 = position11.equals((java.lang.Object) cell64);
        java.lang.String str73 = position11.toString();
        cn.edu.gtiit.game2048.Board.Direction direction74 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean75 = position11.equals((java.lang.Object) direction74);
        boolean boolean76 = board2.move(direction74);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and position11.", board2.equals(position11) == position11.equals(board2));
    }

    @Test
    public void test440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test440");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isLosingBoard();
        int int10 = board2.getMaxValue();
        boolean boolean11 = board2.moveDown();
        boolean boolean12 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board.Direction direction13 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean14 = board2.move(direction13);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction13.", board2.equals(direction13) == direction13.equals(board2));
    }

    @Test
    public void test441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test441");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 1, (long) (byte) 100);
    }

    @Test
    public void test442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test442");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (-1L));
        int int3 = board2.getSize();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveLeft();
        java.lang.Class<?> wildcardClass6 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass6, and board2.", !(board2.equals(wildcardClass6) && wildcardClass6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test443");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell15 = cell13.clone();
        cn.edu.gtiit.game2048.Cell cell16 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        boolean boolean19 = cell18.isEmpty();
        boolean boolean20 = cell13.canMergeWith(cell18);
        cn.edu.gtiit.game2048.Cell cell21 = cell18.clone();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board9.setCell((int) (byte) 1, 2048, cell21);
    }

    @Test
    public void test444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test444");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet7, and board2.", !(board2.equals(positionSet7) && positionSet7.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test445");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.moveLeft();
        boolean boolean18 = board12.isWinningBoard();
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board(board21);
        boolean boolean23 = board21.moveLeft();
        boolean boolean24 = board21.moveUp();
        boolean boolean25 = board21.moveLeft();
        int int26 = board21.getMaxValue();
        int int27 = board21.getSize();
        boolean boolean28 = board21.isWinningBoard();
        boolean boolean29 = board21.isFull();
        boolean boolean30 = board21.isFull();
        boolean boolean31 = board12.equals((java.lang.Object) board21);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet32 = board12.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet32, and board2.", !(board2.equals(positionSet32) && positionSet32.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test446");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        int int7 = board2.getMaxValue();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(97, 52);
    }

    @Test
    public void test447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test447");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet8 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet8, and board2.", !(board2.equals(positionSet8) && positionSet8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test448");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 10, (-1));
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell6 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        java.lang.String str10 = cell7.toString();
        boolean boolean11 = cell7.isEmpty();
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        java.lang.String str14 = cell12.toString();
        java.lang.String str15 = cell12.toString();
        boolean boolean16 = cell7.canMergeWith(cell12);
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell19 = cell17.clone();
        java.lang.String str20 = cell19.toString();
        boolean boolean21 = cell7.canMergeWith(cell19);
        boolean boolean22 = cell5.canMergeWith(cell19);
        boolean boolean23 = position2.equals((java.lang.Object) cell19);
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board27 = new cn.edu.gtiit.game2048.Board(board26);
        boolean boolean28 = board26.moveRight();
        boolean boolean29 = board26.moveDown();
        cn.edu.gtiit.game2048.Board board32 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board33 = new cn.edu.gtiit.game2048.Board(board32);
        boolean boolean34 = board26.equals((java.lang.Object) board33);
        cn.edu.gtiit.game2048.Board board37 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board38 = new cn.edu.gtiit.game2048.Board(board37);
        cn.edu.gtiit.game2048.Board board41 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board42 = new cn.edu.gtiit.game2048.Board(board41);
        boolean boolean43 = board41.moveLeft();
        int int44 = board41.getMaxValue();
        cn.edu.gtiit.game2048.Board board47 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board48 = new cn.edu.gtiit.game2048.Board(board47);
        int int49 = board47.getScore();
        boolean boolean50 = board41.equals((java.lang.Object) board47);
        boolean boolean51 = board38.equals((java.lang.Object) board47);
        boolean boolean52 = board47.moveLeft();
        boolean boolean53 = board47.moveDown();
        boolean boolean54 = board33.equals((java.lang.Object) board47);
        boolean boolean55 = board33.isLosingBoard();
        boolean boolean56 = cell19.equals((java.lang.Object) boolean55);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board26.", position2.equals(board26) == board26.equals(position2));
    }

    @Test
    public void test449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test449");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        java.lang.String str7 = cell5.toString();
        java.lang.String str8 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell9.clone();
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        boolean boolean15 = cell14.isEmpty();
        boolean boolean16 = cell9.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Cell cell17 = cell14.clone();
        boolean boolean19 = cell14.equals((java.lang.Object) ' ');
        boolean boolean20 = cell5.canMergeWith(cell14);
        int int21 = cell5.getValue();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell22 = cell3.mergeWith(cell5);
    }

    @Test
    public void test450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test450");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position(97, (int) '#');
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean13 = board2.equals((java.lang.Object) '#');
    }

    @Test
    public void test451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test451");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.hasEmptyCells();
        java.lang.Class<?> wildcardClass7 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass7, and board2.", !(board2.equals(wildcardClass7) && wildcardClass7.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test452");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Cell cell8 = board2.getCell((int) (byte) 1, 3);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell8, and board2.", !(board2.equals(cell8) && cell8.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test453");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        boolean boolean6 = cell3.isEmpty();
        java.lang.String str7 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell8 = cell3.clone();
        boolean boolean9 = cell0.canMergeWith(cell8);
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        cn.edu.gtiit.game2048.Cell cell13 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        java.lang.String str17 = cell14.toString();
        boolean boolean18 = cell14.isEmpty();
        cn.edu.gtiit.game2048.Cell cell19 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        java.lang.String str21 = cell19.toString();
        java.lang.String str22 = cell19.toString();
        boolean boolean23 = cell14.canMergeWith(cell19);
        cn.edu.gtiit.game2048.Cell cell24 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str25 = cell24.toString();
        cn.edu.gtiit.game2048.Cell cell26 = cell24.clone();
        java.lang.String str27 = cell26.toString();
        boolean boolean28 = cell14.canMergeWith(cell26);
        boolean boolean29 = cell12.canMergeWith(cell26);
        cn.edu.gtiit.game2048.Cell cell30 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str31 = cell30.toString();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        cn.edu.gtiit.game2048.Cell cell33 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str34 = cell33.toString();
        cn.edu.gtiit.game2048.Cell cell35 = cell33.clone();
        boolean boolean36 = cell35.isEmpty();
        boolean boolean37 = cell30.canMergeWith(cell35);
        java.lang.String str38 = cell35.toString();
        cn.edu.gtiit.game2048.Cell cell39 = cell35.clone();
        cn.edu.gtiit.game2048.Cell cell40 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell41 = cell40.clone();
        int int42 = cell41.getValue();
        boolean boolean43 = cell35.canMergeWith(cell41);
        boolean boolean44 = cell26.equals((java.lang.Object) cell41);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell45 = cell0.mergeWith(cell26);
    }

    @Test
    public void test454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test454");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) ' ');
    }

    @Test
    public void test455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test455");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet6 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet6, and board2.", !(board2.equals(positionSet6) && positionSet6.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test456");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.Object obj4 = null;
        boolean boolean5 = cell0.equals(obj4);
        cn.edu.gtiit.game2048.Cell cell6 = cell0.clone();
        boolean boolean7 = cell0.isEmpty();
        int int8 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell9 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        boolean boolean18 = cell17.isEmpty();
        boolean boolean19 = cell12.canMergeWith(cell17);
        boolean boolean20 = cell17.isEmpty();
        boolean boolean21 = cell11.canMergeWith(cell17);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell22 = cell0.mergeWith(cell17);
    }

    @Test
    public void test457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test457");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board.Position position13 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int14 = position13.col();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell16 = cell15.clone();
        boolean boolean17 = position13.equals((java.lang.Object) cell16);
        cn.edu.gtiit.game2048.Cell cell18 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Cell cell20 = cell18.clone();
        boolean boolean21 = cell20.isEmpty();
        boolean boolean22 = cell16.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        cn.edu.gtiit.game2048.Cell cell26 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str27 = cell26.toString();
        cn.edu.gtiit.game2048.Cell cell28 = cell26.clone();
        boolean boolean29 = cell28.isEmpty();
        boolean boolean30 = cell23.canMergeWith(cell28);
        cn.edu.gtiit.game2048.Cell cell31 = cell28.clone();
        boolean boolean33 = cell28.equals((java.lang.Object) ' ');
        boolean boolean34 = cell20.canMergeWith(cell28);
        cn.edu.gtiit.game2048.Board.Position position37 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        boolean boolean39 = position37.equals((java.lang.Object) (short) 0);
        cn.edu.gtiit.game2048.Board.Position position42 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int43 = position42.col();
        int int44 = position42.row();
        boolean boolean45 = position37.equals((java.lang.Object) position42);
        int int46 = position42.col();
        cn.edu.gtiit.game2048.Cell cell47 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str48 = cell47.toString();
        cn.edu.gtiit.game2048.Cell cell49 = cell47.clone();
        cn.edu.gtiit.game2048.Cell cell50 = cell49.clone();
        boolean boolean51 = position42.equals((java.lang.Object) cell49);
        cn.edu.gtiit.game2048.Cell cell52 = cell49.clone();
        boolean boolean53 = cell20.canMergeWith(cell49);
        java.lang.Object obj54 = null;
        boolean boolean55 = cell20.equals(obj54);
        board2.setCell(0, 2, cell20);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and position13.", board2.equals(position13) == position13.equals(board2));
    }

    @Test
    public void test458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test458");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 97);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell8 = board5.getCell((int) (byte) 100, (int) (short) 10);
    }

    @Test
    public void test459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test459");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int3 = position2.col();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell5 = cell4.clone();
        boolean boolean6 = position2.equals((java.lang.Object) cell5);
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        boolean boolean10 = cell9.isEmpty();
        boolean boolean11 = cell5.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cell14.clone();
        cn.edu.gtiit.game2048.Cell cell16 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        java.lang.String str19 = cell16.toString();
        boolean boolean20 = cell16.isEmpty();
        cn.edu.gtiit.game2048.Cell cell21 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str22 = cell21.toString();
        java.lang.String str23 = cell21.toString();
        java.lang.String str24 = cell21.toString();
        boolean boolean25 = cell16.canMergeWith(cell21);
        cn.edu.gtiit.game2048.Cell cell26 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str27 = cell26.toString();
        cn.edu.gtiit.game2048.Cell cell28 = cell26.clone();
        java.lang.String str29 = cell28.toString();
        boolean boolean30 = cell16.canMergeWith(cell28);
        boolean boolean31 = cell14.canMergeWith(cell28);
        boolean boolean32 = cell5.canMergeWith(cell28);
        cn.edu.gtiit.game2048.Cell cell33 = cell28.clone();
        cn.edu.gtiit.game2048.Board.Position position36 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int37 = position36.col();
        cn.edu.gtiit.game2048.Cell cell38 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell39 = cell38.clone();
        boolean boolean40 = position36.equals((java.lang.Object) cell39);
        cn.edu.gtiit.game2048.Cell cell41 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str42 = cell41.toString();
        cn.edu.gtiit.game2048.Cell cell43 = cell41.clone();
        boolean boolean44 = cell43.isEmpty();
        boolean boolean45 = cell39.canMergeWith(cell43);
        cn.edu.gtiit.game2048.Cell cell46 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str47 = cell46.toString();
        cn.edu.gtiit.game2048.Cell cell48 = cell46.clone();
        cn.edu.gtiit.game2048.Cell cell49 = cell48.clone();
        cn.edu.gtiit.game2048.Cell cell50 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str51 = cell50.toString();
        cn.edu.gtiit.game2048.Cell cell52 = cell50.clone();
        java.lang.String str53 = cell50.toString();
        boolean boolean54 = cell50.isEmpty();
        cn.edu.gtiit.game2048.Cell cell55 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str56 = cell55.toString();
        java.lang.String str57 = cell55.toString();
        java.lang.String str58 = cell55.toString();
        boolean boolean59 = cell50.canMergeWith(cell55);
        cn.edu.gtiit.game2048.Cell cell60 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str61 = cell60.toString();
        cn.edu.gtiit.game2048.Cell cell62 = cell60.clone();
        java.lang.String str63 = cell62.toString();
        boolean boolean64 = cell50.canMergeWith(cell62);
        boolean boolean65 = cell48.canMergeWith(cell62);
        boolean boolean66 = cell39.canMergeWith(cell62);
        int int67 = cell62.getValue();
        boolean boolean68 = cell62.isEmpty();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell69 = cell33.mergeWith(cell62);
    }

    @Test
    public void test460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test460");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell4.toString();
        boolean boolean8 = cell0.canMergeWith(cell4);
        boolean boolean10 = cell0.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell11 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell13 = cell0.mergeWith(cell12);
    }

    @Test
    public void test461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test461");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell8 = cell5.clone();
        java.lang.String str9 = cell8.toString();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell10 = cell3.mergeWith(cell8);
    }

    @Test
    public void test462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test462");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        cn.edu.gtiit.game2048.Cell cell8 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell10 = cell8.clone();
        cn.edu.gtiit.game2048.Cell cell11 = cell10.clone();
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        java.lang.String str15 = cell12.toString();
        boolean boolean16 = cell12.isEmpty();
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        java.lang.String str19 = cell17.toString();
        java.lang.String str20 = cell17.toString();
        boolean boolean21 = cell12.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Cell cell22 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str23 = cell22.toString();
        cn.edu.gtiit.game2048.Cell cell24 = cell22.clone();
        java.lang.String str25 = cell24.toString();
        boolean boolean26 = cell12.canMergeWith(cell24);
        boolean boolean27 = cell10.canMergeWith(cell24);
        cn.edu.gtiit.game2048.Cell cell28 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str29 = cell28.toString();
        cn.edu.gtiit.game2048.Cell cell30 = cell28.clone();
        cn.edu.gtiit.game2048.Cell cell31 = cell28.clone();
        cn.edu.gtiit.game2048.Cell cell32 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str33 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell34 = cell32.clone();
        java.lang.String str35 = cell32.toString();
        boolean boolean36 = cell28.canMergeWith(cell32);
        boolean boolean38 = cell28.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell39 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str40 = cell39.toString();
        cn.edu.gtiit.game2048.Cell cell41 = cell39.clone();
        cn.edu.gtiit.game2048.Cell cell42 = cell41.clone();
        java.lang.String str43 = cell41.toString();
        cn.edu.gtiit.game2048.Board.Position position46 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int47 = position46.col();
        cn.edu.gtiit.game2048.Cell cell48 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell49 = cell48.clone();
        boolean boolean50 = position46.equals((java.lang.Object) cell49);
        cn.edu.gtiit.game2048.Cell cell51 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str52 = cell51.toString();
        cn.edu.gtiit.game2048.Cell cell53 = cell51.clone();
        boolean boolean54 = cell53.isEmpty();
        boolean boolean55 = cell49.canMergeWith(cell53);
        cn.edu.gtiit.game2048.Cell cell56 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str57 = cell56.toString();
        cn.edu.gtiit.game2048.Cell cell58 = cell56.clone();
        cn.edu.gtiit.game2048.Cell cell59 = cell58.clone();
        cn.edu.gtiit.game2048.Cell cell60 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str61 = cell60.toString();
        cn.edu.gtiit.game2048.Cell cell62 = cell60.clone();
        java.lang.String str63 = cell60.toString();
        boolean boolean64 = cell60.isEmpty();
        cn.edu.gtiit.game2048.Cell cell65 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str66 = cell65.toString();
        java.lang.String str67 = cell65.toString();
        java.lang.String str68 = cell65.toString();
        boolean boolean69 = cell60.canMergeWith(cell65);
        cn.edu.gtiit.game2048.Cell cell70 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str71 = cell70.toString();
        cn.edu.gtiit.game2048.Cell cell72 = cell70.clone();
        java.lang.String str73 = cell72.toString();
        boolean boolean74 = cell60.canMergeWith(cell72);
        boolean boolean75 = cell58.canMergeWith(cell72);
        boolean boolean76 = cell49.canMergeWith(cell72);
        boolean boolean77 = cell41.canMergeWith(cell72);
        boolean boolean78 = cell28.canMergeWith(cell72);
        java.lang.String str79 = cell72.toString();
        boolean boolean80 = cell24.canMergeWith(cell72);
        cn.edu.gtiit.game2048.Cell cell81 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str82 = cell81.toString();
        cn.edu.gtiit.game2048.Cell cell83 = cell81.clone();
        java.lang.String str84 = cell81.toString();
        java.lang.String str85 = cell81.toString();
        boolean boolean86 = cell24.canMergeWith(cell81);
        board2.setCell(1, 1, cell24);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell8.", board2.equals(cell8) == cell8.equals(board2));
    }

    @Test
    public void test463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test463");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 35);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int10 = position9.col();
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell12 = cell11.clone();
        boolean boolean13 = position9.equals((java.lang.Object) cell12);
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        boolean boolean17 = cell16.isEmpty();
        boolean boolean18 = cell12.canMergeWith(cell16);
        cn.edu.gtiit.game2048.Cell cell19 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell22 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str23 = cell22.toString();
        cn.edu.gtiit.game2048.Cell cell24 = cell22.clone();
        boolean boolean25 = cell24.isEmpty();
        boolean boolean26 = cell19.canMergeWith(cell24);
        cn.edu.gtiit.game2048.Cell cell27 = cell24.clone();
        boolean boolean29 = cell24.equals((java.lang.Object) ' ');
        boolean boolean30 = cell16.canMergeWith(cell24);
        cn.edu.gtiit.game2048.Board.Position position33 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        boolean boolean35 = position33.equals((java.lang.Object) (short) 0);
        cn.edu.gtiit.game2048.Board.Position position38 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int39 = position38.col();
        int int40 = position38.row();
        boolean boolean41 = position33.equals((java.lang.Object) position38);
        int int42 = position38.col();
        cn.edu.gtiit.game2048.Cell cell43 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str44 = cell43.toString();
        cn.edu.gtiit.game2048.Cell cell45 = cell43.clone();
        cn.edu.gtiit.game2048.Cell cell46 = cell45.clone();
        boolean boolean47 = position38.equals((java.lang.Object) cell45);
        cn.edu.gtiit.game2048.Cell cell48 = cell45.clone();
        boolean boolean49 = cell16.canMergeWith(cell45);
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell(1073741824, (int) (short) -1, cell16);
    }

    @Test
    public void test464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test464");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isLosingBoard();
        int int9 = board2.getScore();
        boolean boolean10 = board2.isFull();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell13 = board2.getCell(1073741824, 2);
    }

    @Test
    public void test465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test465");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        boolean boolean14 = board13.moveRight();
        boolean boolean15 = board13.moveUp();
        int int16 = board13.getMaxValue();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet17 = board13.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet17, and board2.", !(board2.equals(positionSet17) && positionSet17.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test466");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean9 = board2.move(direction8);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction8.", board2.equals(direction8) == direction8.equals(board2));
    }

    @Test
    public void test467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test467");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(52);
    }

    @Test
    public void test468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test468");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) '#');
    }

    @Test
    public void test469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test469");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        int int8 = board2.getScore();
        cn.edu.gtiit.game2048.Board.Position position13 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int14 = position13.col();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell16 = cell15.clone();
        boolean boolean17 = position13.equals((java.lang.Object) cell16);
        cn.edu.gtiit.game2048.Cell cell18 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Cell cell20 = cell18.clone();
        boolean boolean21 = cell20.isEmpty();
        boolean boolean22 = cell16.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        cn.edu.gtiit.game2048.Cell cell26 = cell25.clone();
        cn.edu.gtiit.game2048.Cell cell27 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Cell cell29 = cell27.clone();
        java.lang.String str30 = cell27.toString();
        boolean boolean31 = cell27.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str33 = cell32.toString();
        java.lang.String str34 = cell32.toString();
        java.lang.String str35 = cell32.toString();
        boolean boolean36 = cell27.canMergeWith(cell32);
        cn.edu.gtiit.game2048.Cell cell37 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str38 = cell37.toString();
        cn.edu.gtiit.game2048.Cell cell39 = cell37.clone();
        java.lang.String str40 = cell39.toString();
        boolean boolean41 = cell27.canMergeWith(cell39);
        boolean boolean42 = cell25.canMergeWith(cell39);
        boolean boolean43 = cell16.canMergeWith(cell39);
        cn.edu.gtiit.game2048.Cell cell44 = cell39.clone();
        java.lang.String str45 = cell44.toString();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        board2.setCell((int) (byte) 0, (int) (byte) -1, cell44);
    }

    @Test
    public void test470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test470");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        boolean boolean6 = cell5.isEmpty();
        boolean boolean7 = cell0.canMergeWith(cell5);
        boolean boolean8 = cell5.isEmpty();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        java.lang.String str11 = cell9.toString();
        java.lang.String str12 = cell9.toString();
        java.lang.String str13 = cell9.toString();
        boolean boolean14 = cell9.isEmpty();
        cn.edu.gtiit.game2048.Board.Position position17 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int18 = position17.col();
        cn.edu.gtiit.game2048.Cell cell19 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell20 = cell19.clone();
        boolean boolean21 = position17.equals((java.lang.Object) cell20);
        cn.edu.gtiit.game2048.Cell cell22 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str23 = cell22.toString();
        cn.edu.gtiit.game2048.Cell cell24 = cell22.clone();
        boolean boolean25 = cell24.isEmpty();
        boolean boolean26 = cell20.canMergeWith(cell24);
        cn.edu.gtiit.game2048.Cell cell27 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Cell cell29 = cell27.clone();
        cn.edu.gtiit.game2048.Cell cell30 = cell29.clone();
        cn.edu.gtiit.game2048.Cell cell31 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str32 = cell31.toString();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        java.lang.String str34 = cell31.toString();
        boolean boolean35 = cell31.isEmpty();
        cn.edu.gtiit.game2048.Cell cell36 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str37 = cell36.toString();
        java.lang.String str38 = cell36.toString();
        java.lang.String str39 = cell36.toString();
        boolean boolean40 = cell31.canMergeWith(cell36);
        cn.edu.gtiit.game2048.Cell cell41 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str42 = cell41.toString();
        cn.edu.gtiit.game2048.Cell cell43 = cell41.clone();
        java.lang.String str44 = cell43.toString();
        boolean boolean45 = cell31.canMergeWith(cell43);
        boolean boolean46 = cell29.canMergeWith(cell43);
        boolean boolean47 = cell20.canMergeWith(cell43);
        int int48 = cell43.getValue();
        boolean boolean49 = cell9.equals((java.lang.Object) cell43);
        boolean boolean50 = cell5.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell51 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str52 = cell51.toString();
        cn.edu.gtiit.game2048.Cell cell53 = cell51.clone();
        boolean boolean54 = cell51.isEmpty();
        java.lang.Object obj55 = null;
        boolean boolean56 = cell51.equals(obj55);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell57 = cell9.mergeWith(cell51);
    }

    @Test
    public void test471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test471");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        boolean boolean8 = position2.equals((java.lang.Object) (byte) 100);
        int int9 = position2.col();
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean14 = position12.equals((java.lang.Object) (byte) 1);
        java.lang.String str15 = position12.toString();
        int int16 = position12.col();
        boolean boolean18 = position12.equals((java.lang.Object) (byte) 100);
        boolean boolean19 = position2.equals((java.lang.Object) boolean18);
        cn.edu.gtiit.game2048.Board.Position position22 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean24 = position22.equals((java.lang.Object) (byte) 1);
        java.lang.String str25 = position22.toString();
        int int26 = position22.col();
        boolean boolean28 = position22.equals((java.lang.Object) (byte) 100);
        boolean boolean29 = position2.equals((java.lang.Object) (byte) 100);
        int int30 = position2.col();
        cn.edu.gtiit.game2048.Board board33 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean34 = board33.moveLeft();
        int int35 = board33.getScore();
        boolean boolean36 = board33.moveRight();
        boolean boolean37 = board33.addRandomTile();
        boolean boolean38 = board33.addRandomTile();
        int int39 = board33.getSize();
        boolean boolean40 = position2.equals((java.lang.Object) int39);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board33.", position2.equals(board33) == board33.equals(position2));
    }

    @Test
    public void test472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test472");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveLeft();
        int int9 = board6.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        boolean boolean15 = board6.equals((java.lang.Object) board12);
        boolean boolean16 = board3.equals((java.lang.Object) board12);
        boolean boolean17 = board12.moveLeft();
        boolean boolean18 = board12.moveDown();
        boolean boolean19 = board12.moveDown();
        boolean boolean20 = board12.isWinningBoard();
        cn.edu.gtiit.game2048.Board.Direction direction21 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean22 = board12.move(direction21);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and direction21.", board2.equals(direction21) == direction21.equals(board2));
    }

    @Test
    public void test473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test473");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, 1073741824);
        int int9 = position8.row();
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean10 = board2.equals((java.lang.Object) int9);
    }

    @Test
    public void test474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test474");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        boolean boolean8 = position2.equals((java.lang.Object) (byte) 100);
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell9.clone();
        cn.edu.gtiit.game2048.Cell cell12 = cell9.clone();
        cn.edu.gtiit.game2048.Cell cell13 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell14 = cell13.clone();
        boolean boolean15 = position2.equals((java.lang.Object) cell14);
        cn.edu.gtiit.game2048.Board.Position position18 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean20 = position18.equals((java.lang.Object) (byte) 1);
        java.lang.String str21 = position18.toString();
        boolean boolean22 = cell14.equals((java.lang.Object) str21);
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        cn.edu.gtiit.game2048.Cell cell26 = cell23.clone();
        cn.edu.gtiit.game2048.Cell cell27 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Cell cell29 = cell27.clone();
        java.lang.String str30 = cell27.toString();
        boolean boolean31 = cell23.canMergeWith(cell27);
        boolean boolean33 = cell23.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell34 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str35 = cell34.toString();
        cn.edu.gtiit.game2048.Cell cell36 = cell34.clone();
        cn.edu.gtiit.game2048.Cell cell37 = cell36.clone();
        java.lang.String str38 = cell36.toString();
        cn.edu.gtiit.game2048.Board.Position position41 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int42 = position41.col();
        cn.edu.gtiit.game2048.Cell cell43 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell44 = cell43.clone();
        boolean boolean45 = position41.equals((java.lang.Object) cell44);
        cn.edu.gtiit.game2048.Cell cell46 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str47 = cell46.toString();
        cn.edu.gtiit.game2048.Cell cell48 = cell46.clone();
        boolean boolean49 = cell48.isEmpty();
        boolean boolean50 = cell44.canMergeWith(cell48);
        cn.edu.gtiit.game2048.Cell cell51 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str52 = cell51.toString();
        cn.edu.gtiit.game2048.Cell cell53 = cell51.clone();
        cn.edu.gtiit.game2048.Cell cell54 = cell53.clone();
        cn.edu.gtiit.game2048.Cell cell55 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str56 = cell55.toString();
        cn.edu.gtiit.game2048.Cell cell57 = cell55.clone();
        java.lang.String str58 = cell55.toString();
        boolean boolean59 = cell55.isEmpty();
        cn.edu.gtiit.game2048.Cell cell60 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str61 = cell60.toString();
        java.lang.String str62 = cell60.toString();
        java.lang.String str63 = cell60.toString();
        boolean boolean64 = cell55.canMergeWith(cell60);
        cn.edu.gtiit.game2048.Cell cell65 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str66 = cell65.toString();
        cn.edu.gtiit.game2048.Cell cell67 = cell65.clone();
        java.lang.String str68 = cell67.toString();
        boolean boolean69 = cell55.canMergeWith(cell67);
        boolean boolean70 = cell53.canMergeWith(cell67);
        boolean boolean71 = cell44.canMergeWith(cell67);
        boolean boolean72 = cell36.canMergeWith(cell67);
        boolean boolean73 = cell23.canMergeWith(cell67);
        java.lang.String str74 = cell67.toString();
        java.lang.String str75 = cell67.toString();
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell76 = cell14.mergeWith(cell67);
    }

    @Test
    public void test475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test475");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        boolean boolean11 = board2.moveLeft();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet12 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet12, and board2.", !(board2.equals(positionSet12) && positionSet12.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test476");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(1);
    }

    @Test
    public void test477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test477");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        int int6 = board4.getMaxValue();
        int int7 = board4.getMaxValue();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board4);
        int int9 = board4.getSize();
        // during test generation this statement threw an exception of type java.lang.IndexOutOfBoundsException in error
        cn.edu.gtiit.game2048.Cell cell12 = board4.getCell((int) (short) -1, (int) (byte) 100);
    }

    @Test
    public void test478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test478");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.addRandomTile();
        boolean boolean13 = board9.moveUp();
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        cn.edu.gtiit.game2048.Cell cell17 = cell14.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell14.clone();
        cn.edu.gtiit.game2048.Cell cell19 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        cn.edu.gtiit.game2048.Cell cell26 = cell25.clone();
        boolean boolean27 = cell25.isEmpty();
        boolean boolean28 = cell21.canMergeWith(cell25);
        boolean boolean29 = cell18.canMergeWith(cell25);
        cn.edu.gtiit.game2048.Cell cell30 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str31 = cell30.toString();
        boolean boolean32 = cell25.canMergeWith(cell30);
        cn.edu.gtiit.game2048.Board.Direction direction33 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean34 = cell30.equals((java.lang.Object) direction33);
        boolean boolean35 = board9.move(direction33);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and cell14.", board2.equals(cell14) == cell14.equals(board2));
    }

    @Test
    public void test479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test479");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, 0L);
        boolean boolean3 = board2.isLosingBoard();
        boolean boolean4 = board2.moveUp();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet5 = board2.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet5, and board2.", !(board2.equals(positionSet5) && positionSet5.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test480");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) 2048);
    }

    @Test
    public void test481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test481");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean13 = board2.isWinningBoard();
        java.lang.Class<?> wildcardClass14 = board2.getClass();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, wildcardClass14, and board2.", !(board2.equals(wildcardClass14) && wildcardClass14.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test482");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, 0);
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean12 = position10.equals((java.lang.Object) direction11);
        boolean boolean13 = board2.move(direction11);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and position10.", board2.equals(position10) == position10.equals(board2));
    }

    @Test
    public void test483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test483");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        boolean boolean6 = board3.moveLeft();
        cn.edu.gtiit.game2048.Cell cell9 = board3.getCell(0, (int) ' ');
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell9, and board2.", !(board2.equals(cell9) && cell9.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test484");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', (-1));
        int int3 = position2.row();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) 35);
        boolean boolean7 = position2.equals((java.lang.Object) (short) 100);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board6.", position2.equals(board6) == board6.equals(position2));
    }

    @Test
    public void test485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test485");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (-1L));
        int int3 = board2.getSize();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int9 = board8.getSize();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean11 = board10.moveDown();
        boolean boolean12 = board10.moveDown();
        boolean boolean13 = board10.moveLeft();
        boolean boolean14 = board2.equals((java.lang.Object) board10);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet15 = board10.getEmptyPositions();
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, positionSet15, and board2.", !(board2.equals(positionSet15) && positionSet15.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test486");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell2.canMergeWith(cell6);
        int int9 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        java.lang.String str13 = cell10.toString();
        boolean boolean14 = cell10.isEmpty();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        java.lang.String str17 = cell15.toString();
        java.lang.String str18 = cell15.toString();
        boolean boolean19 = cell10.canMergeWith(cell15);
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Cell cell20 = cell2.mergeWith(cell15);
    }

    @Test
    public void test487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test487");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isLosingBoard();
        int int10 = board2.getMaxValue();
        boolean boolean11 = board2.moveDown();
        boolean boolean12 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board.Position position15 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean17 = position15.equals((java.lang.Object) (byte) 1);
        java.lang.String str18 = position15.toString();
        int int19 = position15.col();
        boolean boolean21 = position15.equals((java.lang.Object) (byte) 100);
        int int22 = position15.col();
        cn.edu.gtiit.game2048.Board.Position position25 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean27 = position25.equals((java.lang.Object) (byte) 1);
        java.lang.String str28 = position25.toString();
        int int29 = position25.col();
        boolean boolean31 = position25.equals((java.lang.Object) (byte) 100);
        boolean boolean32 = position15.equals((java.lang.Object) boolean31);
        // during test generation this statement threw an exception of type java.lang.ClassCastException in error
        boolean boolean33 = board2.equals((java.lang.Object) boolean31);
    }

    @Test
    public void test488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test488");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(35, 2048);
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int6 = position5.col();
        boolean boolean7 = position2.equals((java.lang.Object) int6);
        int int8 = position2.col();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board11);
        boolean boolean13 = board11.moveDown();
        boolean boolean14 = board11.moveDown();
        boolean boolean15 = board11.isFull();
        int int16 = board11.getMaxValue();
        boolean boolean17 = position2.equals((java.lang.Object) board11);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on position2 and board11.", position2.equals(board11) == board11.equals(position2));
    }

    @Test
    public void test489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test489");
        // during test generation this statement threw an exception of type java.lang.IllegalArgumentException in error
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 0, (long) 'a');
    }

    @Test
    public void test490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test490");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveUp();
        cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(35, (int) (byte) 10);
        // Transitivity of equals
        org.junit.Assert.assertTrue("Contract failed: equals-transitive on board2, cell10, and board2.", !(board2.equals(cell10) && cell10.equals(board2)) || board2.equals(board2));
    }

    @Test
    public void test491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test491");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.isWinningBoard();
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board.Position position11 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean13 = position11.equals((java.lang.Object) (byte) 1);
        java.lang.String str14 = position11.toString();
        int int15 = position11.col();
        boolean boolean17 = position11.equals((java.lang.Object) (byte) 100);
        boolean boolean19 = position11.equals((java.lang.Object) 1.0d);
        cn.edu.gtiit.game2048.Cell cell20 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Cell cell22 = cell20.clone();
        cn.edu.gtiit.game2048.Cell cell23 = cell20.clone();
        cn.edu.gtiit.game2048.Cell cell24 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str25 = cell24.toString();
        cn.edu.gtiit.game2048.Cell cell26 = cell24.clone();
        java.lang.String str27 = cell24.toString();
        boolean boolean28 = cell20.canMergeWith(cell24);
        boolean boolean30 = cell20.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell31 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str32 = cell31.toString();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        cn.edu.gtiit.game2048.Cell cell34 = cell33.clone();
        java.lang.String str35 = cell33.toString();
        cn.edu.gtiit.game2048.Board.Position position38 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int39 = position38.col();
        cn.edu.gtiit.game2048.Cell cell40 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell41 = cell40.clone();
        boolean boolean42 = position38.equals((java.lang.Object) cell41);
        cn.edu.gtiit.game2048.Cell cell43 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str44 = cell43.toString();
        cn.edu.gtiit.game2048.Cell cell45 = cell43.clone();
        boolean boolean46 = cell45.isEmpty();
        boolean boolean47 = cell41.canMergeWith(cell45);
        cn.edu.gtiit.game2048.Cell cell48 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str49 = cell48.toString();
        cn.edu.gtiit.game2048.Cell cell50 = cell48.clone();
        cn.edu.gtiit.game2048.Cell cell51 = cell50.clone();
        cn.edu.gtiit.game2048.Cell cell52 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str53 = cell52.toString();
        cn.edu.gtiit.game2048.Cell cell54 = cell52.clone();
        java.lang.String str55 = cell52.toString();
        boolean boolean56 = cell52.isEmpty();
        cn.edu.gtiit.game2048.Cell cell57 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str58 = cell57.toString();
        java.lang.String str59 = cell57.toString();
        java.lang.String str60 = cell57.toString();
        boolean boolean61 = cell52.canMergeWith(cell57);
        cn.edu.gtiit.game2048.Cell cell62 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str63 = cell62.toString();
        cn.edu.gtiit.game2048.Cell cell64 = cell62.clone();
        java.lang.String str65 = cell64.toString();
        boolean boolean66 = cell52.canMergeWith(cell64);
        boolean boolean67 = cell50.canMergeWith(cell64);
        boolean boolean68 = cell41.canMergeWith(cell64);
        boolean boolean69 = cell33.canMergeWith(cell64);
        boolean boolean70 = cell20.canMergeWith(cell64);
        java.lang.String str71 = cell64.toString();
        boolean boolean72 = position11.equals((java.lang.Object) cell64);
        java.lang.String str73 = position11.toString();
        cn.edu.gtiit.game2048.Board.Direction direction74 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean75 = position11.equals((java.lang.Object) direction74);
        boolean boolean76 = board2.move(direction74);
        // This assertion (symmetry of equals) fails
        org.junit.Assert.assertTrue("Contract failed: equals-symmetric on board2 and position11.", board2.equals(position11) == position11.equals(board2));
    }
}

