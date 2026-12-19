package randoopTests;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest0 {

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
            System.out.format("%n%s%n", "RegressionTest0.test001");
        cn.edu.gtiit.game2048.Board.Direction direction0 = cn.edu.gtiit.game2048.Board.Direction.UP;
        org.junit.Assert.assertTrue("'" + direction0 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction0.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test002");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell5 = board2.getCell(100, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 0) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test003");
        int int0 = cn.edu.gtiit.game2048.Board.WINNING_VALUE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 2048 + "'", int0 == 2048);
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test004");
        int int0 = cn.edu.gtiit.game2048.Cell.MAX_VALUE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 1073741824 + "'", int0 == 1073741824);
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test005");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell2 = cell0.mergeWith(cell1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test006");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2048, (long) (short) 10);
        int int3 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test007");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveLeft();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = board2.equals((java.lang.Object) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Character cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Character is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test008");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(100, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 0) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test009");
        int int0 = cn.edu.gtiit.game2048.Board.DEFAULT_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 4 + "'", int0 == 4);
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test010");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) ' ', (int) 'a');
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test011");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 1)" + "'", str3, "(0, 1)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(0, 1)" + "'", str4, "(0, 1)");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 1)" + "'", str5, "(0, 1)");
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test012");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell6 = board2.getCell((int) (short) -1, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test013");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        int int5 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 1)" + "'", str3, "(0, 1)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(0, 1)" + "'", str4, "(0, 1)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test014");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test015");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        int int5 = position2.row();
        int int6 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 1)" + "'", str3, "(0, 1)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(0, 1)" + "'", str4, "(0, 1)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 1 + "'", int6 == 1);
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test016");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getMaxValue();
        boolean boolean4 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test017");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2048, (long) (short) 10);
        boolean boolean3 = board2.isFull();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell6 = board2.getCell((-1), 1073741824);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 1073741824) is out of bounds for a board of size 2048");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test018");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test019");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2048, (long) (short) 10);
        boolean boolean3 = board2.isFull();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test020");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test021");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.isWinningBoard();
        int int5 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test022");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test023");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell2 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean3 = cell1.canMergeWith(cell2);
        int int4 = cell1.getValue();
        boolean boolean5 = cell0.canMergeWith(cell1);
        java.lang.String str6 = cell1.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test024");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        int int5 = position2.row();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean7 = position2.equals((java.lang.Object) direction6);
        int int8 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 1)" + "'", str3, "(0, 1)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(0, 1)" + "'", str4, "(0, 1)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + direction6 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction6.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test025");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveLeft();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board2.getCell(0, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 52) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test026");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(100, 10L);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean4 = board2.equals((java.lang.Object) true);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test027");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test028");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test029");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test030");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        int int3 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean5 = cell0.canMergeWith(cell4);
        java.lang.String str6 = cell4.toString();
        int int7 = cell4.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test031");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        int int3 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell0.canMergeWith(cell5);
        int int8 = cell0.getValue();
        java.lang.String str9 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test032");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1);
        boolean boolean11 = position9.equals((java.lang.Object) 'a');
        java.lang.String str12 = position9.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = board2.equals((java.lang.Object) str12);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.String cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.String is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "(0, 1)" + "'", str12, "(0, 1)");
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test033");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (long) ' ');
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test034");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean7 = board6.moveDown();
        boolean boolean8 = board6.moveRight();
        boolean boolean9 = board6.addRandomTile();
        boolean boolean10 = board6.isFull();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = board2.equals((java.lang.Object) boolean10);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test035");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test036");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test037");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1);
        int int3 = position2.row();
        int int4 = position2.row();
        int int5 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test038");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test039");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test040");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveLeft();
        int int6 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test041");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.hasEmptyCells();
        int int7 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test042");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(0, 1)" + "'", str4, "(0, 1)");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 1)" + "'", str5, "(0, 1)");
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test043");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        int int3 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell0.canMergeWith(cell5);
        int int8 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell0.canMergeWith(cell10);
        java.lang.Class<?> wildcardClass12 = cell10.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test044");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test045");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(1, (-1));
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test046");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test047");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell9 = board2.getCell(0, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test048");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell8 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean10 = cell8.canMergeWith(cell9);
        int int11 = cell8.getValue();
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean14 = cell12.canMergeWith(cell13);
        boolean boolean15 = cell8.canMergeWith(cell13);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) -1, (int) (short) -1, cell8);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, -1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test049");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = board2.equals((java.lang.Object) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Integer cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Integer is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test050");
        cn.edu.gtiit.game2048.Board.Direction direction0 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        java.lang.Class<?> wildcardClass1 = direction0.getClass();
        org.junit.Assert.assertTrue("'" + direction0 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction0.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test051");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getMaxValue();
        boolean boolean4 = board2.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test052");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test053");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test054");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2048, (long) (short) 10);
        boolean boolean3 = board2.isFull();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test055");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        int int6 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test056");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        int int5 = position2.row();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean7 = position2.equals((java.lang.Object) direction6);
        int int8 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 1)" + "'", str3, "(0, 1)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(0, 1)" + "'", str4, "(0, 1)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + direction6 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction6.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test057");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        int int3 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell0.canMergeWith(cell5);
        int int8 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean11 = cell9.canMergeWith(cell10);
        int int12 = cell9.getValue();
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean15 = cell13.canMergeWith(cell14);
        boolean boolean16 = cell9.canMergeWith(cell14);
        int int17 = cell9.getValue();
        boolean boolean18 = cell0.canMergeWith(cell9);
        java.lang.String str19 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test058");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1);
        java.lang.String str3 = position2.toString();
        cn.edu.gtiit.game2048.Board.Position position6 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1);
        java.lang.String str7 = position6.toString();
        java.lang.String str8 = position6.toString();
        int int9 = position6.row();
        cn.edu.gtiit.game2048.Board.Direction direction10 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean11 = position6.equals((java.lang.Object) direction10);
        java.lang.Class<?> wildcardClass12 = position6.getClass();
        boolean boolean13 = position2.equals((java.lang.Object) wildcardClass12);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 1)" + "'", str3, "(0, 1)");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(0, 1)" + "'", str7, "(0, 1)");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(0, 1)" + "'", str8, "(0, 1)");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + direction10 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction10.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(wildcardClass12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test059");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) (short) -1);
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test060");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) -1);
        int int3 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test061");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getScore();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test062");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2048, (long) (short) 10);
        boolean boolean3 = board2.isFull();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test063");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test064");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(52, (int) (short) 0);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test065");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        int int3 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell0.canMergeWith(cell5);
        int int8 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell0.canMergeWith(cell10);
        cn.edu.gtiit.game2048.Cell cell12 = cell0.clone();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test066");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getScore();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = board2.equals((java.lang.Object) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Character cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Character is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test067");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        int int3 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean5 = cell0.canMergeWith(cell4);
        boolean boolean7 = cell4.equals((java.lang.Object) '4');
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test068");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = board2.equals((java.lang.Object) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Short cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Short is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test069");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        int int3 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell0.canMergeWith(cell5);
        int int8 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell0.canMergeWith(cell10);
        cn.edu.gtiit.game2048.Board.Direction direction12 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean13 = cell10.equals((java.lang.Object) direction12);
        boolean boolean14 = cell10.isEmpty();
        boolean boolean15 = cell10.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + direction12 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.DOWN + "'", direction12.equals(cn.edu.gtiit.game2048.Board.Direction.DOWN));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test070");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test071");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean10 = board9.moveDown();
        boolean boolean11 = board9.moveRight();
        boolean boolean12 = board9.moveLeft();
        boolean boolean13 = board9.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = board2.equals((java.lang.Object) boolean13);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test072");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.hasEmptyCells();
        boolean boolean7 = board2.isFull();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        int int14 = cell11.getValue();
        boolean boolean15 = cell10.canMergeWith(cell11);
        boolean boolean16 = cell10.isEmpty();
        java.lang.String str17 = cell10.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 0, 100, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test073");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test074");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        int int6 = cell3.getValue();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean8 = cell3.canMergeWith(cell7);
        java.lang.String str9 = cell7.toString();
        boolean boolean10 = cell0.canMergeWith(cell7);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test075");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell2 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean3 = cell1.canMergeWith(cell2);
        int int4 = cell1.getValue();
        boolean boolean5 = cell0.canMergeWith(cell1);
        java.lang.String str6 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test076");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(100, 10L);
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell6 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean8 = cell6.canMergeWith(cell7);
        int int9 = cell6.getValue();
        boolean boolean10 = cell5.canMergeWith(cell6);
        cn.edu.gtiit.game2048.Cell cell11 = cell6.clone();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) 100, 1073741824, cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 1073741824) is out of bounds for a board of size 100");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test077");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        int int3 = cell0.getValue();
        java.lang.String str4 = cell0.toString();
        java.lang.String str5 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean8 = cell6.canMergeWith(cell7);
        boolean boolean9 = cell0.canMergeWith(cell6);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test078");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2048, (long) (short) 10);
        boolean boolean3 = board2.isWinningBoard();
        int int4 = board2.getSize();
        boolean boolean5 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2048 + "'", int4 == 2048);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test079");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.isLosingBoard();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test080");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        int int2 = cell1.getValue();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test081");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cell0.clone();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test082");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test083");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        int int3 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell0.canMergeWith(cell5);
        java.lang.String str8 = cell0.toString();
        boolean boolean10 = cell0.equals((java.lang.Object) 1.0d);
        cn.edu.gtiit.game2048.Cell cell11 = cell0.clone();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test084");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test085");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        int int5 = position2.row();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean7 = position2.equals((java.lang.Object) direction6);
        boolean boolean9 = position2.equals((java.lang.Object) (-1.0d));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 1)" + "'", str3, "(0, 1)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(0, 1)" + "'", str4, "(0, 1)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + direction6 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction6.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test086");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        int int3 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell0.canMergeWith(cell5);
        int int8 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell0.canMergeWith(cell10);
        boolean boolean12 = cell10.isEmpty();
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean15 = cell13.canMergeWith(cell14);
        int int16 = cell13.getValue();
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell18 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean19 = cell17.canMergeWith(cell18);
        boolean boolean20 = cell13.canMergeWith(cell18);
        int int21 = cell13.getValue();
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell13.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Board.Direction direction25 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean26 = cell23.equals((java.lang.Object) direction25);
        boolean boolean27 = cell23.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell28 = cell10.mergeWith(cell23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + direction25 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.DOWN + "'", direction25.equals(cn.edu.gtiit.game2048.Board.Direction.DOWN));
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test087");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test088");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        int int3 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell0.canMergeWith(cell5);
        int int8 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell0.canMergeWith(cell10);
        boolean boolean13 = cell0.equals((java.lang.Object) 0L);
        java.lang.String str14 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test089");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 1)" + "'", str3, "(0, 1)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test090");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test091");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2048, (long) (short) 10);
        int int3 = board2.getSize();
        boolean boolean4 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2048 + "'", int3 == 2048);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test092");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        int int3 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell0.canMergeWith(cell5);
        java.lang.String str8 = cell0.toString();
        boolean boolean9 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test093");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveRight();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell((int) (byte) 1, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 52) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test094");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.hasEmptyCells();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.moveDown();
        int int9 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test095");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getScore();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test096");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        int int5 = position2.row();
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1);
        java.lang.String str9 = position8.toString();
        java.lang.String str10 = position8.toString();
        int int11 = position8.row();
        boolean boolean12 = position2.equals((java.lang.Object) position8);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 1)" + "'", str3, "(0, 1)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(0, 1)" + "'", str4, "(0, 1)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(0, 1)" + "'", str9, "(0, 1)");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(0, 1)" + "'", str10, "(0, 1)");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test097");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test098");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 1, (long) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test099");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test100");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        int int3 = cell0.getValue();
        boolean boolean4 = cell0.isEmpty();
        int int5 = cell0.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test101");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2048, (long) (short) 10);
        boolean boolean3 = board2.isFull();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        int int7 = cell4.getValue();
        cn.edu.gtiit.game2048.Cell cell8 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean10 = cell8.canMergeWith(cell9);
        boolean boolean11 = cell4.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell12 = cell9.clone();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = board2.equals((java.lang.Object) cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class cn.edu.gtiit.game2048.Cell cannot be cast to class cn.edu.gtiit.game2048.Board (cn.edu.gtiit.game2048.Cell and cn.edu.gtiit.game2048.Board are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
    }
}

