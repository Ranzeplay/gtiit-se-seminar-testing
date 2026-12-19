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
        int int0 = cn.edu.gtiit.game2048.Board.WINNING_VALUE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 2048 + "'", int0 == 2048);
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test003");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test004");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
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
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell6 = board2.getCell((int) (byte) 0, 2048);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 2048) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test007");
        int int0 = cn.edu.gtiit.game2048.Board.DEFAULT_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 4 + "'", int0 == 4);
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test008");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = board2.equals((java.lang.Object) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Short cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Short is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test009");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = cell0.mergeWith(cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test010");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board.Direction direction3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean4 = board2.move(direction3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"cn.edu.gtiit.game2048.Board$Direction.ordinal()\" because \"direction\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test011");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell3 = cell1.clone();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell4 = cell0.mergeWith(cell1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test012");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        boolean boolean6 = cell3.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = cell0.mergeWith(cell3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test013");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2, 100, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test014");
        int int0 = cn.edu.gtiit.game2048.Cell.MAX_VALUE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 1073741824 + "'", int0 == 1073741824);
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test015");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getMaxValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board2.getCell(52, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 10) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test016");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell0.toString();
        java.lang.String str4 = cell0.toString();
        java.lang.Class<?> wildcardClass5 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test017");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test018");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell15 = board9.getCell((int) (short) 0, 1073741824);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 1073741824) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test019");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test020");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test021");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell6 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell7 = cell6.clone();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = board2.equals((java.lang.Object) cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class cn.edu.gtiit.game2048.Cell cannot be cast to class cn.edu.gtiit.game2048.Board (cn.edu.gtiit.game2048.Cell and cn.edu.gtiit.game2048.Board are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test022");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test023");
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
        // The following exception was thrown during execution in test generation
        try {
            board3.setCell(97, (int) (short) 10, cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 10) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(cell19);
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test024");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = cell0.mergeWith(cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test025");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell4.toString();
        boolean boolean8 = cell0.canMergeWith(cell4);
        java.lang.Class<?> wildcardClass9 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test026");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test027");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean10 = board9.hasEmptyCells();
        boolean boolean11 = board9.isFull();
        int int12 = board9.getScore();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = board2.equals((java.lang.Object) int12);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Integer cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Integer is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test028");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test029");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = board12.equals((java.lang.Object) str16);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.String cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.String is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test030");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = board2.equals((java.lang.Object) ".");
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.String cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.String is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test031");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test032");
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
        // The following exception was thrown during execution in test generation
        try {
            board12.setCell((int) '#', (int) (byte) 100, cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test033");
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
        boolean boolean14 = board9.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test034");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell18 = cell0.mergeWith(cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test035");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test036");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean16 = board2.equals((java.lang.Object) boolean15);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test037");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        boolean boolean8 = position2.equals((java.lang.Object) 0);
        java.lang.String str9 = position2.toString();
        java.lang.Class<?> wildcardClass10 = position2.getClass();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(0, 10)" + "'", str9, "(0, 10)");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test038");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        int int6 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test039");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell6 = cell0.mergeWith(cell4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test040");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, 0);
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test041");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        boolean boolean9 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test042");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) '4', (int) 'a', cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 97) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test043");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean10 = position8.equals((java.lang.Object) (byte) 1);
        java.lang.String str11 = position8.toString();
        java.lang.Class<?> wildcardClass12 = position8.getClass();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = board3.equals((java.lang.Object) position8);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(0, 10)" + "'", str11, "(0, 10)");
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test044");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = cell5.mergeWith(cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test045");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell6 = cell0.mergeWith(cell3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test046");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, 0L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test047");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = board2.equals((java.lang.Object) boolean17);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test048");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 1, (long) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test049");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (int) (short) 10);
        int int3 = position2.col();
        java.lang.Class<?> wildcardClass4 = position2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test050");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        int int6 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test051");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = cell0.mergeWith(cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test052");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 0, (long) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test053");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) -1, 2048);
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test054");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 1, (int) (byte) -1, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, -1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test055");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean22 = board12.equals((java.lang.Object) position19);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class cn.edu.gtiit.game2048.Board$Position cannot be cast to class cn.edu.gtiit.game2048.Board (cn.edu.gtiit.game2048.Board$Position and cn.edu.gtiit.game2048.Board are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test056");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = cell8.mergeWith(cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test057");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean10 = board9.moveLeft();
        boolean boolean11 = board2.equals((java.lang.Object) board9);
        boolean boolean12 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test058");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = board2.equals((java.lang.Object) direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class cn.edu.gtiit.game2048.Board$Direction cannot be cast to class cn.edu.gtiit.game2048.Board (cn.edu.gtiit.game2048.Board$Direction and cn.edu.gtiit.game2048.Board are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + direction7 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction7.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test059");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        cn.edu.gtiit.game2048.Cell cell7 = cell6.clone();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = cell0.mergeWith(cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test060");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell2.canMergeWith(cell6);
        java.lang.Class<?> wildcardClass9 = cell6.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test061");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 1, (long) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test062");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        int int12 = board2.getMaxValue();
        boolean boolean13 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test063");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board5.isLosingBoard();
        boolean boolean7 = board5.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test064");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, (long) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test065");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean1 = cell0.isEmpty();
        java.lang.Class<?> wildcardClass2 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test066");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell20 = board12.getCell((int) (short) 1, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 52) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test067");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) -1, (long) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test068");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int9 = position8.row();
        java.lang.String str10 = position8.toString();
        java.lang.String str11 = position8.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = board2.equals((java.lang.Object) position8);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class cn.edu.gtiit.game2048.Board$Position cannot be cast to class cn.edu.gtiit.game2048.Board (cn.edu.gtiit.game2048.Board$Position and cn.edu.gtiit.game2048.Board are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 97)" + "'", str10, "(35, 97)");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(35, 97)" + "'", str11, "(35, 97)");
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test069");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell4.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = cell0.mergeWith(cell4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test070");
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
        java.lang.String str20 = position2.toString();
        int int21 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "(0, 10)" + "'", str15, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 10 + "'", int16 == 10);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "(0, 10)" + "'", str20, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 10 + "'", int21 == 10);
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test071");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = board2.equals((java.lang.Object) true);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test072");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2048, 0, cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 0) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test073");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell8 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(97, (int) (short) 100, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test074");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 1, (long) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test075");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        boolean boolean6 = board3.moveLeft();
        boolean boolean7 = board3.moveDown();
        boolean boolean8 = board3.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test076");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell12 = cell0.mergeWith(cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test077");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) (byte) 1);
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = cell0.mergeWith(cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test078");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) 1073741824);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test079");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell16 = board9.getCell(52, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test080");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        int int5 = board2.getScore();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test081");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell15 = cell4.mergeWith(cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test082");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int3 = position2.row();
        java.lang.String str4 = position2.toString();
        java.lang.String str5 = position2.toString();
        java.lang.Class<?> wildcardClass6 = position2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 97)" + "'", str4, "(35, 97)");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(35, 97)" + "'", str5, "(35, 97)");
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test083");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell16 = cell8.mergeWith(cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test084");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) 'a', 100, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test085");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean7 = position5.equals((java.lang.Object) (byte) 1);
        java.lang.String str8 = position5.toString();
        int int9 = position5.col();
        boolean boolean11 = position5.equals((java.lang.Object) (byte) 100);
        int int12 = position5.col();
        java.lang.String str13 = position5.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = board2.equals((java.lang.Object) position5);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(0, 10)" + "'", str8, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "(0, 10)" + "'", str13, "(0, 10)");
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test086");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(2048);
        cn.edu.gtiit.game2048.Cell cell2 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        java.lang.String str4 = cell2.toString();
        java.lang.String str5 = cell2.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell6 = cell1.mergeWith(cell2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test087");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell9 = board3.getCell(2048, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test088");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = cell0.mergeWith(cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test089");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(52, 1, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test090");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = board2.equals((java.lang.Object) cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test091");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell14 = cell0.mergeWith(cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test092");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = board2.getCell((int) ' ', 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 52) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test093");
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
        // The following exception was thrown during execution in test generation
        try {
            board9.setCell(97, 0, cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 0) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test094");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test095");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean19 = board9.equals((java.lang.Object) int18);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 4 + "'", int18 == 4);
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test096");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 97);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test097");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) 35);
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test098");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int3 = position2.col();
        int int4 = position2.row();
        java.lang.Class<?> wildcardClass5 = position2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test099");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.isFull();
        boolean boolean10 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test100");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean29 = board18.equals((java.lang.Object) cell24);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test101");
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
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (int) (short) 10);
        boolean boolean13 = cell6.equals((java.lang.Object) (short) 10);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test102");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test103");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.hasEmptyCells();
        boolean boolean7 = board3.hasEmptyCells();
        boolean boolean8 = board3.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test104");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell17 = cell3.mergeWith(cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test105");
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
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test106");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        int int7 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 10)" + "'", str3, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test107");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) -1, 0L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test108");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.hasEmptyCells();
        int int7 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test109");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell21 = cell2.mergeWith(cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test110");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 0, (long) 1073741824);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test111");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test112");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test113");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.hasEmptyCells();
        boolean boolean7 = board3.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test114");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.row();
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int10 = position9.row();
        int int11 = position9.row();
        boolean boolean12 = position2.equals((java.lang.Object) position9);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test115");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        boolean boolean8 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test116");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (long) (byte) 0);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean6 = board5.moveLeft();
        int int7 = board5.getScore();
        boolean boolean8 = board5.moveRight();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = board2.equals((java.lang.Object) boolean8);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test117");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test118");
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
        boolean boolean14 = board9.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test119");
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
        int int19 = board12.getSize();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 52 + "'", int19 == 52);
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test120");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.isFull();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board2.getCell((int) ' ', (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, -1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test121");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell15 = cell10.mergeWith(cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test122");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean29 = board12.equals((java.lang.Object) boolean28);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test123");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell12 = cell4.mergeWith(cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test124");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell17 = board9.getCell((int) (byte) 100, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, -1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test125");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell10 = cell9.clone();
        int int11 = cell9.getValue();
        boolean boolean12 = cell9.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) -1, (int) (short) 0, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 0) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test126");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) '#', (-1), cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, -1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10 + "'", int14 == 10);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test127");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 1, 2048, cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 2048) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test128");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 0, (long) 1073741824);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test129");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean40 = board2.equals((java.lang.Object) cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
    }

    @Test
    public void test130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test130");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) -1, 97, cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 97) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test131");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell12 = cell0.mergeWith(cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test132");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell4.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = cell0.mergeWith(cell4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
    }

    @Test
    public void test133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test133");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, (long) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test134");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.isFull();
        boolean boolean11 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test135");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell19 = cell2.mergeWith(cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test136");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test137");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.hasEmptyCells();
        boolean boolean7 = board3.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test138");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell2.isEmpty();
        java.lang.String str4 = cell2.toString();
        boolean boolean5 = cell2.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test139");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell23 = cell5.mergeWith(cell8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test140");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = cell2.mergeWith(cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
    }

    @Test
    public void test141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test141");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        int int8 = board7.getSize();
        int int9 = board7.getMaxValue();
        boolean boolean10 = board7.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test142");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.row();
        int int7 = position2.col();
        int int8 = position2.row();
        int int9 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test143");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        int int10 = board8.getScore();
        boolean boolean11 = board2.equals((java.lang.Object) board8);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell14 = board2.getCell(10, 2048);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 2048) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test144");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
    }

    @Test
    public void test145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test145");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.addRandomTile();
        int int9 = board2.getSize();
        boolean boolean10 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test146");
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
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test147");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 97);
        boolean boolean3 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test148");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test149");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        boolean boolean4 = cell2.isEmpty();
        int int5 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell6 = null;
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = cell2.mergeWith(cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test150");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = board2.equals((java.lang.Object) position12);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test151");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', (-1));
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(52, -1)" + "'", str3, "(52, -1)");
    }

    @Test
    public void test152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test152");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test153");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 10)" + "'", str3, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test154");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 97);
        boolean boolean3 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = board2.equals((java.lang.Object) 1.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test155");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test156");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test157");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell23 = board12.getCell((int) '4', 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 35) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test158");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test159");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, (long) ' ');
        boolean boolean3 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test160");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        int int3 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell4 = cell2.clone();
        java.lang.String str5 = cell4.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
    }

    @Test
    public void test161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test161");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test162");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        int int5 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
    }

    @Test
    public void test163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test163");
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
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 4 + "'", int16 == 4);
    }

    @Test
    public void test164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test164");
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
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10 + "'", int14 == 10);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10 + "'", int15 == 10);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test165");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell4.toString();
        boolean boolean8 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        java.lang.String str11 = cell9.toString();
        java.lang.String str12 = cell9.toString();
        boolean boolean13 = cell4.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        java.lang.String str17 = cell16.toString();
        boolean boolean18 = cell4.canMergeWith(cell16);
        boolean boolean19 = cell2.canMergeWith(cell16);
        java.lang.String str20 = cell2.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
    }

    @Test
    public void test166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test166");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        int int3 = position2.row();
        java.lang.String str4 = position2.toString();
        int int5 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(52, 0)" + "'", str4, "(52, 0)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test167");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 1, 52, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 52) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
    }

    @Test
    public void test168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test168");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test169");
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
        // The following exception was thrown during execution in test generation
        try {
            board12.setCell((int) (short) -1, (-1), cell28);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, -1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell33);
    }

    @Test
    public void test170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test170");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell19 = cell2.mergeWith(cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test171");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', (-1));
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test172");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test173");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, (int) (byte) 10);
    }

    @Test
    public void test174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test174");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(52, 1, cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test175");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        java.lang.String str4 = cell0.toString();
        boolean boolean5 = cell0.isEmpty();
        int int6 = cell0.getValue();
        java.lang.String str7 = cell0.toString();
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
        boolean boolean23 = cell0.canMergeWith(cell8);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test176");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.isWinningBoard();
        boolean boolean7 = board3.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test177");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test178");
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
        boolean boolean15 = board13.moveRight();
        boolean boolean16 = board13.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test179");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        boolean boolean6 = board4.moveDown();
        boolean boolean7 = board4.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test180");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = board13.equals((java.lang.Object) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 52 + "'", int14 == 52);
    }

    @Test
    public void test181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test181");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        int int6 = board5.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test182");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test183");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        boolean boolean6 = board3.moveLeft();
        int int7 = board3.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test184");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test185");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        java.lang.String str4 = cell0.toString();
        boolean boolean5 = cell0.isEmpty();
        java.lang.String str6 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
    }

    @Test
    public void test186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test186");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = board3.getCell((int) (short) 100, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 10) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test187");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        int int3 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        java.lang.String str6 = cell4.toString();
        java.lang.String str7 = cell4.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = cell2.mergeWith(cell4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
    }

    @Test
    public void test188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test188");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean10 = board9.moveLeft();
        boolean boolean11 = board2.equals((java.lang.Object) board9);
        int int12 = board9.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 100 + "'", int12 == 100);
    }

    @Test
    public void test189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test189");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (long) (byte) 0);
        boolean boolean3 = board2.isFull();
        boolean boolean4 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test190");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) 35);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = board3.equals((java.lang.Object) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test191");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.isWinningBoard();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell6 = board2.getCell((int) '#', 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 52) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test192");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        java.lang.Object obj8 = null;
        boolean boolean9 = board2.equals(obj8);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test193");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test194");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isLosingBoard();
        int int7 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test195");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell53 = cell10.mergeWith(cell47);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 10 + "'", int22 == 10);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
    }

    @Test
    public void test196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test196");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, 1073741824);
        int int3 = position2.row();
        int int4 = position2.col();
        int int5 = position2.col();
        int int6 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1073741824 + "'", int4 == 1073741824);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1073741824 + "'", int5 == 1073741824);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 1073741824 + "'", int6 == 1073741824);
    }

    @Test
    public void test197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test197");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        int int7 = board2.getSize();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test198");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = cell0.mergeWith(cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test199");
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
        // The following exception was thrown during execution in test generation
        try {
            board9.setCell((int) (short) -1, 2048, cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 2048) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test200");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.row();
        int int7 = position2.col();
        int int8 = position2.row();
        int int9 = position2.col();
        java.lang.String str10 = position2.toString();
        java.lang.String str11 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(0, 10)" + "'", str10, "(0, 10)");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(0, 10)" + "'", str11, "(0, 10)");
    }

    @Test
    public void test201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test201");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell8 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell10 = cell8.clone();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) '4', (int) (byte) 100, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertNotNull(cell10);
    }

    @Test
    public void test202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test202");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 97);
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
    }

    @Test
    public void test203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test203");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) -1, (long) 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test204");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test205");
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
        boolean boolean15 = board13.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test206");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = cell0.mergeWith(cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
    }

    @Test
    public void test207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test207");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test208");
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
        java.lang.String str13 = cell12.toString();
        boolean boolean14 = cell0.canMergeWith(cell12);
        int int15 = cell0.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test209");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test210");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.row();
        int int7 = position2.col();
        java.lang.String str8 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(0, 10)" + "'", str8, "(0, 10)");
    }

    @Test
    public void test211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test211");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.isLosingBoard();
        int int10 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
    }

    @Test
    public void test212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test212");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) -1);
    }

    @Test
    public void test213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test213");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cell0.clone();
        int int2 = cell0.getValue();
        boolean boolean3 = cell0.isEmpty();
        boolean boolean4 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test214");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test215");
        cn.edu.gtiit.game2048.Board board0 = null;
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board1 = new cn.edu.gtiit.game2048.Board(board0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read field \"size\" because \"other\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test216");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        boolean boolean4 = cell2.isEmpty();
        int int5 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell6 = cell2.clone();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(cell6);
    }

    @Test
    public void test217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test217");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.moveDown();
        int int8 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
    }

    @Test
    public void test218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test218");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell8 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        int int10 = cell9.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) -1, (int) (short) 10, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 10) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test219");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        int int7 = position2.row();
        int int8 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test220");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 0, (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test221");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int3 = position2.col();
        cn.edu.gtiit.game2048.Board.Position position6 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int7 = position6.col();
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int11 = position10.col();
        boolean boolean12 = position6.equals((java.lang.Object) int11);
        int int13 = position6.row();
        boolean boolean14 = position2.equals((java.lang.Object) int13);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 97 + "'", int7 == 97);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 35 + "'", int13 == 35);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test222");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        java.lang.String str4 = cell0.toString();
        boolean boolean5 = cell0.isEmpty();
        java.lang.Class<?> wildcardClass6 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test223");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test224");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = cell0.mergeWith(cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
    }

    @Test
    public void test225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test225");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        boolean boolean6 = board3.moveLeft();
        boolean boolean7 = board3.moveRight();
        cn.edu.gtiit.game2048.Board.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = board3.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"cn.edu.gtiit.game2048.Board$Direction.ordinal()\" because \"direction\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test226");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        boolean boolean8 = position2.equals((java.lang.Object) 0);
        java.lang.String str9 = position2.toString();
        int int10 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(0, 10)" + "'", str9, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
    }

    @Test
    public void test227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test227");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell9 = board2.getCell(2048, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 0) is out of bounds for a board of size 100");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test228");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test229");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell16 = cell6.mergeWith(cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test230");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell20 = cell2.mergeWith(cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test231");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test232");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        boolean boolean9 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test233");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test234");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = cell0.mergeWith(cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
    }

    @Test
    public void test235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test235");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test236");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean22 = board13.equals((java.lang.Object) cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test237");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        java.lang.String str4 = cell2.toString();
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int8 = position7.col();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell10 = cell9.clone();
        boolean boolean11 = position7.equals((java.lang.Object) cell10);
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        boolean boolean15 = cell14.isEmpty();
        boolean boolean16 = cell10.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell19 = cell17.clone();
        cn.edu.gtiit.game2048.Cell cell20 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell21 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Cell cell23 = cell21.clone();
        java.lang.String str24 = cell21.toString();
        boolean boolean25 = cell21.isEmpty();
        cn.edu.gtiit.game2048.Cell cell26 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str27 = cell26.toString();
        java.lang.String str28 = cell26.toString();
        java.lang.String str29 = cell26.toString();
        boolean boolean30 = cell21.canMergeWith(cell26);
        cn.edu.gtiit.game2048.Cell cell31 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str32 = cell31.toString();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        java.lang.String str34 = cell33.toString();
        boolean boolean35 = cell21.canMergeWith(cell33);
        boolean boolean36 = cell19.canMergeWith(cell33);
        boolean boolean37 = cell10.canMergeWith(cell33);
        boolean boolean38 = cell2.canMergeWith(cell33);
        cn.edu.gtiit.game2048.Cell cell39 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str40 = cell39.toString();
        cn.edu.gtiit.game2048.Cell cell41 = cell39.clone();
        cn.edu.gtiit.game2048.Cell cell42 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str43 = cell42.toString();
        cn.edu.gtiit.game2048.Cell cell44 = cell42.clone();
        boolean boolean45 = cell44.isEmpty();
        boolean boolean46 = cell39.canMergeWith(cell44);
        boolean boolean47 = cell33.equals((java.lang.Object) cell44);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
    }

    @Test
    public void test238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test238");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        boolean boolean4 = position2.equals((java.lang.Object) (short) 0);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int8 = position7.col();
        int int9 = position7.row();
        boolean boolean10 = position2.equals((java.lang.Object) position7);
        int int11 = position7.col();
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cell14.clone();
        boolean boolean16 = position7.equals((java.lang.Object) cell14);
        boolean boolean17 = cell14.isEmpty();
        java.lang.Class<?> wildcardClass18 = cell14.getClass();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardClass18);
    }

    @Test
    public void test239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test239");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean3 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test240");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', (-1));
        int int3 = position2.row();
        int int4 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test241");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(52, (long) (byte) 10);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
    }

    @Test
    public void test242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test242");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test243");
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
        boolean boolean19 = board12.isFull();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test244");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int6 = position5.col();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell8 = cell7.clone();
        boolean boolean9 = position5.equals((java.lang.Object) cell8);
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        boolean boolean13 = cell12.isEmpty();
        boolean boolean14 = cell8.canMergeWith(cell12);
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
        boolean boolean35 = cell8.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell36 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str37 = cell36.toString();
        cn.edu.gtiit.game2048.Cell cell38 = cell36.clone();
        boolean boolean39 = cell38.isEmpty();
        java.lang.String str40 = cell38.toString();
        boolean boolean41 = cell8.canMergeWith(cell38);
        boolean boolean42 = cell2.equals((java.lang.Object) boolean41);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
    }

    @Test
    public void test245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test245");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        int int3 = position2.row();
        int int4 = position2.col();
        int int5 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test246");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell4.toString();
        boolean boolean8 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        java.lang.String str11 = cell9.toString();
        java.lang.String str12 = cell9.toString();
        boolean boolean13 = cell4.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        java.lang.String str17 = cell16.toString();
        boolean boolean18 = cell4.canMergeWith(cell16);
        boolean boolean19 = cell2.canMergeWith(cell16);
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
        boolean boolean72 = cell16.canMergeWith(cell64);
        cn.edu.gtiit.game2048.Cell cell73 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str74 = cell73.toString();
        cn.edu.gtiit.game2048.Cell cell75 = cell73.clone();
        java.lang.String str76 = cell73.toString();
        java.lang.String str77 = cell73.toString();
        boolean boolean78 = cell16.canMergeWith(cell73);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 10 + "'", int39 == 10);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "." + "'", str49, ".");
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertNotNull(cell54);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "." + "'", str55, ".");
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(cell57);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "." + "'", str58, ".");
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "." + "'", str59, ".");
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "." + "'", str60, ".");
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertNotNull(cell62);
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "." + "'", str63, ".");
        org.junit.Assert.assertNotNull(cell64);
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "." + "'", str65, ".");
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "." + "'", str71, ".");
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertNotNull(cell73);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "." + "'", str74, ".");
        org.junit.Assert.assertNotNull(cell75);
        org.junit.Assert.assertEquals("'" + str76 + "' != '" + "." + "'", str76, ".");
        org.junit.Assert.assertEquals("'" + str77 + "' != '" + "." + "'", str77, ".");
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
    }

    @Test
    public void test247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test247");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell2.canMergeWith(cell6);
        java.lang.String str9 = cell6.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
    }

    @Test
    public void test248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test248");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(35, 2048);
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int6 = position5.col();
        boolean boolean7 = position2.equals((java.lang.Object) int6);
        java.lang.String str8 = position2.toString();
        int int9 = position2.row();
        int int10 = position2.row();
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 97 + "'", int6 == 97);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(35, 2048)" + "'", str8, "(35, 2048)");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
    }

    @Test
    public void test249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test249");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, (int) (short) 0);
        int int3 = position2.row();
        java.lang.Class<?> wildcardClass4 = position2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test250");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.Object obj4 = null;
        boolean boolean5 = cell0.equals(obj4);
        cn.edu.gtiit.game2048.Cell cell6 = cell0.clone();
        boolean boolean7 = cell0.isEmpty();
        int int8 = cell0.getValue();
        java.lang.String str9 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
    }

    @Test
    public void test251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test251");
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
        int int14 = board2.getSize();
        boolean boolean15 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 52 + "'", int14 == 52);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test252");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(10, 1073741824);
        int int3 = position2.col();
        int int4 = position2.row();
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1073741824 + "'", int3 == 1073741824);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(10, 1073741824)" + "'", str5, "(10, 1073741824)");
    }

    @Test
    public void test253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test253");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = board2.equals((java.lang.Object) boolean17);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test254");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test255");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(1073741824);
        boolean boolean2 = cell1.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test256");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 10, (-1));
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test257");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        boolean boolean6 = cell5.isEmpty();
        boolean boolean7 = cell0.canMergeWith(cell5);
        java.lang.String str8 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell5.clone();
        java.lang.String str10 = cell5.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
    }

    @Test
    public void test258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test258");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board7);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test259");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test260");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        int int7 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
    }

    @Test
    public void test261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test261");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(10, 1073741824);
        java.lang.Class<?> wildcardClass3 = position2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test262");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test263");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.moveLeft();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell15 = board9.getCell((int) (byte) 0, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test264");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.addRandomTile();
        int int9 = board2.getSize();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Direction direction11 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = board2.move(direction11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"cn.edu.gtiit.game2048.Board$Direction.ordinal()\" because \"direction\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
    }

    @Test
    public void test265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test265");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, 0);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        java.lang.String str5 = position2.toString();
        java.lang.String str6 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(100, 0)" + "'", str3, "(100, 0)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(100, 0)" + "'", str4, "(100, 0)");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(100, 0)" + "'", str5, "(100, 0)");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(100, 0)" + "'", str6, "(100, 0)");
    }

    @Test
    public void test266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test266");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test267");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 1, 97);
    }

    @Test
    public void test268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test268");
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
        boolean boolean26 = board21.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
    }

    @Test
    public void test269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test269");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.isLosingBoard();
        boolean boolean7 = board3.moveUp();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test270");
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
        boolean boolean32 = board23.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 4 + "'", int20 == 4);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test271");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        int int6 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
    }

    @Test
    public void test272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test272");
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
        int int12 = cell9.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test273");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.isLosingBoard();
        boolean boolean7 = board3.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test274");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean16 = board2.equals((java.lang.Object) boolean15);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test275");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.hasEmptyCells();
        boolean boolean7 = board2.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(100, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test276");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
    }

    @Test
    public void test277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test277");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test278");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        int int6 = board2.getSize();
        int int7 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test279");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell51 = cell21.mergeWith(cell47);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 0 + "'", int41 == 0);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
    }

    @Test
    public void test280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test280");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test281");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell58 = cell5.mergeWith(cell51);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 10 + "'", int37 == 10);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertNotNull(cell54);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
    }

    @Test
    public void test282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test282");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', 0);
    }

    @Test
    public void test283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test283");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell18 = cell1.mergeWith(cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(0, 10)" + "'", str7, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test284");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test285");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test286");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.hasEmptyCells();
        boolean boolean7 = board2.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell((int) 'a', (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 97) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test287");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) -1, (int) (short) 10, cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 10) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test288");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.isLosingBoard();
        int int8 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
    }

    @Test
    public void test289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test289");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 35");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test290");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test291");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        boolean boolean4 = cell0.isEmpty();
        int int5 = cell0.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test292");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.addRandomTile();
        int int9 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
    }

    @Test
    public void test293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test293");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        boolean boolean6 = cell5.isEmpty();
        boolean boolean7 = cell0.canMergeWith(cell5);
        java.lang.String str8 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell5.clone();
        java.lang.Class<?> wildcardClass10 = cell5.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test294");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell22 = cell2.mergeWith(cell21);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(cell21);
    }

    @Test
    public void test295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test295");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        int int6 = board5.getMaxValue();
        boolean boolean7 = board5.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test296");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell15 = cell2.mergeWith(cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test297");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        int int6 = board5.getMaxValue();
        boolean boolean7 = board5.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test298");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 1, (long) 1073741824);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test299");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean11 = board10.moveLeft();
        boolean boolean12 = board2.equals((java.lang.Object) board10);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test300");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board8.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test301");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test302");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) -1, (long) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test303");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        int int8 = board2.getMaxValue();
        int int9 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test304");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isLosingBoard();
        int int8 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
    }

    @Test
    public void test305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test305");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isFull();
        boolean boolean11 = board9.isWinningBoard();
        int int12 = board9.getScore();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test306");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        boolean boolean8 = position2.equals((java.lang.Object) 0);
        java.lang.String str9 = position2.toString();
        int int10 = position2.row();
        int int11 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(0, 10)" + "'", str9, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test307");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell35 = cell0.mergeWith(cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
    }

    @Test
    public void test308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test308");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, 0L);
        boolean boolean3 = board2.isLosingBoard();
        boolean boolean4 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test309");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isLosingBoard();
        int int7 = board2.getSize();
        boolean boolean8 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test310");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, (long) (byte) 1);
    }

    @Test
    public void test311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test311");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean3 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test312");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        boolean boolean11 = board2.moveLeft();
        boolean boolean12 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test313");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 'a');
    }

    @Test
    public void test314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test314");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        int int12 = board2.getMaxValue();
        boolean boolean13 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test315");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        boolean boolean6 = cell5.isEmpty();
        boolean boolean7 = cell0.canMergeWith(cell5);
        java.lang.String str8 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell11 = cell10.clone();
        int int12 = cell11.getValue();
        boolean boolean13 = cell5.canMergeWith(cell11);
        int int14 = cell5.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test316");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        int int3 = position2.col();
        int int4 = position2.col();
        int int5 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test317");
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
        java.lang.String str12 = cell10.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
    }

    @Test
    public void test318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test318");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        int int9 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
    }

    @Test
    public void test319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test319");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test320");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        boolean boolean6 = board3.moveLeft();
        boolean boolean7 = board3.moveLeft();
        boolean boolean8 = board3.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test321");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell43 = cell14.mergeWith(cell32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
    }

    @Test
    public void test322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test322");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        java.lang.String str4 = cell0.toString();
        java.lang.String str5 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
    }

    @Test
    public void test323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test323");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell28 = cell15.mergeWith(cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
    }

    @Test
    public void test324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test324");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(4, 52, cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (4, 52) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
    }

    @Test
    public void test325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test325");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, 52);
    }

    @Test
    public void test326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test326");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isLosingBoard();
        int int9 = board2.getSize();
        int int10 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test327");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell16 = board9.getCell((int) 'a', (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 100) is out of bounds for a board of size 100");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test328");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell(0, 1073741824);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 1073741824) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test329");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        boolean boolean3 = board2.isLosingBoard();
        boolean boolean4 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell((int) ' ');
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(52, (int) (byte) 1, cell8);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 1) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test330");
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
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test331");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell16 = cell0.mergeWith(cell8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test332");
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
        boolean boolean17 = board12.moveDown();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test333");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getScore();
        boolean boolean12 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test334");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) 'a', (-1), cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, -1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
    }

    @Test
    public void test335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test335");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 52");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test336");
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
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test337");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        boolean boolean11 = board2.isFull();
        boolean boolean12 = board2.isFull();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell15 = board2.getCell((int) (byte) -1, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 32) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test338");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 1)" + "'", str3, "(0, 1)");
    }

    @Test
    public void test339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test339");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        int int8 = board7.getSize();
        boolean boolean9 = board7.moveUp();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test340");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        java.lang.String str5 = position2.toString();
        int int6 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 10)" + "'", str3, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test341");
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
        // The following exception was thrown during execution in test generation
        try {
            board12.setCell((int) (short) 100, 52, cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 52) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertNotNull(cell17);
    }

    @Test
    public void test342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test342");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(35, 2048);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 2048)" + "'", str3, "(35, 2048)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 2048)" + "'", str4, "(35, 2048)");
    }

    @Test
    public void test343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test343");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test344");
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
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test345");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        int int3 = cell2.getValue();
        java.lang.String str4 = cell2.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell2.clone();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
    }

    @Test
    public void test346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test346");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, (int) (byte) 10);
    }

    @Test
    public void test347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test347");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test348");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        boolean boolean3 = board2.isLosingBoard();
        boolean boolean4 = board2.isLosingBoard();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test349");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        java.lang.String str4 = cell2.toString();
        boolean boolean6 = cell2.equals((java.lang.Object) 10L);
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        cn.edu.gtiit.game2048.Cell cell10 = cell7.clone();
        cn.edu.gtiit.game2048.Cell cell11 = cell10.clone();
        cn.edu.gtiit.game2048.Cell cell12 = cell11.clone();
        boolean boolean13 = cell2.canMergeWith(cell12);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test350");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        boolean boolean6 = cell5.isEmpty();
        boolean boolean7 = cell0.canMergeWith(cell5);
        java.lang.String str8 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
    }

    @Test
    public void test351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test351");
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
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "(0, 10)" + "'", str15, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 10 + "'", int16 == 10);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "(0, 10)" + "'", str25, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 10 + "'", int26 == 10);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 10 + "'", int30 == 10);
    }

    @Test
    public void test352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test352");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) 'a', (int) 'a', cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 97) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell16);
    }

    @Test
    public void test353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test353");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.addRandomTile();
        int int9 = board2.getSize();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean11 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test354");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell6 = cell5.clone();
        java.lang.String str7 = cell5.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = board2.equals((java.lang.Object) cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
    }

    @Test
    public void test355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test355");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        boolean boolean6 = cell5.isEmpty();
        boolean boolean7 = cell0.canMergeWith(cell5);
        cn.edu.gtiit.game2048.Cell cell8 = cell5.clone();
        boolean boolean10 = cell5.equals((java.lang.Object) ' ');
        int int11 = cell5.getValue();
        boolean boolean12 = cell5.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test356");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = board9.equals((java.lang.Object) "(10, 1073741824)");
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test357");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test358");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.hasEmptyCells();
        boolean boolean6 = board3.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test359");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test360");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell22 = cell14.mergeWith(cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1073741824 + "'", int3 == 1073741824);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test361");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        int int6 = board2.getSize();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board9);
        boolean boolean11 = board9.moveRight();
        boolean boolean12 = board9.moveDown();
        int int13 = board9.getMaxValue();
        int int14 = board9.getSize();
        boolean boolean15 = board2.equals((java.lang.Object) board9);
        boolean boolean16 = board9.moveLeft();
        boolean boolean17 = board9.moveUp();
        boolean boolean18 = board9.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 52 + "'", int14 == 52);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test362");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.isWinningBoard();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int11 = position10.col();
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell13 = cell12.clone();
        boolean boolean14 = position10.equals((java.lang.Object) cell13);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 0, (int) (short) 100, cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52 + "'", int4 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test363");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.isLosingBoard();
        int int6 = board2.getSize();
        boolean boolean7 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test364");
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
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
    }

    @Test
    public void test365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test365");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test366");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell4 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        java.lang.String str8 = cell5.toString();
        java.lang.String str9 = cell5.toString();
        int int10 = cell5.getValue();
        boolean boolean11 = cell4.canMergeWith(cell5);
        boolean boolean12 = position2.equals((java.lang.Object) boolean11);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test367");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) '#', 52, cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 52) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
    }

    @Test
    public void test368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test368");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        boolean boolean6 = board3.moveLeft();
        boolean boolean7 = board3.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test369");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        int int7 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
    }

    @Test
    public void test370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test370");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test371");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveUp();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (byte) -1, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test372");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, (int) ' ');
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 32)" + "'", str3, "(0, 32)");
    }

    @Test
    public void test373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test373");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test374");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board2.isLosingBoard();
        int int10 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
    }

    @Test
    public void test375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test375");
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
        boolean boolean15 = board13.moveRight();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board(board13);
        int int17 = board13.getMaxValue();
        boolean boolean18 = board13.isWinningBoard();
        int int19 = board13.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 4 + "'", int19 == 4);
    }

    @Test
    public void test376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test376");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int3 = position2.col();
        int int4 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
    }

    @Test
    public void test377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test377");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 97)" + "'", str3, "(35, 97)");
    }

    @Test
    public void test378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test378");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.moveLeft();
        boolean boolean13 = board9.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test379");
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
        boolean boolean14 = board2.moveDown();
        boolean boolean15 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test380");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isLosingBoard();
        int int10 = board2.getMaxValue();
        int int11 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test381");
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
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board(board12);
        boolean boolean20 = board12.moveUp();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test382");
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
        boolean boolean19 = board12.isLosingBoard();
        boolean boolean20 = board12.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test383");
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
        boolean boolean18 = board12.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test384");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, (int) (short) 0);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 0)" + "'", str3, "(0, 0)");
    }

    @Test
    public void test385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test385");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        int int3 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell4 = cell2.clone();
        boolean boolean5 = cell4.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test386");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1);
    }

    @Test
    public void test387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test387");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell34 = board9.getCell((int) 'a', 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 0) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 4 + "'", int20 == 4);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test388");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.Object obj4 = null;
        boolean boolean5 = cell0.equals(obj4);
        cn.edu.gtiit.game2048.Cell cell6 = cell0.clone();
        boolean boolean7 = cell0.isEmpty();
        java.lang.String str8 = cell0.toString();
        int int9 = cell0.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test389");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        boolean boolean9 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test390");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test391");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 100);
        boolean boolean3 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test392");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int3 = position2.col();
        int int4 = position2.row();
        int int5 = position2.col();
        int int6 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
    }

    @Test
    public void test393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test393");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board10.getCell(1073741824, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, 0) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test394");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean19 = board2.equals((java.lang.Object) boolean18);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 52 + "'", int14 == 52);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test395");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, (int) (short) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(100, 0)" + "'", str3, "(100, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test396");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) -1, (long) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test397");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) (byte) -1);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(1073741824, -1)" + "'", str3, "(1073741824, -1)");
    }

    @Test
    public void test398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test398");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        int int12 = board2.getSize();
        boolean boolean13 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 52 + "'", int12 == 52);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test399");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        boolean boolean8 = position2.equals((java.lang.Object) (byte) 100);
        boolean boolean10 = position2.equals((java.lang.Object) 1.0d);
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        cn.edu.gtiit.game2048.Cell cell14 = cell11.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        java.lang.String str18 = cell15.toString();
        boolean boolean19 = cell11.canMergeWith(cell15);
        boolean boolean21 = cell11.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell22 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str23 = cell22.toString();
        cn.edu.gtiit.game2048.Cell cell24 = cell22.clone();
        cn.edu.gtiit.game2048.Cell cell25 = cell24.clone();
        java.lang.String str26 = cell24.toString();
        cn.edu.gtiit.game2048.Board.Position position29 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int30 = position29.col();
        cn.edu.gtiit.game2048.Cell cell31 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell32 = cell31.clone();
        boolean boolean33 = position29.equals((java.lang.Object) cell32);
        cn.edu.gtiit.game2048.Cell cell34 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str35 = cell34.toString();
        cn.edu.gtiit.game2048.Cell cell36 = cell34.clone();
        boolean boolean37 = cell36.isEmpty();
        boolean boolean38 = cell32.canMergeWith(cell36);
        cn.edu.gtiit.game2048.Cell cell39 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str40 = cell39.toString();
        cn.edu.gtiit.game2048.Cell cell41 = cell39.clone();
        cn.edu.gtiit.game2048.Cell cell42 = cell41.clone();
        cn.edu.gtiit.game2048.Cell cell43 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str44 = cell43.toString();
        cn.edu.gtiit.game2048.Cell cell45 = cell43.clone();
        java.lang.String str46 = cell43.toString();
        boolean boolean47 = cell43.isEmpty();
        cn.edu.gtiit.game2048.Cell cell48 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str49 = cell48.toString();
        java.lang.String str50 = cell48.toString();
        java.lang.String str51 = cell48.toString();
        boolean boolean52 = cell43.canMergeWith(cell48);
        cn.edu.gtiit.game2048.Cell cell53 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str54 = cell53.toString();
        cn.edu.gtiit.game2048.Cell cell55 = cell53.clone();
        java.lang.String str56 = cell55.toString();
        boolean boolean57 = cell43.canMergeWith(cell55);
        boolean boolean58 = cell41.canMergeWith(cell55);
        boolean boolean59 = cell32.canMergeWith(cell55);
        boolean boolean60 = cell24.canMergeWith(cell55);
        boolean boolean61 = cell11.canMergeWith(cell55);
        java.lang.String str62 = cell55.toString();
        boolean boolean63 = position2.equals((java.lang.Object) cell55);
        boolean boolean65 = position2.equals((java.lang.Object) "(35, 2048)");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 10 + "'", int30 == 10);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "." + "'", str49, ".");
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "." + "'", str51, ".");
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "." + "'", str54, ".");
        org.junit.Assert.assertNotNull(cell55);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "." + "'", str62, ".");
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
    }

    @Test
    public void test400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test400");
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
        int int16 = cell14.getValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test401");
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
        boolean boolean33 = board9.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 4 + "'", int20 == 4);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 52 + "'", int32 == 52);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test402");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        boolean boolean11 = board2.isFull();
        boolean boolean12 = board2.isFull();
        boolean boolean13 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test403");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        int int9 = board2.getScore();
        boolean boolean10 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test404");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        int int6 = board5.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
    }

    @Test
    public void test405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test405");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell6 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell8 = cell7.clone();
        int int9 = cell7.getValue();
        boolean boolean10 = cell7.isEmpty();
        boolean boolean11 = cell6.canMergeWith(cell7);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test406");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, (long) (short) 100);
        boolean boolean3 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test407");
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
        java.lang.String str16 = cell14.toString();
        boolean boolean17 = cell14.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test408");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test409");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.isFull();
        int int5 = board2.getSize();
        boolean boolean6 = board2.hasEmptyCells();
        boolean boolean7 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test410");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) -1, (long) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test411");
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
        boolean boolean19 = board12.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test412");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cell0.clone();
        int int2 = cell0.getValue();
        int int3 = cell0.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test413");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 1);
        int int3 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test414");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', 10L);
    }

    @Test
    public void test415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test415");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell2 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        cn.edu.gtiit.game2048.Cell cell4 = cell2.clone();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        boolean boolean8 = cell7.isEmpty();
        boolean boolean9 = cell2.canMergeWith(cell7);
        boolean boolean10 = cell7.isEmpty();
        boolean boolean11 = cell1.canMergeWith(cell7);
        java.lang.String str12 = cell7.toString();
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
    }

    @Test
    public void test416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test416");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.Object obj4 = null;
        boolean boolean5 = cell0.equals(obj4);
        cn.edu.gtiit.game2048.Cell cell6 = cell0.clone();
        boolean boolean7 = cell0.isEmpty();
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int11 = position10.col();
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell13 = cell12.clone();
        boolean boolean14 = position10.equals((java.lang.Object) cell13);
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Cell cell20 = cell18.clone();
        boolean boolean21 = cell20.isEmpty();
        boolean boolean22 = cell15.canMergeWith(cell20);
        boolean boolean23 = cell13.canMergeWith(cell15);
        java.lang.String str24 = cell13.toString();
        boolean boolean25 = cell0.canMergeWith(cell13);
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell28 = cell27.clone();
        boolean boolean29 = cell13.canMergeWith(cell28);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
    }

    @Test
    public void test417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test417");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        int int3 = position2.row();
        int int4 = position2.col();
        int int5 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
    }

    @Test
    public void test418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test418");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 1, (long) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test419");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
    }

    @Test
    public void test420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test420");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, 10);
    }

    @Test
    public void test421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test421");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test422");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, (-1));
    }

    @Test
    public void test423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test423");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test424");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell2 = cell1.clone();
        boolean boolean3 = cell1.isEmpty();
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test425");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test426");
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
        boolean boolean20 = board5.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test427");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        boolean boolean11 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test428");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell4.toString();
        boolean boolean8 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        java.lang.String str11 = cell9.toString();
        java.lang.String str12 = cell9.toString();
        boolean boolean13 = cell4.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        java.lang.String str17 = cell16.toString();
        boolean boolean18 = cell4.canMergeWith(cell16);
        boolean boolean19 = cell2.canMergeWith(cell16);
        cn.edu.gtiit.game2048.Cell cell20 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Cell cell22 = cell20.clone();
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        boolean boolean26 = cell25.isEmpty();
        boolean boolean27 = cell20.canMergeWith(cell25);
        java.lang.String str28 = cell25.toString();
        cn.edu.gtiit.game2048.Cell cell29 = cell25.clone();
        cn.edu.gtiit.game2048.Cell cell30 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell31 = cell30.clone();
        int int32 = cell31.getValue();
        boolean boolean33 = cell25.canMergeWith(cell31);
        boolean boolean34 = cell16.equals((java.lang.Object) cell31);
        int int35 = cell16.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
    }

    @Test
    public void test429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test429");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test430");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell2 = cell1.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
    }

    @Test
    public void test431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test431");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.isFull();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test432");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board8.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test433");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        boolean boolean4 = position2.equals((java.lang.Object) (short) 0);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int8 = position7.col();
        int int9 = position7.row();
        boolean boolean10 = position2.equals((java.lang.Object) position7);
        int int11 = position7.col();
        int int12 = position7.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
    }

    @Test
    public void test434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test434");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test435");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, 0L);
        int int3 = board2.getMaxValue();
        int int4 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test436");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (int) (short) 10);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(97, 10)" + "'", str3, "(97, 10)");
    }

    @Test
    public void test437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test437");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        int int5 = board2.getScore();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int10 = position9.col();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = board2.equals((java.lang.Object) int10);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
    }

    @Test
    public void test438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test438");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.hasEmptyCells();
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test439");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test440");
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
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell19 = cell17.clone();
        java.lang.String str20 = cell17.toString();
        boolean boolean21 = cell17.isEmpty();
        cn.edu.gtiit.game2048.Cell cell22 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str23 = cell22.toString();
        java.lang.String str24 = cell22.toString();
        java.lang.String str25 = cell22.toString();
        boolean boolean26 = cell17.canMergeWith(cell22);
        cn.edu.gtiit.game2048.Cell cell27 = cell22.clone();
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell27.canMergeWith(cell29);
        boolean boolean31 = cell14.canMergeWith(cell27);
        java.lang.String str32 = cell27.toString();
        java.lang.String str33 = cell27.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
    }

    @Test
    public void test441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test441");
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
        boolean boolean15 = board13.moveRight();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board(board13);
        int int17 = board13.getMaxValue();
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board13);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
    }

    @Test
    public void test442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test442");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test443");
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
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test444");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.isWinningBoard();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52 + "'", int4 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test445");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell10 = null;
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(97, 1, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test446");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.hasEmptyCells();
        int int5 = board3.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
    }

    @Test
    public void test447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test447");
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
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell19 = cell17.clone();
        java.lang.String str20 = cell17.toString();
        boolean boolean21 = cell17.isEmpty();
        cn.edu.gtiit.game2048.Cell cell22 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str23 = cell22.toString();
        java.lang.String str24 = cell22.toString();
        java.lang.String str25 = cell22.toString();
        boolean boolean26 = cell17.canMergeWith(cell22);
        cn.edu.gtiit.game2048.Cell cell27 = cell22.clone();
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell27.canMergeWith(cell29);
        boolean boolean31 = cell14.canMergeWith(cell27);
        cn.edu.gtiit.game2048.Cell cell32 = null;
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell33 = cell14.mergeWith(cell32);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test448");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board7.moveRight();
        boolean boolean9 = board7.moveDown();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test449");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getSize();
        int int12 = board2.getMaxValue();
        boolean boolean13 = board2.isFull();
        boolean boolean14 = board2.moveDown();
        int int15 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test450");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean3 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test451");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        java.lang.String str6 = position2.toString();
        int int7 = position2.col();
        java.lang.Class<?> wildcardClass8 = position2.getClass();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(0, 10)" + "'", str6, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test452");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1073741824);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        int int5 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 1073741824)" + "'", str3, "(0, 1073741824)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1073741824 + "'", int4 == 1073741824);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1073741824 + "'", int5 == 1073741824);
    }

    @Test
    public void test453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test453");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        int int7 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test454");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1073741824, (int) (short) -1, cell24);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, -1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test455");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test456");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) (byte) -1);
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test457");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell29 = cell5.mergeWith(cell27);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test458");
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
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test459");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(52, (long) (byte) 10);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board5);
        boolean boolean7 = board5.moveDown();
        boolean boolean8 = board5.moveDown();
        boolean boolean9 = board5.isFull();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean13 = board12.moveLeft();
        boolean boolean14 = board5.equals((java.lang.Object) board12);
        boolean boolean15 = board12.moveRight();
        boolean boolean16 = board2.equals((java.lang.Object) board12);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test460");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell5 = cell4.clone();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        boolean boolean7 = cell4.isEmpty();
        boolean boolean8 = cell4.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test461");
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
        boolean boolean19 = cell11.isEmpty();
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test462");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test463");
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
        java.lang.String str33 = cell28.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
    }

    @Test
    public void test464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test464");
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
        cn.edu.gtiit.game2048.Cell cell33 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str34 = cell33.toString();
        cn.edu.gtiit.game2048.Cell cell35 = cell33.clone();
        boolean boolean36 = cell35.isEmpty();
        java.lang.String str37 = cell35.toString();
        boolean boolean38 = cell5.canMergeWith(cell35);
        java.lang.String str39 = cell5.toString();
        int int40 = cell5.getValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 0 + "'", int40 == 0);
    }

    @Test
    public void test465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test465");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        boolean boolean4 = position2.equals((java.lang.Object) (short) 0);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int8 = position7.col();
        int int9 = position7.row();
        boolean boolean10 = position2.equals((java.lang.Object) position7);
        int int11 = position7.col();
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cell14.clone();
        boolean boolean16 = position7.equals((java.lang.Object) cell14);
        boolean boolean17 = cell14.isEmpty();
        java.lang.String str18 = cell14.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
    }

    @Test
    public void test466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test466");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean20 = board3.equals((java.lang.Object) position11);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "(0, 10)" + "'", str18, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
    }

    @Test
    public void test467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test467");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        int int3 = cell2.getValue();
        java.lang.String str4 = cell2.toString();
        boolean boolean5 = cell2.isEmpty();
        java.lang.Class<?> wildcardClass6 = cell2.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test468");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        int int8 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
    }

    @Test
    public void test469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test469");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(2048, 1);
    }

    @Test
    public void test470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test470");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isLosingBoard();
        int int9 = board2.getScore();
        boolean boolean10 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test471");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test472");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 10, (-1));
        int int3 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test473");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell22 = board9.getCell(2, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2, 97) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test474");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test475");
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
        int int20 = board12.getMaxValue();
        int int21 = board12.getMaxValue();
        boolean boolean22 = board12.isFull();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 4 + "'", int20 == 4);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 4 + "'", int21 == 4);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test476");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell4 = cell1.mergeWith(cell3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
    }

    @Test
    public void test477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test477");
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
        cn.edu.gtiit.game2048.Cell cell14 = cell13.clone();
        java.lang.String str15 = cell13.toString();
        cn.edu.gtiit.game2048.Board.Position position18 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int19 = position18.col();
        cn.edu.gtiit.game2048.Cell cell20 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell21 = cell20.clone();
        boolean boolean22 = position18.equals((java.lang.Object) cell21);
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        boolean boolean26 = cell25.isEmpty();
        boolean boolean27 = cell21.canMergeWith(cell25);
        cn.edu.gtiit.game2048.Cell cell28 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str29 = cell28.toString();
        cn.edu.gtiit.game2048.Cell cell30 = cell28.clone();
        cn.edu.gtiit.game2048.Cell cell31 = cell30.clone();
        cn.edu.gtiit.game2048.Cell cell32 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str33 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell34 = cell32.clone();
        java.lang.String str35 = cell32.toString();
        boolean boolean36 = cell32.isEmpty();
        cn.edu.gtiit.game2048.Cell cell37 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str38 = cell37.toString();
        java.lang.String str39 = cell37.toString();
        java.lang.String str40 = cell37.toString();
        boolean boolean41 = cell32.canMergeWith(cell37);
        cn.edu.gtiit.game2048.Cell cell42 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str43 = cell42.toString();
        cn.edu.gtiit.game2048.Cell cell44 = cell42.clone();
        java.lang.String str45 = cell44.toString();
        boolean boolean46 = cell32.canMergeWith(cell44);
        boolean boolean47 = cell30.canMergeWith(cell44);
        boolean boolean48 = cell21.canMergeWith(cell44);
        boolean boolean49 = cell13.canMergeWith(cell44);
        boolean boolean50 = cell0.canMergeWith(cell44);
        java.lang.String str51 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 10 + "'", int19 == 10);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "." + "'", str51, ".");
    }

    @Test
    public void test478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test478");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell16 = board2.getCell((-1), 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 0) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
    }

    @Test
    public void test479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test479");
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
        boolean boolean10 = cell9.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test480");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell0.clone();
        boolean boolean6 = cell5.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test481");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.Object obj4 = null;
        boolean boolean5 = cell0.equals(obj4);
        cn.edu.gtiit.game2048.Cell cell6 = cell0.clone();
        java.lang.Class<?> wildcardClass7 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test482");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        boolean boolean6 = cell3.isEmpty();
        java.lang.Object obj7 = null;
        boolean boolean8 = cell3.equals(obj7);
        cn.edu.gtiit.game2048.Cell cell9 = cell3.clone();
        boolean boolean10 = cell0.canMergeWith(cell3);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test483");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(10, (int) (byte) 1);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(10, 1)" + "'", str3, "(10, 1)");
    }

    @Test
    public void test484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test484");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.hasEmptyCells();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test485");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) (-1));
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
    }

    @Test
    public void test486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test486");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(52, (int) (short) 1, cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
    }

    @Test
    public void test487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test487");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cell0.clone();
        int int5 = cell0.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test488");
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
        boolean boolean19 = board12.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test489");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test490");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveUp();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell((int) (short) 100, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 3) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test491");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board8.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test492");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getSize();
        int int12 = board2.getMaxValue();
        boolean boolean13 = board2.isFull();
        boolean boolean14 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test493");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell20 = cell2.mergeWith(cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test494");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(35, 2048);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 2048)" + "'", str3, "(35, 2048)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
    }

    @Test
    public void test495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test495");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) (-1));
        boolean boolean3 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test496");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test497");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test498");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test499");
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
        boolean boolean19 = board12.isFull();
        boolean boolean20 = board12.addRandomTile();
        boolean boolean21 = board12.addRandomTile();
        boolean boolean22 = board12.moveDown();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test500");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }
}

