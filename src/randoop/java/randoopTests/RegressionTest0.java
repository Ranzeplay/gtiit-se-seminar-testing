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
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test002");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell5 = board2.getCell((-1), (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 97) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test003");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 0, (long) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test004");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test005");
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
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test006");
        int int0 = cn.edu.gtiit.game2048.Cell.MAX_VALUE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 1073741824 + "'", int0 == 1073741824);
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test007");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int11 = board10.getScore();
        cn.edu.gtiit.game2048.Cell cell14 = board10.getCell(0, (int) ' ');
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell15 = cell6.mergeWith(cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(cell14);
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test008");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) 1073741824);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test009");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        java.lang.Class<?> wildcardClass3 = position2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test010");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        boolean boolean17 = cell16.isEmpty();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        cn.edu.gtiit.game2048.Cell cell19 = cell18.clone();
        java.lang.String str20 = cell18.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell21 = cell9.mergeWith(cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test011");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int12 = board11.getScore();
        cn.edu.gtiit.game2048.Cell cell15 = board11.getCell(0, (int) ' ');
        boolean boolean16 = cell15.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell17 = cell6.mergeWith(cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test012");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        java.lang.Class<?> wildcardClass6 = board5.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test013");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) -1, (long) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test014");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int11 = board10.getScore();
        cn.edu.gtiit.game2048.Cell cell14 = board10.getCell(0, (int) ' ');
        boolean boolean15 = cell14.isEmpty();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int20 = board19.getScore();
        cn.edu.gtiit.game2048.Cell cell23 = board19.getCell(0, (int) ' ');
        boolean boolean24 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        cn.edu.gtiit.game2048.Cell cell26 = cell25.clone();
        boolean boolean27 = cell14.canMergeWith(cell25);
        boolean boolean28 = cell6.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Board board31 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int32 = board31.getScore();
        cn.edu.gtiit.game2048.Cell cell35 = board31.getCell(0, (int) ' ');
        boolean boolean36 = cell35.isEmpty();
        cn.edu.gtiit.game2048.Cell cell37 = cell35.clone();
        cn.edu.gtiit.game2048.Cell cell38 = cell37.clone();
        boolean boolean39 = cell38.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell40 = cell14.mergeWith(cell38);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test015");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet3 = board2.getEmptyPositions();
        boolean boolean4 = board2.isWinningBoard();
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test016");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = board4.getCell((int) ' ', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 1) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test017");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test018");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 1073741824);
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(100, 4, cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 4) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test019");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int12 = board11.getScore();
        cn.edu.gtiit.game2048.Cell cell15 = board11.getCell(0, (int) ' ');
        boolean boolean16 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        boolean boolean19 = cell6.canMergeWith(cell17);
        boolean boolean20 = cell17.isEmpty();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean24 = board23.hasEmptyCells();
        boolean boolean25 = board23.moveDown();
        cn.edu.gtiit.game2048.Board board30 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int31 = board30.getScore();
        cn.edu.gtiit.game2048.Cell cell34 = board30.getCell(0, (int) ' ');
        boolean boolean35 = cell34.isEmpty();
        cn.edu.gtiit.game2048.Board board38 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int39 = board38.getScore();
        cn.edu.gtiit.game2048.Cell cell42 = board38.getCell(0, (int) ' ');
        boolean boolean43 = cell42.isEmpty();
        cn.edu.gtiit.game2048.Cell cell44 = cell42.clone();
        cn.edu.gtiit.game2048.Board board47 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int48 = board47.getScore();
        cn.edu.gtiit.game2048.Cell cell51 = board47.getCell(0, (int) ' ');
        boolean boolean52 = cell51.isEmpty();
        cn.edu.gtiit.game2048.Cell cell53 = cell51.clone();
        cn.edu.gtiit.game2048.Cell cell54 = cell53.clone();
        boolean boolean55 = cell42.canMergeWith(cell53);
        boolean boolean56 = cell34.canMergeWith(cell42);
        board23.setCell((int) (short) 1, (int) ' ', cell42);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell58 = cell17.mergeWith(cell42);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + 0 + "'", int48 == 0);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertNotNull(cell54);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test020");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 0, (long) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test021");
        int int0 = cn.edu.gtiit.game2048.Board.DEFAULT_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 4 + "'", int0 == 4);
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test022");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = board2.getCell((int) (byte) 100, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 10) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test023");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 1073741824);
        java.lang.Class<?> wildcardClass3 = board2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test024");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = board2.getCell((int) ' ', 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 52) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test025");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board12);
        boolean boolean18 = board12.isFull();
        boolean boolean19 = board12.isWinningBoard();
        boolean boolean20 = position2.equals((java.lang.Object) board12);
        cn.edu.gtiit.game2048.Cell cell23 = null;
        // The following exception was thrown during execution in test generation
        try {
            board12.setCell((int) '#', 0, cell23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell cannot be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test026");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean9 = cell6.equals((java.lang.Object) (short) 100);
        boolean boolean10 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean14 = board13.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet15 = board13.getEmptyPositions();
        boolean boolean16 = board13.isFull();
        boolean boolean17 = board13.moveRight();
        cn.edu.gtiit.game2048.Cell cell20 = board13.getCell((int) (short) 0, 10);
        boolean boolean21 = cell6.canMergeWith(cell20);
        int int22 = cell6.getValue();
        cn.edu.gtiit.game2048.Board board25 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int26 = board25.getScore();
        cn.edu.gtiit.game2048.Cell cell29 = board25.getCell(0, (int) ' ');
        boolean boolean30 = cell29.isEmpty();
        cn.edu.gtiit.game2048.Board board33 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int34 = board33.getScore();
        cn.edu.gtiit.game2048.Cell cell37 = board33.getCell(0, (int) ' ');
        boolean boolean38 = cell37.isEmpty();
        cn.edu.gtiit.game2048.Cell cell39 = cell37.clone();
        cn.edu.gtiit.game2048.Board board42 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int43 = board42.getScore();
        cn.edu.gtiit.game2048.Cell cell46 = board42.getCell(0, (int) ' ');
        boolean boolean47 = cell46.isEmpty();
        cn.edu.gtiit.game2048.Cell cell48 = cell46.clone();
        cn.edu.gtiit.game2048.Cell cell49 = cell48.clone();
        boolean boolean50 = cell37.canMergeWith(cell48);
        boolean boolean51 = cell29.canMergeWith(cell37);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell52 = cell6.mergeWith(cell29);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 0 + "'", int43 == 0);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test027");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean9 = cell6.equals((java.lang.Object) (short) 100);
        java.lang.String str10 = cell6.toString();
        boolean boolean11 = cell6.isEmpty();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test028");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 1073741824);
        boolean boolean3 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int9 = board8.getScore();
        cn.edu.gtiit.game2048.Cell cell12 = board8.getCell(0, (int) ' ');
        boolean boolean13 = cell12.isEmpty();
        boolean boolean15 = cell12.equals((java.lang.Object) (short) 100);
        boolean boolean16 = cell12.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(100, (int) (short) 1, cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 1) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test029");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board8.hasEmptyCells();
        boolean boolean10 = board8.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test030");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getSize();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board9.getCell(0, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 52) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test031");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        java.lang.String str10 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell8.clone();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        boolean boolean19 = cell18.isEmpty();
        cn.edu.gtiit.game2048.Cell cell20 = cell18.clone();
        cn.edu.gtiit.game2048.Cell cell21 = cell20.clone();
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean25 = board24.hasEmptyCells();
        boolean boolean26 = board24.moveDown();
        cn.edu.gtiit.game2048.Board board31 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int32 = board31.getScore();
        cn.edu.gtiit.game2048.Cell cell35 = board31.getCell(0, (int) ' ');
        boolean boolean36 = cell35.isEmpty();
        cn.edu.gtiit.game2048.Board board39 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int40 = board39.getScore();
        cn.edu.gtiit.game2048.Cell cell43 = board39.getCell(0, (int) ' ');
        boolean boolean44 = cell43.isEmpty();
        cn.edu.gtiit.game2048.Cell cell45 = cell43.clone();
        cn.edu.gtiit.game2048.Board board48 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int49 = board48.getScore();
        cn.edu.gtiit.game2048.Cell cell52 = board48.getCell(0, (int) ' ');
        boolean boolean53 = cell52.isEmpty();
        cn.edu.gtiit.game2048.Cell cell54 = cell52.clone();
        cn.edu.gtiit.game2048.Cell cell55 = cell54.clone();
        boolean boolean56 = cell43.canMergeWith(cell54);
        boolean boolean57 = cell35.canMergeWith(cell43);
        board24.setCell((int) (short) 1, (int) ' ', cell43);
        java.lang.String str59 = cell43.toString();
        boolean boolean60 = cell21.canMergeWith(cell43);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell61 = cell11.mergeWith(cell43);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 0 + "'", int40 == 0);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 0 + "'", int49 == 0);
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertNotNull(cell54);
        org.junit.Assert.assertNotNull(cell55);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "." + "'", str59, ".");
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test032");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test033");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean13 = board12.hasEmptyCells();
        boolean boolean14 = board12.moveDown();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int20 = board19.getScore();
        cn.edu.gtiit.game2048.Cell cell23 = board19.getCell(0, (int) ' ');
        boolean boolean24 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Board board27 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int28 = board27.getScore();
        cn.edu.gtiit.game2048.Cell cell31 = board27.getCell(0, (int) ' ');
        boolean boolean32 = cell31.isEmpty();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        cn.edu.gtiit.game2048.Board board36 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int37 = board36.getScore();
        cn.edu.gtiit.game2048.Cell cell40 = board36.getCell(0, (int) ' ');
        boolean boolean41 = cell40.isEmpty();
        cn.edu.gtiit.game2048.Cell cell42 = cell40.clone();
        cn.edu.gtiit.game2048.Cell cell43 = cell42.clone();
        boolean boolean44 = cell31.canMergeWith(cell42);
        boolean boolean45 = cell23.canMergeWith(cell31);
        board12.setCell((int) (short) 1, (int) ' ', cell31);
        java.lang.String str47 = cell31.toString();
        boolean boolean48 = cell9.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell49 = cell31.clone();
        cn.edu.gtiit.game2048.Board board52 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int53 = board52.getScore();
        cn.edu.gtiit.game2048.Cell cell56 = board52.getCell(0, (int) ' ');
        boolean boolean57 = cell56.isEmpty();
        cn.edu.gtiit.game2048.Cell cell58 = cell56.clone();
        cn.edu.gtiit.game2048.Board board61 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int62 = board61.getScore();
        cn.edu.gtiit.game2048.Cell cell65 = board61.getCell(0, (int) ' ');
        boolean boolean66 = cell65.isEmpty();
        cn.edu.gtiit.game2048.Cell cell67 = cell65.clone();
        cn.edu.gtiit.game2048.Cell cell68 = cell67.clone();
        boolean boolean69 = cell56.canMergeWith(cell67);
        cn.edu.gtiit.game2048.Board board72 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int73 = board72.getScore();
        cn.edu.gtiit.game2048.Cell cell76 = board72.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board79 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int80 = board79.getScore();
        cn.edu.gtiit.game2048.Cell cell83 = board79.getCell(0, (int) ' ');
        boolean boolean84 = cell83.isEmpty();
        cn.edu.gtiit.game2048.Cell cell85 = cell83.clone();
        cn.edu.gtiit.game2048.Board board88 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int89 = board88.getScore();
        cn.edu.gtiit.game2048.Cell cell92 = board88.getCell(0, (int) ' ');
        boolean boolean93 = cell92.isEmpty();
        cn.edu.gtiit.game2048.Cell cell94 = cell92.clone();
        cn.edu.gtiit.game2048.Cell cell95 = cell94.clone();
        boolean boolean96 = cell83.canMergeWith(cell94);
        boolean boolean97 = cell76.canMergeWith(cell83);
        boolean boolean98 = cell67.canMergeWith(cell83);
        boolean boolean99 = cell31.canMergeWith(cell67);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + 0 + "'", int53 == 0);
        org.junit.Assert.assertNotNull(cell56);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 0 + "'", int62 == 0);
        org.junit.Assert.assertNotNull(cell65);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertNotNull(cell67);
        org.junit.Assert.assertNotNull(cell68);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + int73 + "' != '" + 0 + "'", int73 == 0);
        org.junit.Assert.assertNotNull(cell76);
        org.junit.Assert.assertTrue("'" + int80 + "' != '" + 0 + "'", int80 == 0);
        org.junit.Assert.assertNotNull(cell83);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + true + "'", boolean84 == true);
        org.junit.Assert.assertNotNull(cell85);
        org.junit.Assert.assertTrue("'" + int89 + "' != '" + 0 + "'", int89 == 0);
        org.junit.Assert.assertNotNull(cell92);
        org.junit.Assert.assertTrue("'" + boolean93 + "' != '" + true + "'", boolean93 == true);
        org.junit.Assert.assertNotNull(cell94);
        org.junit.Assert.assertNotNull(cell95);
        org.junit.Assert.assertTrue("'" + boolean96 + "' != '" + false + "'", boolean96 == false);
        org.junit.Assert.assertTrue("'" + boolean97 + "' != '" + false + "'", boolean97 == false);
        org.junit.Assert.assertTrue("'" + boolean98 + "' != '" + false + "'", boolean98 == false);
        org.junit.Assert.assertTrue("'" + boolean99 + "' != '" + false + "'", boolean99 == false);
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test034");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) -1, (long) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test035");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean9 = cell6.equals((java.lang.Object) (short) 100);
        java.lang.String str10 = cell6.toString();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int14 = board13.getScore();
        cn.edu.gtiit.game2048.Cell cell17 = board13.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board13);
        boolean boolean19 = board13.moveRight();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean23 = board22.hasEmptyCells();
        boolean boolean24 = board22.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction25 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean26 = board22.move(direction25);
        boolean boolean27 = board13.move(direction25);
        cn.edu.gtiit.game2048.Board board32 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean33 = board32.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet34 = board32.getEmptyPositions();
        boolean boolean35 = board32.isFull();
        boolean boolean36 = board32.moveRight();
        cn.edu.gtiit.game2048.Cell cell39 = board32.getCell((int) (short) 0, 10);
        board13.setCell(2, 10, cell39);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell41 = cell6.mergeWith(cell39);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + direction25 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction25.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(positionSet34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(cell39);
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test036");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) '4');
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int6 = board5.getScore();
        cn.edu.gtiit.game2048.Cell cell9 = board5.getCell(0, (int) ' ');
        boolean boolean10 = cell9.isEmpty();
        cn.edu.gtiit.game2048.Cell cell11 = cell9.clone();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        boolean boolean19 = cell18.isEmpty();
        cn.edu.gtiit.game2048.Cell cell20 = cell18.clone();
        cn.edu.gtiit.game2048.Cell cell21 = cell20.clone();
        boolean boolean22 = cell9.canMergeWith(cell20);
        boolean boolean23 = cell20.isEmpty();
        boolean boolean24 = board2.equals((java.lang.Object) boolean23);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test037");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test038");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 100)" + "'", str3, "(-1, 100)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test039");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        boolean boolean12 = board8.hasEmptyCells();
        boolean boolean13 = board8.hasEmptyCells();
        java.lang.Class<?> wildcardClass14 = board8.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test040");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int10 = board9.getScore();
        cn.edu.gtiit.game2048.Cell cell13 = board9.getCell(0, (int) ' ');
        boolean boolean14 = cell13.isEmpty();
        cn.edu.gtiit.game2048.Cell cell15 = cell13.clone();
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int19 = board18.getScore();
        cn.edu.gtiit.game2048.Cell cell22 = board18.getCell(0, (int) ' ');
        boolean boolean23 = cell22.isEmpty();
        cn.edu.gtiit.game2048.Cell cell24 = cell22.clone();
        cn.edu.gtiit.game2048.Cell cell25 = cell24.clone();
        boolean boolean26 = cell13.canMergeWith(cell24);
        boolean boolean27 = cell6.canMergeWith(cell13);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        cn.edu.gtiit.game2048.Cell cell30 = cell29.clone();
        cn.edu.gtiit.game2048.Cell cell31 = cell30.clone();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell32 = cell6.mergeWith(cell31);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertNotNull(cell31);
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test041");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) '#', 100, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test042");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        int int5 = position2.col();
        java.lang.Class<?> wildcardClass6 = position2.getClass();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test043");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test044");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean13 = board12.hasEmptyCells();
        boolean boolean14 = board12.moveDown();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int20 = board19.getScore();
        cn.edu.gtiit.game2048.Cell cell23 = board19.getCell(0, (int) ' ');
        boolean boolean24 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Board board27 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int28 = board27.getScore();
        cn.edu.gtiit.game2048.Cell cell31 = board27.getCell(0, (int) ' ');
        boolean boolean32 = cell31.isEmpty();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        cn.edu.gtiit.game2048.Board board36 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int37 = board36.getScore();
        cn.edu.gtiit.game2048.Cell cell40 = board36.getCell(0, (int) ' ');
        boolean boolean41 = cell40.isEmpty();
        cn.edu.gtiit.game2048.Cell cell42 = cell40.clone();
        cn.edu.gtiit.game2048.Cell cell43 = cell42.clone();
        boolean boolean44 = cell31.canMergeWith(cell42);
        boolean boolean45 = cell23.canMergeWith(cell31);
        board12.setCell((int) (short) 1, (int) ' ', cell31);
        java.lang.String str47 = cell31.toString();
        boolean boolean48 = cell9.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Board board51 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int52 = board51.getScore();
        cn.edu.gtiit.game2048.Cell cell55 = board51.getCell(0, (int) ' ');
        boolean boolean56 = cell55.isEmpty();
        cn.edu.gtiit.game2048.Cell cell57 = cell55.clone();
        cn.edu.gtiit.game2048.Cell cell58 = cell57.clone();
        java.lang.String str59 = cell57.toString();
        cn.edu.gtiit.game2048.Cell cell60 = cell57.clone();
        cn.edu.gtiit.game2048.Board board63 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int64 = board63.getScore();
        cn.edu.gtiit.game2048.Cell cell67 = board63.getCell(0, (int) ' ');
        boolean boolean68 = cell67.isEmpty();
        cn.edu.gtiit.game2048.Cell cell69 = cell67.clone();
        cn.edu.gtiit.game2048.Board board72 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean73 = board72.hasEmptyCells();
        int int74 = board72.getScore();
        cn.edu.gtiit.game2048.Board board75 = new cn.edu.gtiit.game2048.Board(board72);
        boolean boolean76 = cell69.equals((java.lang.Object) board72);
        boolean boolean77 = cell60.equals((java.lang.Object) cell69);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell78 = cell31.mergeWith(cell69);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 0 + "'", int52 == 0);
        org.junit.Assert.assertNotNull(cell55);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(cell57);
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "." + "'", str59, ".");
        org.junit.Assert.assertNotNull(cell60);
        org.junit.Assert.assertTrue("'" + int64 + "' != '" + 0 + "'", int64 == 0);
        org.junit.Assert.assertNotNull(cell67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertNotNull(cell69);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + true + "'", boolean73 == true);
        org.junit.Assert.assertTrue("'" + int74 + "' != '" + 0 + "'", int74 == 0);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + true + "'", boolean77 == true);
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test045");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean13 = board12.hasEmptyCells();
        boolean boolean14 = board12.moveDown();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int20 = board19.getScore();
        cn.edu.gtiit.game2048.Cell cell23 = board19.getCell(0, (int) ' ');
        boolean boolean24 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Board board27 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int28 = board27.getScore();
        cn.edu.gtiit.game2048.Cell cell31 = board27.getCell(0, (int) ' ');
        boolean boolean32 = cell31.isEmpty();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        cn.edu.gtiit.game2048.Board board36 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int37 = board36.getScore();
        cn.edu.gtiit.game2048.Cell cell40 = board36.getCell(0, (int) ' ');
        boolean boolean41 = cell40.isEmpty();
        cn.edu.gtiit.game2048.Cell cell42 = cell40.clone();
        cn.edu.gtiit.game2048.Cell cell43 = cell42.clone();
        boolean boolean44 = cell31.canMergeWith(cell42);
        boolean boolean45 = cell23.canMergeWith(cell31);
        board12.setCell((int) (short) 1, (int) ' ', cell31);
        java.lang.String str47 = cell31.toString();
        boolean boolean48 = cell9.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell49 = cell31.clone();
        cn.edu.gtiit.game2048.Cell cell50 = cell49.clone();
        cn.edu.gtiit.game2048.Board board53 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int54 = board53.getScore();
        cn.edu.gtiit.game2048.Cell cell57 = board53.getCell(0, (int) ' ');
        boolean boolean58 = cell57.isEmpty();
        boolean boolean60 = cell57.equals((java.lang.Object) (short) 100);
        boolean boolean61 = cell57.isEmpty();
        cn.edu.gtiit.game2048.Board board64 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean65 = board64.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet66 = board64.getEmptyPositions();
        boolean boolean67 = board64.isFull();
        boolean boolean68 = board64.moveRight();
        cn.edu.gtiit.game2048.Cell cell71 = board64.getCell((int) (short) 0, 10);
        boolean boolean72 = cell57.canMergeWith(cell71);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell73 = cell49.mergeWith(cell71);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertTrue("'" + int54 + "' != '" + 0 + "'", int54 == 0);
        org.junit.Assert.assertNotNull(cell57);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertNotNull(positionSet66);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertNotNull(cell71);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test046");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test047");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean13 = board12.hasEmptyCells();
        boolean boolean14 = board12.moveDown();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int20 = board19.getScore();
        cn.edu.gtiit.game2048.Cell cell23 = board19.getCell(0, (int) ' ');
        boolean boolean24 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Board board27 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int28 = board27.getScore();
        cn.edu.gtiit.game2048.Cell cell31 = board27.getCell(0, (int) ' ');
        boolean boolean32 = cell31.isEmpty();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        cn.edu.gtiit.game2048.Board board36 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int37 = board36.getScore();
        cn.edu.gtiit.game2048.Cell cell40 = board36.getCell(0, (int) ' ');
        boolean boolean41 = cell40.isEmpty();
        cn.edu.gtiit.game2048.Cell cell42 = cell40.clone();
        cn.edu.gtiit.game2048.Cell cell43 = cell42.clone();
        boolean boolean44 = cell31.canMergeWith(cell42);
        boolean boolean45 = cell23.canMergeWith(cell31);
        board12.setCell((int) (short) 1, (int) ' ', cell31);
        java.lang.String str47 = cell31.toString();
        boolean boolean48 = cell9.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell49 = cell31.clone();
        cn.edu.gtiit.game2048.Cell cell50 = cell49.clone();
        java.lang.Class<?> wildcardClass51 = cell49.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertNotNull(wildcardClass51);
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test048");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test049");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getMaxValue();
        boolean boolean11 = board9.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test050");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test051");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test052");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        java.lang.String str10 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell8.clone();
        int int12 = cell11.getValue();
        java.lang.Class<?> wildcardClass13 = cell11.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test053");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test054");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        java.lang.String str10 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell8.clone();
        java.lang.Object obj12 = null;
        boolean boolean13 = cell8.equals(obj12);
        java.lang.String str14 = cell8.toString();
        int int15 = cell8.getValue();
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell18 = cell8.mergeWith(cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test055");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        int int9 = board7.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test056");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        cn.edu.gtiit.game2048.Cell cell4 = cell3.clone();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell5 = cell1.mergeWith(cell4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell4);
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test057");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.moveRight();
        java.lang.Object obj11 = null;
        boolean boolean12 = board2.equals(obj11);
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int18 = board17.getScore();
        cn.edu.gtiit.game2048.Cell cell21 = board17.getCell(0, (int) ' ');
        boolean boolean22 = cell21.isEmpty();
        cn.edu.gtiit.game2048.Cell cell23 = cell21.clone();
        cn.edu.gtiit.game2048.Cell cell24 = cell23.clone();
        boolean boolean25 = cell24.isEmpty();
        java.lang.String str26 = cell24.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1073741824, (int) (short) 1, cell24);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, 1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test058");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test059");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.isFull();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell12 = board2.getCell((int) (short) -1, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 0) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test060");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet5 = board2.getEmptyPositions();
        boolean boolean6 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test061");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 1073741824);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveDown();
        int int5 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test062");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, 0L);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test063");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        cn.edu.gtiit.game2048.Cell cell2 = cell1.clone();
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean7 = position5.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean11 = board10.hasEmptyCells();
        boolean boolean12 = position5.equals((java.lang.Object) boolean11);
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int16 = board15.getScore();
        cn.edu.gtiit.game2048.Cell cell19 = board15.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board(board15);
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board(board20);
        boolean boolean23 = board21.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet24 = board21.getEmptyPositions();
        boolean boolean25 = position5.equals((java.lang.Object) positionSet24);
        int int26 = position5.col();
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Cell cell33 = board29.getCell(0, (int) ' ');
        boolean boolean34 = cell33.isEmpty();
        cn.edu.gtiit.game2048.Cell cell35 = cell33.clone();
        cn.edu.gtiit.game2048.Cell cell36 = cell35.clone();
        java.lang.String str37 = cell35.toString();
        cn.edu.gtiit.game2048.Cell cell38 = cell35.clone();
        java.lang.Object obj39 = null;
        boolean boolean40 = cell35.equals(obj39);
        cn.edu.gtiit.game2048.Cell cell41 = cell35.clone();
        java.lang.String str42 = cell41.toString();
        boolean boolean43 = position5.equals((java.lang.Object) cell41);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell44 = cell1.mergeWith(cell41);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(positionSet24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 100 + "'", int26 == 100);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test064");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        int int2 = cell1.getValue();
        int int3 = cell1.getValue();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int7 = board6.getScore();
        cn.edu.gtiit.game2048.Cell cell10 = board6.getCell(0, (int) ' ');
        boolean boolean11 = cell10.isEmpty();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = cell1.mergeWith(cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(cell12);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test065");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean6 = board5.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean8 = board5.move(direction7);
        boolean boolean9 = board2.move(direction7);
        boolean boolean10 = board2.isFull();
        int int11 = board2.getSize();
        boolean boolean12 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + direction7 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction7.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test066");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test067");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test068");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        boolean boolean13 = board11.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board11.move(direction14);
        boolean boolean16 = cell8.equals((java.lang.Object) boolean15);
        int int17 = cell8.getValue();
        java.lang.String str18 = cell8.toString();
        boolean boolean20 = cell8.equals((java.lang.Object) 100L);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test069");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        java.lang.Class<?> wildcardClass5 = board4.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test070");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test071");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 0, (int) (byte) -1);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test072");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getSize();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int16 = board15.getScore();
        cn.edu.gtiit.game2048.Cell cell19 = board15.getCell(0, (int) ' ');
        boolean boolean20 = cell19.isEmpty();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int24 = board23.getScore();
        cn.edu.gtiit.game2048.Cell cell27 = board23.getCell(0, (int) ' ');
        boolean boolean28 = cell27.isEmpty();
        cn.edu.gtiit.game2048.Cell cell29 = cell27.clone();
        cn.edu.gtiit.game2048.Board board32 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int33 = board32.getScore();
        cn.edu.gtiit.game2048.Cell cell36 = board32.getCell(0, (int) ' ');
        boolean boolean37 = cell36.isEmpty();
        cn.edu.gtiit.game2048.Cell cell38 = cell36.clone();
        cn.edu.gtiit.game2048.Cell cell39 = cell38.clone();
        boolean boolean40 = cell27.canMergeWith(cell38);
        boolean boolean41 = cell19.canMergeWith(cell27);
        // The following exception was thrown during execution in test generation
        try {
            board9.setCell((int) (byte) 100, 1, cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test073");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.moveRight();
        java.lang.Object obj11 = null;
        boolean boolean12 = board2.equals(obj11);
        java.lang.Class<?> wildcardClass13 = board2.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test074");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int12 = board11.getScore();
        cn.edu.gtiit.game2048.Cell cell15 = board11.getCell(0, (int) ' ');
        boolean boolean16 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        boolean boolean19 = cell6.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int23 = board22.getScore();
        cn.edu.gtiit.game2048.Cell cell26 = board22.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Cell cell33 = board29.getCell(0, (int) ' ');
        boolean boolean34 = cell33.isEmpty();
        cn.edu.gtiit.game2048.Cell cell35 = cell33.clone();
        cn.edu.gtiit.game2048.Board board38 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int39 = board38.getScore();
        cn.edu.gtiit.game2048.Cell cell42 = board38.getCell(0, (int) ' ');
        boolean boolean43 = cell42.isEmpty();
        cn.edu.gtiit.game2048.Cell cell44 = cell42.clone();
        cn.edu.gtiit.game2048.Cell cell45 = cell44.clone();
        boolean boolean46 = cell33.canMergeWith(cell44);
        boolean boolean47 = cell26.canMergeWith(cell33);
        boolean boolean48 = cell17.canMergeWith(cell33);
        cn.edu.gtiit.game2048.Board board51 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int52 = board51.getScore();
        cn.edu.gtiit.game2048.Cell cell55 = board51.getCell(0, (int) ' ');
        boolean boolean56 = cell55.isEmpty();
        cn.edu.gtiit.game2048.Cell cell57 = cell55.clone();
        cn.edu.gtiit.game2048.Cell cell58 = cell57.clone();
        cn.edu.gtiit.game2048.Board board61 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int62 = board61.getScore();
        cn.edu.gtiit.game2048.Cell cell65 = board61.getCell(0, (int) ' ');
        boolean boolean66 = cell65.isEmpty();
        cn.edu.gtiit.game2048.Cell cell67 = cell65.clone();
        cn.edu.gtiit.game2048.Cell cell68 = cell67.clone();
        java.lang.String str69 = cell67.toString();
        boolean boolean70 = cell67.isEmpty();
        boolean boolean71 = cell57.canMergeWith(cell67);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell72 = cell17.mergeWith(cell67);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 0 + "'", int52 == 0);
        org.junit.Assert.assertNotNull(cell55);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(cell57);
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 0 + "'", int62 == 0);
        org.junit.Assert.assertNotNull(cell65);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertNotNull(cell67);
        org.junit.Assert.assertNotNull(cell68);
        org.junit.Assert.assertEquals("'" + str69 + "' != '" + "." + "'", str69, ".");
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test075");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        java.lang.String str10 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell8.clone();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        boolean boolean19 = cell18.isEmpty();
        boolean boolean21 = cell18.equals((java.lang.Object) (short) 100);
        boolean boolean22 = cell18.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell23 = cell11.mergeWith(cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test076");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        boolean boolean17 = cell16.isEmpty();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        cn.edu.gtiit.game2048.Cell cell19 = cell18.clone();
        java.lang.String str20 = cell18.toString();
        boolean boolean21 = cell18.isEmpty();
        boolean boolean22 = cell8.canMergeWith(cell18);
        int int23 = cell8.getValue();
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int27 = board26.getScore();
        cn.edu.gtiit.game2048.Cell cell30 = board26.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board31 = new cn.edu.gtiit.game2048.Board(board26);
        boolean boolean32 = board26.isFull();
        cn.edu.gtiit.game2048.Board board33 = new cn.edu.gtiit.game2048.Board(board26);
        int int34 = board26.getScore();
        boolean boolean35 = board26.moveRight();
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        board26.setCell((int) (byte) 0, 32, cell39);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell41 = cell8.mergeWith(cell39);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test077");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 1073741824);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int10 = board9.getScore();
        cn.edu.gtiit.game2048.Cell cell13 = board9.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int17 = board16.getScore();
        cn.edu.gtiit.game2048.Cell cell20 = board16.getCell(0, (int) ' ');
        boolean boolean21 = cell20.isEmpty();
        cn.edu.gtiit.game2048.Cell cell22 = cell20.clone();
        cn.edu.gtiit.game2048.Board board25 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int26 = board25.getScore();
        cn.edu.gtiit.game2048.Cell cell29 = board25.getCell(0, (int) ' ');
        boolean boolean30 = cell29.isEmpty();
        cn.edu.gtiit.game2048.Cell cell31 = cell29.clone();
        cn.edu.gtiit.game2048.Cell cell32 = cell31.clone();
        boolean boolean33 = cell20.canMergeWith(cell31);
        boolean boolean34 = cell13.canMergeWith(cell20);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(52, 32, cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 32) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test078");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board4.getCell((int) (short) 100, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 10) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test079");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean9 = cell6.equals((java.lang.Object) (short) 100);
        boolean boolean10 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean14 = board13.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet15 = board13.getEmptyPositions();
        boolean boolean16 = board13.isFull();
        boolean boolean17 = board13.moveRight();
        cn.edu.gtiit.game2048.Cell cell20 = board13.getCell((int) (short) 0, 10);
        boolean boolean21 = cell6.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int25 = board24.getScore();
        cn.edu.gtiit.game2048.Cell cell28 = board24.getCell(0, (int) ' ');
        boolean boolean29 = cell28.isEmpty();
        cn.edu.gtiit.game2048.Cell cell30 = cell28.clone();
        cn.edu.gtiit.game2048.Board board33 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean34 = board33.hasEmptyCells();
        boolean boolean35 = board33.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction36 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean37 = board33.move(direction36);
        boolean boolean38 = cell30.equals((java.lang.Object) boolean37);
        int int39 = cell30.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell40 = cell6.mergeWith(cell30);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + direction36 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction36.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test080");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        int int8 = board2.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board2.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        boolean boolean19 = cell18.isEmpty();
        cn.edu.gtiit.game2048.Cell cell20 = cell18.clone();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean24 = board23.hasEmptyCells();
        boolean boolean25 = board23.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction26 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean27 = board23.move(direction26);
        boolean boolean28 = cell20.equals((java.lang.Object) boolean27);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) -1, (int) (short) 10, cell20);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 10) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertNotNull(positionSet9);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + direction26 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction26.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test081");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        int int13 = board11.getScore();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(board11);
        boolean boolean15 = cell8.equals((java.lang.Object) board11);
        boolean boolean16 = board11.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test082");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, (int) (short) 10);
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test083");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) ' ');
        boolean boolean3 = board2.isLosingBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet4);
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test084");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test085");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        boolean boolean17 = cell16.isEmpty();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        cn.edu.gtiit.game2048.Cell cell19 = cell18.clone();
        int int20 = cell18.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(52, (int) (short) 0, cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 0) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test086");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, (int) ' ');
        int int3 = position2.row();
        int int4 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test087");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean9 = cell6.equals((java.lang.Object) (short) 100);
        boolean boolean10 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean14 = board13.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet15 = board13.getEmptyPositions();
        boolean boolean16 = board13.isFull();
        boolean boolean17 = board13.moveRight();
        cn.edu.gtiit.game2048.Cell cell20 = board13.getCell((int) (short) 0, 10);
        boolean boolean21 = cell6.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int25 = board24.getScore();
        cn.edu.gtiit.game2048.Cell cell28 = board24.getCell(0, (int) ' ');
        boolean boolean29 = cell28.isEmpty();
        cn.edu.gtiit.game2048.Cell cell30 = cell28.clone();
        cn.edu.gtiit.game2048.Board board33 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int34 = board33.getScore();
        cn.edu.gtiit.game2048.Cell cell37 = board33.getCell(0, (int) ' ');
        boolean boolean38 = cell37.isEmpty();
        cn.edu.gtiit.game2048.Cell cell39 = cell37.clone();
        cn.edu.gtiit.game2048.Cell cell40 = cell39.clone();
        boolean boolean41 = cell28.canMergeWith(cell39);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell42 = cell6.mergeWith(cell39);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test088");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test089");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 1, (long) '4');
        java.lang.Class<?> wildcardClass3 = board2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test090");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet3 = board2.getEmptyPositions();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isFull();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        boolean boolean17 = cell16.isEmpty();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        cn.edu.gtiit.game2048.Cell cell19 = cell18.clone();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean23 = board22.hasEmptyCells();
        boolean boolean24 = board22.moveDown();
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Cell cell33 = board29.getCell(0, (int) ' ');
        boolean boolean34 = cell33.isEmpty();
        cn.edu.gtiit.game2048.Board board37 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int38 = board37.getScore();
        cn.edu.gtiit.game2048.Cell cell41 = board37.getCell(0, (int) ' ');
        boolean boolean42 = cell41.isEmpty();
        cn.edu.gtiit.game2048.Cell cell43 = cell41.clone();
        cn.edu.gtiit.game2048.Board board46 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int47 = board46.getScore();
        cn.edu.gtiit.game2048.Cell cell50 = board46.getCell(0, (int) ' ');
        boolean boolean51 = cell50.isEmpty();
        cn.edu.gtiit.game2048.Cell cell52 = cell50.clone();
        cn.edu.gtiit.game2048.Cell cell53 = cell52.clone();
        boolean boolean54 = cell41.canMergeWith(cell52);
        boolean boolean55 = cell33.canMergeWith(cell41);
        board22.setCell((int) (short) 1, (int) ' ', cell41);
        java.lang.String str57 = cell41.toString();
        boolean boolean58 = cell19.canMergeWith(cell41);
        cn.edu.gtiit.game2048.Cell cell59 = cell41.clone();
        cn.edu.gtiit.game2048.Cell cell60 = cell59.clone();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 100, 100, cell60);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "." + "'", str57, ".");
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertNotNull(cell59);
        org.junit.Assert.assertNotNull(cell60);
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test091");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isWinningBoard();
        boolean boolean8 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test092");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean5 = board2.move(direction4);
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test093");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test094");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean9 = cell6.equals((java.lang.Object) (short) 100);
        java.lang.String str10 = cell6.toString();
        int int11 = cell6.getValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test095");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet3 = board2.getEmptyPositions();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.isFull();
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test096");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean13 = board12.hasEmptyCells();
        boolean boolean14 = board12.moveDown();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int20 = board19.getScore();
        cn.edu.gtiit.game2048.Cell cell23 = board19.getCell(0, (int) ' ');
        boolean boolean24 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Board board27 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int28 = board27.getScore();
        cn.edu.gtiit.game2048.Cell cell31 = board27.getCell(0, (int) ' ');
        boolean boolean32 = cell31.isEmpty();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        cn.edu.gtiit.game2048.Board board36 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int37 = board36.getScore();
        cn.edu.gtiit.game2048.Cell cell40 = board36.getCell(0, (int) ' ');
        boolean boolean41 = cell40.isEmpty();
        cn.edu.gtiit.game2048.Cell cell42 = cell40.clone();
        cn.edu.gtiit.game2048.Cell cell43 = cell42.clone();
        boolean boolean44 = cell31.canMergeWith(cell42);
        boolean boolean45 = cell23.canMergeWith(cell31);
        board12.setCell((int) (short) 1, (int) ' ', cell31);
        java.lang.String str47 = cell31.toString();
        boolean boolean48 = cell9.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell49 = cell31.clone();
        cn.edu.gtiit.game2048.Board board52 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int53 = board52.getScore();
        cn.edu.gtiit.game2048.Cell cell56 = board52.getCell(0, (int) ' ');
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell57 = cell31.mergeWith(cell56);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + 0 + "'", int53 == 0);
        org.junit.Assert.assertNotNull(cell56);
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test097");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (short) 100);
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test098");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(52, 1);
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test099");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (short) 0);
        java.lang.String str13 = position12.toString();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int17 = board16.getScore();
        cn.edu.gtiit.game2048.Cell cell20 = board16.getCell(0, (int) ' ');
        boolean boolean21 = cell20.isEmpty();
        boolean boolean22 = position12.equals((java.lang.Object) boolean21);
        boolean boolean23 = position2.equals((java.lang.Object) boolean22);
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int27 = board26.getScore();
        cn.edu.gtiit.game2048.Cell cell30 = board26.getCell(0, (int) ' ');
        boolean boolean31 = cell30.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        cn.edu.gtiit.game2048.Cell cell33 = cell32.clone();
        java.lang.String str34 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell35 = cell32.clone();
        java.lang.Object obj36 = null;
        boolean boolean37 = cell32.equals(obj36);
        java.lang.String str38 = cell32.toString();
        boolean boolean39 = position2.equals((java.lang.Object) str38);
        java.lang.String str40 = position2.toString();
        int int41 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "(0, 0)" + "'", str13, "(0, 0)");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "(-1, 100)" + "'", str40, "(-1, 100)");
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + (-1) + "'", int41 == (-1));
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test100");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test101");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board12);
        boolean boolean18 = board12.isFull();
        boolean boolean19 = board12.isWinningBoard();
        boolean boolean20 = position2.equals((java.lang.Object) board12);
        cn.edu.gtiit.game2048.Cell cell23 = board12.getCell((int) (byte) 10, 1);
        boolean boolean24 = board12.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test102");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        boolean boolean17 = cell16.isEmpty();
        boolean boolean19 = cell16.equals((java.lang.Object) (short) 100);
        boolean boolean20 = cell16.isEmpty();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean24 = board23.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet25 = board23.getEmptyPositions();
        boolean boolean26 = board23.isFull();
        boolean boolean27 = board23.moveRight();
        cn.edu.gtiit.game2048.Cell cell30 = board23.getCell((int) (short) 0, 10);
        boolean boolean31 = cell16.canMergeWith(cell30);
        int int32 = cell16.getValue();
        java.lang.String str33 = cell16.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell34 = cell9.mergeWith(cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(positionSet25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test103");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test104");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) -1, (long) 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test105");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 1);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 1)" + "'", str3, "(-1, 1)");
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test106");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board12);
        boolean boolean18 = board12.isFull();
        boolean boolean19 = board12.isWinningBoard();
        boolean boolean20 = position2.equals((java.lang.Object) board12);
        int int21 = position2.col();
        int int22 = position2.col();
        int int23 = position2.row();
        int int24 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 100 + "'", int21 == 100);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 100 + "'", int22 == 100);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test107");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean9 = cell6.equals((java.lang.Object) (short) 100);
        java.lang.String str10 = cell6.toString();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean14 = board13.hasEmptyCells();
        boolean boolean15 = board13.addRandomTile();
        boolean boolean16 = cell6.equals((java.lang.Object) board13);
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board13);
        boolean boolean18 = board17.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test108");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) ' ', (int) (byte) 1);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(32, 1)" + "'", str3, "(32, 1)");
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test109");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, 0L);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test110");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', 10L);
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test111");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isWinningBoard();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int16 = board15.getScore();
        cn.edu.gtiit.game2048.Cell cell19 = board15.getCell(0, (int) ' ');
        boolean boolean20 = cell19.isEmpty();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int25 = board24.getScore();
        cn.edu.gtiit.game2048.Cell cell28 = board24.getCell(0, (int) ' ');
        boolean boolean29 = cell28.isEmpty();
        cn.edu.gtiit.game2048.Cell cell30 = cell28.clone();
        cn.edu.gtiit.game2048.Cell cell31 = cell30.clone();
        boolean boolean32 = cell19.canMergeWith(cell30);
        boolean boolean33 = cell30.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board9.setCell((int) '4', 0, cell30);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 0) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test112");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell12 = board9.getCell((int) '4', (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 97) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test113");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test114");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean6 = board2.equals((java.lang.Object) (byte) 0);
        boolean boolean7 = board2.moveRight();
        int int8 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test115");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.moveRight();
        boolean boolean11 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board(board14);
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board(board19);
        boolean boolean22 = board20.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet23 = board20.getEmptyPositions();
        boolean boolean24 = board2.equals((java.lang.Object) board20);
        java.lang.Class<?> wildcardClass25 = board20.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(positionSet23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test116");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean5 = board2.move(direction4);
        boolean boolean7 = board2.equals((java.lang.Object) (-1L));
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test117");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet5 = board2.getEmptyPositions();
        int int6 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test118");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveLeft();
        int int10 = board2.getSize();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int14 = board13.getScore();
        cn.edu.gtiit.game2048.Cell cell17 = board13.getCell(0, (int) ' ');
        boolean boolean18 = cell17.isEmpty();
        cn.edu.gtiit.game2048.Cell cell19 = cell17.clone();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int23 = board22.getScore();
        cn.edu.gtiit.game2048.Cell cell26 = board22.getCell(0, (int) ' ');
        boolean boolean27 = cell26.isEmpty();
        cn.edu.gtiit.game2048.Cell cell28 = cell26.clone();
        cn.edu.gtiit.game2048.Cell cell29 = cell28.clone();
        boolean boolean30 = cell17.canMergeWith(cell28);
        boolean boolean31 = cell17.isEmpty();
        boolean boolean32 = board2.equals((java.lang.Object) boolean31);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test119");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        java.lang.String str7 = cell6.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test120");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int12 = board11.getScore();
        cn.edu.gtiit.game2048.Cell cell15 = board11.getCell(0, (int) ' ');
        boolean boolean16 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        boolean boolean19 = cell6.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int23 = board22.getScore();
        cn.edu.gtiit.game2048.Cell cell26 = board22.getCell(0, (int) ' ');
        boolean boolean27 = cell26.isEmpty();
        cn.edu.gtiit.game2048.Cell cell28 = cell26.clone();
        cn.edu.gtiit.game2048.Cell cell29 = cell28.clone();
        java.lang.String str30 = cell28.toString();
        cn.edu.gtiit.game2048.Cell cell31 = cell28.clone();
        java.lang.Object obj32 = null;
        boolean boolean33 = cell28.equals(obj32);
        java.lang.String str34 = cell28.toString();
        int int35 = cell28.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell36 = cell6.mergeWith(cell28);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test121");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) '#');
        cn.edu.gtiit.game2048.Cell cell5 = board2.getCell(1, 0);
        boolean boolean6 = board2.hasEmptyCells();
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test122");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test123");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        int int10 = position2.row();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean14 = board13.hasEmptyCells();
        boolean boolean15 = board13.addRandomTile();
        int int16 = board13.getScore();
        boolean boolean17 = position2.equals((java.lang.Object) int16);
        int int18 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 100 + "'", int18 == 100);
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test124");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean13 = board12.hasEmptyCells();
        boolean boolean14 = board12.moveDown();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int20 = board19.getScore();
        cn.edu.gtiit.game2048.Cell cell23 = board19.getCell(0, (int) ' ');
        boolean boolean24 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Board board27 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int28 = board27.getScore();
        cn.edu.gtiit.game2048.Cell cell31 = board27.getCell(0, (int) ' ');
        boolean boolean32 = cell31.isEmpty();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        cn.edu.gtiit.game2048.Board board36 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int37 = board36.getScore();
        cn.edu.gtiit.game2048.Cell cell40 = board36.getCell(0, (int) ' ');
        boolean boolean41 = cell40.isEmpty();
        cn.edu.gtiit.game2048.Cell cell42 = cell40.clone();
        cn.edu.gtiit.game2048.Cell cell43 = cell42.clone();
        boolean boolean44 = cell31.canMergeWith(cell42);
        boolean boolean45 = cell23.canMergeWith(cell31);
        board12.setCell((int) (short) 1, (int) ' ', cell31);
        java.lang.String str47 = cell31.toString();
        boolean boolean48 = cell9.canMergeWith(cell31);
        int int49 = cell9.getValue();
        cn.edu.gtiit.game2048.Cell cell50 = null;
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell51 = cell9.mergeWith(cell50);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 0 + "'", int49 == 0);
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test125");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean6 = board2.equals((java.lang.Object) (byte) 0);
        boolean boolean7 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test126");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int7 = board6.getScore();
        cn.edu.gtiit.game2048.Cell cell10 = board6.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean12 = board6.moveRight();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean16 = board15.hasEmptyCells();
        boolean boolean17 = board15.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction18 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean19 = board15.move(direction18);
        boolean boolean20 = board6.move(direction18);
        boolean boolean21 = board2.move(direction18);
        boolean boolean22 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + direction18 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction18.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test127");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((-1), (long) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test128");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        java.lang.Object obj8 = null;
        boolean boolean9 = board7.equals(obj8);
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        boolean boolean19 = cell18.isEmpty();
        cn.edu.gtiit.game2048.Cell cell20 = cell18.clone();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int24 = board23.getScore();
        cn.edu.gtiit.game2048.Cell cell27 = board23.getCell(0, (int) ' ');
        boolean boolean28 = cell27.isEmpty();
        cn.edu.gtiit.game2048.Cell cell29 = cell27.clone();
        cn.edu.gtiit.game2048.Cell cell30 = cell29.clone();
        boolean boolean31 = cell18.canMergeWith(cell29);
        boolean boolean32 = cell18.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board7.setCell(1073741824, (int) '4', cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, 52) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test129");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board12);
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board17);
        boolean boolean20 = board18.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet21 = board18.getEmptyPositions();
        boolean boolean22 = position2.equals((java.lang.Object) positionSet21);
        int int23 = position2.col();
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int27 = board26.getScore();
        cn.edu.gtiit.game2048.Cell cell30 = board26.getCell(0, (int) ' ');
        boolean boolean31 = cell30.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        cn.edu.gtiit.game2048.Cell cell33 = cell32.clone();
        java.lang.String str34 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell35 = cell32.clone();
        java.lang.Object obj36 = null;
        boolean boolean37 = cell32.equals(obj36);
        cn.edu.gtiit.game2048.Cell cell38 = cell32.clone();
        java.lang.String str39 = cell38.toString();
        boolean boolean40 = position2.equals((java.lang.Object) cell38);
        cn.edu.gtiit.game2048.Cell cell41 = cell38.clone();
        cn.edu.gtiit.game2048.Board board44 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int45 = board44.getScore();
        cn.edu.gtiit.game2048.Cell cell48 = board44.getCell(0, (int) ' ');
        boolean boolean49 = cell48.isEmpty();
        cn.edu.gtiit.game2048.Cell cell50 = cell48.clone();
        cn.edu.gtiit.game2048.Cell cell51 = cell50.clone();
        cn.edu.gtiit.game2048.Board board54 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean55 = board54.hasEmptyCells();
        boolean boolean56 = board54.moveDown();
        cn.edu.gtiit.game2048.Board board61 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int62 = board61.getScore();
        cn.edu.gtiit.game2048.Cell cell65 = board61.getCell(0, (int) ' ');
        boolean boolean66 = cell65.isEmpty();
        cn.edu.gtiit.game2048.Board board69 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int70 = board69.getScore();
        cn.edu.gtiit.game2048.Cell cell73 = board69.getCell(0, (int) ' ');
        boolean boolean74 = cell73.isEmpty();
        cn.edu.gtiit.game2048.Cell cell75 = cell73.clone();
        cn.edu.gtiit.game2048.Board board78 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int79 = board78.getScore();
        cn.edu.gtiit.game2048.Cell cell82 = board78.getCell(0, (int) ' ');
        boolean boolean83 = cell82.isEmpty();
        cn.edu.gtiit.game2048.Cell cell84 = cell82.clone();
        cn.edu.gtiit.game2048.Cell cell85 = cell84.clone();
        boolean boolean86 = cell73.canMergeWith(cell84);
        boolean boolean87 = cell65.canMergeWith(cell73);
        board54.setCell((int) (short) 1, (int) ' ', cell73);
        java.lang.String str89 = cell73.toString();
        boolean boolean90 = cell51.canMergeWith(cell73);
        cn.edu.gtiit.game2048.Cell cell91 = cell73.clone();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell92 = cell41.mergeWith(cell73);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(positionSet21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 100 + "'", int23 == 100);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 0 + "'", int45 == 0);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + true + "'", boolean55 == true);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 0 + "'", int62 == 0);
        org.junit.Assert.assertNotNull(cell65);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertTrue("'" + int70 + "' != '" + 0 + "'", int70 == 0);
        org.junit.Assert.assertNotNull(cell73);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + true + "'", boolean74 == true);
        org.junit.Assert.assertNotNull(cell75);
        org.junit.Assert.assertTrue("'" + int79 + "' != '" + 0 + "'", int79 == 0);
        org.junit.Assert.assertNotNull(cell82);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + true + "'", boolean83 == true);
        org.junit.Assert.assertNotNull(cell84);
        org.junit.Assert.assertNotNull(cell85);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + false + "'", boolean86 == false);
        org.junit.Assert.assertTrue("'" + boolean87 + "' != '" + false + "'", boolean87 == false);
        org.junit.Assert.assertEquals("'" + str89 + "' != '" + "." + "'", str89, ".");
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + false + "'", boolean90 == false);
        org.junit.Assert.assertNotNull(cell91);
    }

    @Test
    public void test130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test130");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (short) 0);
        java.lang.String str13 = position12.toString();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int17 = board16.getScore();
        cn.edu.gtiit.game2048.Cell cell20 = board16.getCell(0, (int) ' ');
        boolean boolean21 = cell20.isEmpty();
        boolean boolean22 = position12.equals((java.lang.Object) boolean21);
        boolean boolean23 = position2.equals((java.lang.Object) boolean22);
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int27 = board26.getScore();
        cn.edu.gtiit.game2048.Cell cell30 = board26.getCell(0, (int) ' ');
        boolean boolean31 = cell30.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        cn.edu.gtiit.game2048.Cell cell33 = cell32.clone();
        java.lang.String str34 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell35 = cell32.clone();
        java.lang.Object obj36 = null;
        boolean boolean37 = cell32.equals(obj36);
        java.lang.String str38 = cell32.toString();
        boolean boolean39 = position2.equals((java.lang.Object) str38);
        int int40 = position2.col();
        int int41 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "(0, 0)" + "'", str13, "(0, 0)");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 100 + "'", int40 == 100);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 100 + "'", int41 == 100);
    }

    @Test
    public void test131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test131");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        java.lang.Class<?> wildcardClass5 = board2.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test132");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        boolean boolean13 = board11.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board11.move(direction14);
        boolean boolean16 = cell8.equals((java.lang.Object) boolean15);
        int int17 = cell8.getValue();
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean21 = board20.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet22 = board20.getEmptyPositions();
        boolean boolean23 = board20.isFull();
        boolean boolean24 = board20.moveRight();
        cn.edu.gtiit.game2048.Cell cell27 = board20.getCell((int) (short) 0, 10);
        boolean boolean28 = board20.addRandomTile();
        cn.edu.gtiit.game2048.Board board33 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int34 = board33.getScore();
        cn.edu.gtiit.game2048.Cell cell37 = board33.getCell(0, (int) ' ');
        boolean boolean38 = cell37.isEmpty();
        cn.edu.gtiit.game2048.Cell cell39 = cell37.clone();
        cn.edu.gtiit.game2048.Cell cell40 = cell39.clone();
        board20.setCell((int) ' ', 3, cell40);
        java.lang.String str42 = cell40.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell43 = cell8.mergeWith(cell40);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(positionSet22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
    }

    @Test
    public void test133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test133");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean5 = board2.move(direction4);
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean13 = board12.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet14 = board12.getEmptyPositions();
        boolean boolean15 = board12.isFull();
        boolean boolean16 = board12.moveRight();
        cn.edu.gtiit.game2048.Cell cell19 = board12.getCell((int) (short) 0, 10);
        boolean boolean20 = board12.addRandomTile();
        cn.edu.gtiit.game2048.Board board25 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int26 = board25.getScore();
        cn.edu.gtiit.game2048.Cell cell29 = board25.getCell(0, (int) ' ');
        boolean boolean30 = cell29.isEmpty();
        cn.edu.gtiit.game2048.Cell cell31 = cell29.clone();
        cn.edu.gtiit.game2048.Cell cell32 = cell31.clone();
        board12.setCell((int) ' ', 3, cell32);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1073741824, (int) (short) 10, cell32);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, 10) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(positionSet14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertNotNull(cell32);
    }

    @Test
    public void test134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test134");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getScore();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int14 = board13.getScore();
        cn.edu.gtiit.game2048.Cell cell17 = board13.getCell(0, (int) ' ');
        boolean boolean18 = cell17.isEmpty();
        cn.edu.gtiit.game2048.Cell cell19 = cell17.clone();
        cn.edu.gtiit.game2048.Cell cell20 = cell19.clone();
        java.lang.String str21 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell22 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell23 = cell22.clone();
        int int24 = cell23.getValue();
        boolean boolean25 = board9.equals((java.lang.Object) cell23);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test135");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        boolean boolean12 = board8.addRandomTile();
        int int13 = board8.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test136");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test137");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean9 = cell6.equals((java.lang.Object) (short) 100);
        boolean boolean10 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean14 = board13.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet15 = board13.getEmptyPositions();
        boolean boolean16 = board13.isFull();
        boolean boolean17 = board13.moveRight();
        cn.edu.gtiit.game2048.Cell cell20 = board13.getCell((int) (short) 0, 10);
        boolean boolean21 = cell6.canMergeWith(cell20);
        int int22 = cell6.getValue();
        java.lang.String str23 = cell6.toString();
        java.lang.String str24 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell25 = cell6.clone();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertNotNull(cell25);
    }

    @Test
    public void test138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test138");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean3 = board2.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(1, 1073741824);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 1073741824) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test139");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test140");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        int int10 = board2.getSize();
        boolean boolean12 = board2.equals((java.lang.Object) 100L);
        int int13 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test141");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((-1), (int) (short) 0);
    }

    @Test
    public void test142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test142");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (short) 0);
        boolean boolean4 = position2.equals((java.lang.Object) 0.0f);
        int int5 = position2.row();
        int int6 = position2.col();
        int int7 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test143");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board2.getScore();
        boolean boolean11 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        board2.setCell((int) (byte) 0, 32, cell15);
        java.lang.Class<?> wildcardClass17 = cell15.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test144");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet3 = board2.getEmptyPositions();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test145");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        boolean boolean5 = board2.equals((java.lang.Object) (byte) -1);
        boolean boolean6 = board2.isFull();
        java.lang.Class<?> wildcardClass7 = board2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test146");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean8 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell9 = null;
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = cell6.mergeWith(cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test147");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        boolean boolean13 = board11.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board11.move(direction14);
        boolean boolean16 = board2.move(direction14);
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean22 = board21.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet23 = board21.getEmptyPositions();
        boolean boolean24 = board21.isFull();
        boolean boolean25 = board21.moveRight();
        cn.edu.gtiit.game2048.Cell cell28 = board21.getCell((int) (short) 0, 10);
        board2.setCell(2, 10, cell28);
        cn.edu.gtiit.game2048.Board board32 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int33 = board32.getScore();
        cn.edu.gtiit.game2048.Cell cell36 = board32.getCell(0, (int) ' ');
        boolean boolean37 = cell36.isEmpty();
        cn.edu.gtiit.game2048.Board board40 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int41 = board40.getScore();
        cn.edu.gtiit.game2048.Cell cell44 = board40.getCell(0, (int) ' ');
        boolean boolean45 = cell44.isEmpty();
        cn.edu.gtiit.game2048.Cell cell46 = cell44.clone();
        cn.edu.gtiit.game2048.Board board49 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int50 = board49.getScore();
        cn.edu.gtiit.game2048.Cell cell53 = board49.getCell(0, (int) ' ');
        boolean boolean54 = cell53.isEmpty();
        cn.edu.gtiit.game2048.Cell cell55 = cell53.clone();
        cn.edu.gtiit.game2048.Cell cell56 = cell55.clone();
        boolean boolean57 = cell44.canMergeWith(cell55);
        boolean boolean58 = cell36.canMergeWith(cell44);
        int int59 = cell44.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell60 = cell28.mergeWith(cell44);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(positionSet23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 0 + "'", int41 == 0);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertTrue("'" + int50 + "' != '" + 0 + "'", int50 == 0);
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertNotNull(cell55);
        org.junit.Assert.assertNotNull(cell56);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 0 + "'", int59 == 0);
    }

    @Test
    public void test148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test148");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) ' ');
    }

    @Test
    public void test149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test149");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board(board14);
        boolean boolean20 = board14.moveRight();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean24 = board23.hasEmptyCells();
        boolean boolean25 = board23.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction26 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean27 = board23.move(direction26);
        boolean boolean28 = board14.move(direction26);
        boolean boolean29 = board11.move(direction26);
        boolean boolean30 = board8.move(direction26);
        boolean boolean31 = board8.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + direction26 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction26.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test150");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 10, (int) (byte) 1);
        int int3 = position2.row();
        int int4 = position2.col();
        int int5 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
    }

    @Test
    public void test151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test151");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 52");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test152");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet3 = board2.getEmptyPositions();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isFull();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.addRandomTile();
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test153");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean9 = cell6.equals((java.lang.Object) (short) 100);
        boolean boolean10 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean14 = board13.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet15 = board13.getEmptyPositions();
        boolean boolean16 = board13.isFull();
        boolean boolean17 = board13.moveRight();
        cn.edu.gtiit.game2048.Cell cell20 = board13.getCell((int) (short) 0, 10);
        boolean boolean21 = cell6.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell22 = cell20.clone();
        cn.edu.gtiit.game2048.Board board25 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int26 = board25.getScore();
        cn.edu.gtiit.game2048.Cell cell29 = board25.getCell(0, (int) ' ');
        boolean boolean30 = cell29.isEmpty();
        cn.edu.gtiit.game2048.Cell cell31 = cell29.clone();
        boolean boolean32 = cell22.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Board board35 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int36 = board35.getScore();
        cn.edu.gtiit.game2048.Cell cell39 = board35.getCell(0, (int) ' ');
        boolean boolean40 = cell39.isEmpty();
        boolean boolean42 = cell39.equals((java.lang.Object) (short) 100);
        boolean boolean43 = cell39.isEmpty();
        cn.edu.gtiit.game2048.Board board46 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean47 = board46.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet48 = board46.getEmptyPositions();
        boolean boolean49 = board46.isFull();
        boolean boolean50 = board46.moveRight();
        cn.edu.gtiit.game2048.Cell cell53 = board46.getCell((int) (short) 0, 10);
        boolean boolean54 = cell39.canMergeWith(cell53);
        java.lang.String str55 = cell53.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell56 = cell31.mergeWith(cell53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 0 + "'", int36 == 0);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertNotNull(positionSet48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "." + "'", str55, ".");
    }

    @Test
    public void test154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test154");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int12 = board11.getScore();
        cn.edu.gtiit.game2048.Cell cell15 = board11.getCell(0, (int) ' ');
        boolean boolean16 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        boolean boolean19 = cell6.canMergeWith(cell17);
        boolean boolean20 = cell17.isEmpty();
        cn.edu.gtiit.game2048.Cell cell21 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Board board25 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean26 = board25.hasEmptyCells();
        boolean boolean27 = board25.moveDown();
        cn.edu.gtiit.game2048.Board board32 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int33 = board32.getScore();
        cn.edu.gtiit.game2048.Cell cell36 = board32.getCell(0, (int) ' ');
        boolean boolean37 = cell36.isEmpty();
        cn.edu.gtiit.game2048.Board board40 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int41 = board40.getScore();
        cn.edu.gtiit.game2048.Cell cell44 = board40.getCell(0, (int) ' ');
        boolean boolean45 = cell44.isEmpty();
        cn.edu.gtiit.game2048.Cell cell46 = cell44.clone();
        cn.edu.gtiit.game2048.Board board49 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int50 = board49.getScore();
        cn.edu.gtiit.game2048.Cell cell53 = board49.getCell(0, (int) ' ');
        boolean boolean54 = cell53.isEmpty();
        cn.edu.gtiit.game2048.Cell cell55 = cell53.clone();
        cn.edu.gtiit.game2048.Cell cell56 = cell55.clone();
        boolean boolean57 = cell44.canMergeWith(cell55);
        boolean boolean58 = cell36.canMergeWith(cell44);
        board25.setCell((int) (short) 1, (int) ' ', cell44);
        boolean boolean60 = cell21.canMergeWith(cell44);
        boolean boolean61 = cell17.canMergeWith(cell21);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 0 + "'", int41 == 0);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertTrue("'" + int50 + "' != '" + 0 + "'", int50 == 0);
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertNotNull(cell55);
        org.junit.Assert.assertNotNull(cell56);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
    }

    @Test
    public void test155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test155");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        boolean boolean10 = cell9.isEmpty();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int14 = board13.getScore();
        cn.edu.gtiit.game2048.Cell cell17 = board13.getCell(0, (int) ' ');
        boolean boolean18 = cell17.isEmpty();
        boolean boolean20 = cell17.equals((java.lang.Object) (short) 100);
        boolean boolean21 = cell17.isEmpty();
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean25 = board24.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet26 = board24.getEmptyPositions();
        boolean boolean27 = board24.isFull();
        boolean boolean28 = board24.moveRight();
        cn.edu.gtiit.game2048.Cell cell31 = board24.getCell((int) (short) 0, 10);
        boolean boolean32 = cell17.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        cn.edu.gtiit.game2048.Board board36 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int37 = board36.getScore();
        cn.edu.gtiit.game2048.Cell cell40 = board36.getCell(0, (int) ' ');
        boolean boolean41 = cell40.isEmpty();
        cn.edu.gtiit.game2048.Cell cell42 = cell40.clone();
        boolean boolean43 = cell33.canMergeWith(cell42);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell44 = cell9.mergeWith(cell42);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(positionSet26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
    }

    @Test
    public void test156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test156");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, (int) ' ');
        int int3 = position2.row();
        java.lang.String str4 = position2.toString();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board7.getEmptyPositions();
        boolean boolean10 = board7.isFull();
        boolean boolean11 = board7.moveRight();
        cn.edu.gtiit.game2048.Cell cell14 = board7.getCell((int) (short) 0, 10);
        int int15 = board7.getScore();
        boolean boolean16 = position2.equals((java.lang.Object) int15);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(0, 32)" + "'", str4, "(0, 32)");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(positionSet9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test157");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.moveLeft();
        boolean boolean11 = board2.moveUp();
        int int12 = board2.getMaxValue();
        int int13 = board2.getSize();
        boolean boolean14 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test158");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int12 = board11.getScore();
        cn.edu.gtiit.game2048.Cell cell15 = board11.getCell(0, (int) ' ');
        boolean boolean16 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        boolean boolean19 = cell6.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Cell cell20 = cell17.clone();
        java.lang.String str21 = cell17.toString();
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int25 = board24.getScore();
        cn.edu.gtiit.game2048.Cell cell28 = board24.getCell(0, (int) ' ');
        boolean boolean29 = cell28.isEmpty();
        boolean boolean31 = cell28.equals((java.lang.Object) (short) 100);
        boolean boolean32 = cell28.isEmpty();
        cn.edu.gtiit.game2048.Board board35 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean36 = board35.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet37 = board35.getEmptyPositions();
        boolean boolean38 = board35.isFull();
        boolean boolean39 = board35.moveRight();
        cn.edu.gtiit.game2048.Cell cell42 = board35.getCell((int) (short) 0, 10);
        boolean boolean43 = cell28.canMergeWith(cell42);
        cn.edu.gtiit.game2048.Cell cell44 = cell42.clone();
        cn.edu.gtiit.game2048.Board board47 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int48 = board47.getScore();
        cn.edu.gtiit.game2048.Cell cell51 = board47.getCell(0, (int) ' ');
        boolean boolean52 = cell51.isEmpty();
        cn.edu.gtiit.game2048.Cell cell53 = cell51.clone();
        boolean boolean54 = cell44.canMergeWith(cell53);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell55 = cell17.mergeWith(cell53);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(positionSet37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + 0 + "'", int48 == 0);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
    }

    @Test
    public void test159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test159");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        boolean boolean13 = board11.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board11.move(direction14);
        boolean boolean16 = board2.move(direction14);
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean22 = board21.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet23 = board21.getEmptyPositions();
        boolean boolean24 = board21.isFull();
        boolean boolean25 = board21.moveRight();
        cn.edu.gtiit.game2048.Cell cell28 = board21.getCell((int) (short) 0, 10);
        board2.setCell(2, 10, cell28);
        boolean boolean30 = cell28.isEmpty();
        cn.edu.gtiit.game2048.Board board33 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int34 = board33.getScore();
        cn.edu.gtiit.game2048.Cell cell37 = board33.getCell(0, (int) ' ');
        boolean boolean38 = cell37.isEmpty();
        cn.edu.gtiit.game2048.Cell cell39 = cell37.clone();
        cn.edu.gtiit.game2048.Cell cell40 = cell39.clone();
        cn.edu.gtiit.game2048.Board board43 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean44 = board43.hasEmptyCells();
        boolean boolean45 = board43.moveDown();
        cn.edu.gtiit.game2048.Board board50 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int51 = board50.getScore();
        cn.edu.gtiit.game2048.Cell cell54 = board50.getCell(0, (int) ' ');
        boolean boolean55 = cell54.isEmpty();
        cn.edu.gtiit.game2048.Board board58 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int59 = board58.getScore();
        cn.edu.gtiit.game2048.Cell cell62 = board58.getCell(0, (int) ' ');
        boolean boolean63 = cell62.isEmpty();
        cn.edu.gtiit.game2048.Cell cell64 = cell62.clone();
        cn.edu.gtiit.game2048.Board board67 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int68 = board67.getScore();
        cn.edu.gtiit.game2048.Cell cell71 = board67.getCell(0, (int) ' ');
        boolean boolean72 = cell71.isEmpty();
        cn.edu.gtiit.game2048.Cell cell73 = cell71.clone();
        cn.edu.gtiit.game2048.Cell cell74 = cell73.clone();
        boolean boolean75 = cell62.canMergeWith(cell73);
        boolean boolean76 = cell54.canMergeWith(cell62);
        board43.setCell((int) (short) 1, (int) ' ', cell62);
        java.lang.String str78 = cell62.toString();
        boolean boolean79 = cell40.canMergeWith(cell62);
        cn.edu.gtiit.game2048.Cell cell80 = cell62.clone();
        cn.edu.gtiit.game2048.Cell cell81 = cell80.clone();
        boolean boolean82 = cell28.canMergeWith(cell81);
        cn.edu.gtiit.game2048.Board board85 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int86 = board85.getScore();
        cn.edu.gtiit.game2048.Cell cell89 = board85.getCell(0, (int) ' ');
        boolean boolean90 = cell89.isEmpty();
        boolean boolean92 = cell89.equals((java.lang.Object) (short) 100);
        boolean boolean93 = cell81.equals((java.lang.Object) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(positionSet23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + int51 + "' != '" + 0 + "'", int51 == 0);
        org.junit.Assert.assertNotNull(cell54);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + true + "'", boolean55 == true);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 0 + "'", int59 == 0);
        org.junit.Assert.assertNotNull(cell62);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertNotNull(cell64);
        org.junit.Assert.assertTrue("'" + int68 + "' != '" + 0 + "'", int68 == 0);
        org.junit.Assert.assertNotNull(cell71);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + true + "'", boolean72 == true);
        org.junit.Assert.assertNotNull(cell73);
        org.junit.Assert.assertNotNull(cell74);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertEquals("'" + str78 + "' != '" + "." + "'", str78, ".");
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertNotNull(cell80);
        org.junit.Assert.assertNotNull(cell81);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
        org.junit.Assert.assertTrue("'" + int86 + "' != '" + 0 + "'", int86 == 0);
        org.junit.Assert.assertNotNull(cell89);
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + true + "'", boolean90 == true);
        org.junit.Assert.assertTrue("'" + boolean92 + "' != '" + false + "'", boolean92 == false);
        org.junit.Assert.assertTrue("'" + boolean93 + "' != '" + false + "'", boolean93 == false);
    }

    @Test
    public void test160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test160");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test161");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean9 = board8.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet10 = board8.getEmptyPositions();
        boolean boolean11 = board8.isFull();
        boolean boolean12 = board8.moveRight();
        cn.edu.gtiit.game2048.Cell cell15 = board8.getCell((int) (short) 0, 10);
        boolean boolean16 = board8.moveRight();
        boolean boolean17 = board8.isWinningBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet18 = board8.getEmptyPositions();
        boolean boolean19 = board8.isLosingBoard();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean23 = board22.hasEmptyCells();
        int int24 = board22.getScore();
        cn.edu.gtiit.game2048.Board board25 = new cn.edu.gtiit.game2048.Board(board22);
        cn.edu.gtiit.game2048.Board board28 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean29 = board28.hasEmptyCells();
        boolean boolean30 = board28.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction31 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean32 = board28.move(direction31);
        boolean boolean33 = board22.move(direction31);
        boolean boolean34 = board8.move(direction31);
        boolean boolean35 = board5.move(direction31);
        int int36 = board5.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(positionSet10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(positionSet18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + direction31 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction31.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 0 + "'", int36 == 0);
    }

    @Test
    public void test162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test162");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean9 = board8.hasEmptyCells();
        boolean boolean10 = board8.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean12 = board8.move(direction11);
        boolean boolean13 = board2.move(direction11);
        boolean boolean14 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test163");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.moveLeft();
        int int6 = board2.getSize();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int12 = board11.getScore();
        cn.edu.gtiit.game2048.Cell cell15 = board11.getCell(0, (int) ' ');
        boolean boolean16 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        java.lang.String str19 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell20 = cell17.clone();
        cn.edu.gtiit.game2048.Cell cell21 = cell20.clone();
        int int22 = cell21.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(32, (int) '4', cell21);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 52) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
    }

    @Test
    public void test164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test164");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) ' ', (int) (byte) 1);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        int int5 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(32, 1)" + "'", str4, "(32, 1)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
    }

    @Test
    public void test165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test165");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) ' ', (int) ' ');
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        boolean boolean17 = cell16.isEmpty();
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int21 = board20.getScore();
        cn.edu.gtiit.game2048.Cell cell24 = board20.getCell(0, (int) ' ');
        boolean boolean25 = cell24.isEmpty();
        cn.edu.gtiit.game2048.Cell cell26 = cell24.clone();
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Cell cell33 = board29.getCell(0, (int) ' ');
        boolean boolean34 = cell33.isEmpty();
        cn.edu.gtiit.game2048.Cell cell35 = cell33.clone();
        cn.edu.gtiit.game2048.Cell cell36 = cell35.clone();
        boolean boolean37 = cell24.canMergeWith(cell35);
        boolean boolean38 = cell16.canMergeWith(cell24);
        boolean boolean40 = cell16.equals((java.lang.Object) "(0, 32)");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell41 = cell9.mergeWith(cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test166");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (short) 0);
        java.lang.String str13 = position12.toString();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int17 = board16.getScore();
        cn.edu.gtiit.game2048.Cell cell20 = board16.getCell(0, (int) ' ');
        boolean boolean21 = cell20.isEmpty();
        boolean boolean22 = position12.equals((java.lang.Object) boolean21);
        boolean boolean23 = position2.equals((java.lang.Object) boolean22);
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int27 = board26.getScore();
        cn.edu.gtiit.game2048.Cell cell30 = board26.getCell(0, (int) ' ');
        boolean boolean31 = cell30.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        cn.edu.gtiit.game2048.Cell cell33 = cell32.clone();
        java.lang.String str34 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell35 = cell32.clone();
        java.lang.Object obj36 = null;
        boolean boolean37 = cell32.equals(obj36);
        java.lang.String str38 = cell32.toString();
        boolean boolean39 = position2.equals((java.lang.Object) str38);
        int int40 = position2.col();
        int int41 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "(0, 0)" + "'", str13, "(0, 0)");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 100 + "'", int40 == 100);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + (-1) + "'", int41 == (-1));
    }

    @Test
    public void test167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test167");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, 0L);
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
    }

    @Test
    public void test168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test168");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 100)" + "'", str3, "(-1, 100)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(-1, 100)" + "'", str4, "(-1, 100)");
    }

    @Test
    public void test169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test169");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test170");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.moveLeft();
        boolean boolean11 = board2.isLosingBoard();
        boolean boolean12 = board2.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test171");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int16 = board15.getScore();
        cn.edu.gtiit.game2048.Cell cell19 = board15.getCell(0, (int) ' ');
        boolean boolean20 = cell19.isEmpty();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell22 = cell21.clone();
        board2.setCell((int) ' ', 3, cell22);
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean27 = board26.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet28 = board26.getEmptyPositions();
        boolean boolean29 = board26.isFull();
        boolean boolean30 = board26.moveRight();
        cn.edu.gtiit.game2048.Cell cell33 = board26.getCell((int) (short) 0, 10);
        boolean boolean34 = board26.addRandomTile();
        cn.edu.gtiit.game2048.Board board39 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int40 = board39.getScore();
        cn.edu.gtiit.game2048.Cell cell43 = board39.getCell(0, (int) ' ');
        boolean boolean44 = cell43.isEmpty();
        cn.edu.gtiit.game2048.Cell cell45 = cell43.clone();
        cn.edu.gtiit.game2048.Cell cell46 = cell45.clone();
        board26.setCell((int) ' ', 3, cell46);
        boolean boolean48 = cell46.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell49 = cell22.mergeWith(cell46);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(positionSet28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 0 + "'", int40 == 0);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
    }

    @Test
    public void test172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test172");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test173");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 1073741824);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.isLosingBoard();
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test174");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean13 = board12.hasEmptyCells();
        boolean boolean14 = board12.moveDown();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int20 = board19.getScore();
        cn.edu.gtiit.game2048.Cell cell23 = board19.getCell(0, (int) ' ');
        boolean boolean24 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Board board27 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int28 = board27.getScore();
        cn.edu.gtiit.game2048.Cell cell31 = board27.getCell(0, (int) ' ');
        boolean boolean32 = cell31.isEmpty();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        cn.edu.gtiit.game2048.Board board36 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int37 = board36.getScore();
        cn.edu.gtiit.game2048.Cell cell40 = board36.getCell(0, (int) ' ');
        boolean boolean41 = cell40.isEmpty();
        cn.edu.gtiit.game2048.Cell cell42 = cell40.clone();
        cn.edu.gtiit.game2048.Cell cell43 = cell42.clone();
        boolean boolean44 = cell31.canMergeWith(cell42);
        boolean boolean45 = cell23.canMergeWith(cell31);
        board12.setCell((int) (short) 1, (int) ' ', cell31);
        java.lang.String str47 = cell31.toString();
        boolean boolean48 = cell9.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell49 = cell31.clone();
        java.lang.String str50 = cell31.toString();
        int int51 = cell31.getValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertTrue("'" + int51 + "' != '" + 0 + "'", int51 == 0);
    }

    @Test
    public void test175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test175");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        boolean boolean13 = board11.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board11.move(direction14);
        boolean boolean16 = board2.move(direction14);
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean22 = board21.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet23 = board21.getEmptyPositions();
        boolean boolean24 = board21.isFull();
        boolean boolean25 = board21.moveRight();
        cn.edu.gtiit.game2048.Cell cell28 = board21.getCell((int) (short) 0, 10);
        board2.setCell(2, 10, cell28);
        cn.edu.gtiit.game2048.Board board32 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int33 = board32.getScore();
        cn.edu.gtiit.game2048.Cell cell36 = board32.getCell(0, (int) ' ');
        boolean boolean37 = cell36.isEmpty();
        cn.edu.gtiit.game2048.Cell cell38 = cell36.clone();
        cn.edu.gtiit.game2048.Cell cell39 = cell38.clone();
        boolean boolean40 = cell28.canMergeWith(cell39);
        boolean boolean41 = cell28.isEmpty();
        int int42 = cell28.getValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(positionSet23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
    }

    @Test
    public void test176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test176");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, 0L);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet6 = board2.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
    }

    @Test
    public void test177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test177");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean13 = board12.isWinningBoard();
        boolean boolean14 = board12.isFull();
        boolean boolean15 = board12.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test178");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean9 = board8.hasEmptyCells();
        boolean boolean10 = board8.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean12 = board8.move(direction11);
        boolean boolean13 = board2.move(direction11);
        boolean boolean14 = board2.isWinningBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet15 = board2.getEmptyPositions();
        boolean boolean16 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test179");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        int int9 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
    }

    @Test
    public void test180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test180");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        boolean boolean13 = board11.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board11.move(direction14);
        boolean boolean16 = board2.move(direction14);
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean22 = board21.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet23 = board21.getEmptyPositions();
        boolean boolean24 = board21.isFull();
        boolean boolean25 = board21.moveRight();
        cn.edu.gtiit.game2048.Cell cell28 = board21.getCell((int) (short) 0, 10);
        board2.setCell(2, 10, cell28);
        cn.edu.gtiit.game2048.Board board32 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int33 = board32.getScore();
        cn.edu.gtiit.game2048.Cell cell36 = board32.getCell(0, (int) ' ');
        boolean boolean37 = cell36.isEmpty();
        cn.edu.gtiit.game2048.Cell cell38 = cell36.clone();
        cn.edu.gtiit.game2048.Cell cell39 = cell38.clone();
        boolean boolean40 = cell28.canMergeWith(cell39);
        int int41 = cell39.getValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(positionSet23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 0 + "'", int41 == 0);
    }

    @Test
    public void test181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test181");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board8);
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean16 = board15.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet17 = board15.getEmptyPositions();
        boolean boolean18 = board15.isFull();
        boolean boolean19 = board15.moveRight();
        cn.edu.gtiit.game2048.Cell cell22 = board15.getCell((int) (short) 0, 10);
        boolean boolean23 = board15.addRandomTile();
        cn.edu.gtiit.game2048.Board board28 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int29 = board28.getScore();
        cn.edu.gtiit.game2048.Cell cell32 = board28.getCell(0, (int) ' ');
        boolean boolean33 = cell32.isEmpty();
        cn.edu.gtiit.game2048.Cell cell34 = cell32.clone();
        cn.edu.gtiit.game2048.Cell cell35 = cell34.clone();
        board15.setCell((int) ' ', 3, cell35);
        boolean boolean37 = cell35.isEmpty();
        boolean boolean38 = board12.equals((java.lang.Object) cell35);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(positionSet17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
    }

    @Test
    public void test182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test182");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int8 = board7.getScore();
        cn.edu.gtiit.game2048.Cell cell11 = board7.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean13 = board7.isFull();
        boolean boolean14 = position2.equals((java.lang.Object) boolean13);
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int18 = board17.getScore();
        cn.edu.gtiit.game2048.Cell cell21 = board17.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board(board17);
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board(board17);
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Cell cell33 = board29.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board34 = new cn.edu.gtiit.game2048.Board(board29);
        boolean boolean35 = board29.moveRight();
        cn.edu.gtiit.game2048.Board board38 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean39 = board38.hasEmptyCells();
        boolean boolean40 = board38.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction41 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean42 = board38.move(direction41);
        boolean boolean43 = board29.move(direction41);
        boolean boolean44 = board26.move(direction41);
        boolean boolean45 = board23.move(direction41);
        boolean boolean46 = position2.equals((java.lang.Object) direction41);
        int int47 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + direction41 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction41.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 100 + "'", int47 == 100);
    }

    @Test
    public void test183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test183");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean10 = board9.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean12 = board9.move(direction11);
        boolean boolean13 = board2.equals((java.lang.Object) boolean12);
        boolean boolean14 = board2.hasEmptyCells();
        boolean boolean15 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell18 = board2.getCell((int) (short) 100, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test184");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.moveLeft();
        boolean boolean11 = board2.isFull();
        java.lang.Object obj12 = null;
        boolean boolean13 = board2.equals(obj12);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test185");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean9 = cell6.equals((java.lang.Object) (short) 100);
        java.lang.String str10 = cell6.toString();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int14 = board13.getScore();
        cn.edu.gtiit.game2048.Cell cell17 = board13.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int21 = board20.getScore();
        cn.edu.gtiit.game2048.Cell cell24 = board20.getCell(0, (int) ' ');
        boolean boolean25 = cell24.isEmpty();
        cn.edu.gtiit.game2048.Cell cell26 = cell24.clone();
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Cell cell33 = board29.getCell(0, (int) ' ');
        boolean boolean34 = cell33.isEmpty();
        cn.edu.gtiit.game2048.Cell cell35 = cell33.clone();
        cn.edu.gtiit.game2048.Cell cell36 = cell35.clone();
        boolean boolean37 = cell24.canMergeWith(cell35);
        boolean boolean38 = cell17.canMergeWith(cell24);
        java.lang.String str39 = cell17.toString();
        cn.edu.gtiit.game2048.Board board42 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean43 = board42.hasEmptyCells();
        boolean boolean44 = board42.moveUp();
        boolean boolean45 = board42.isWinningBoard();
        boolean boolean46 = cell17.equals((java.lang.Object) boolean45);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell47 = cell6.mergeWith(cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
    }

    @Test
    public void test186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test186");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) ' ', (int) (byte) 10);
    }

    @Test
    public void test187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test187");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean6 = board5.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean8 = board5.move(direction7);
        boolean boolean9 = board2.move(direction7);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell12 = board2.getCell((int) (byte) -1, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 4) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + direction7 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction7.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test188");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        int int6 = board2.getMaxValue();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        int int8 = board2.getMaxValue();
        boolean boolean9 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test189");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell7 = board2.getCell((int) (short) 10, (int) '#');
        boolean boolean8 = cell7.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test190");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell(32, (int) ' ');
        boolean boolean10 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test191");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int8 = board7.getScore();
        cn.edu.gtiit.game2048.Cell cell11 = board7.getCell(0, (int) ' ');
        boolean boolean12 = cell11.isEmpty();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean17 = board16.hasEmptyCells();
        boolean boolean18 = board16.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction19 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean20 = board16.move(direction19);
        boolean boolean21 = cell13.equals((java.lang.Object) boolean20);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(0, (int) (short) 100, cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + direction19 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction19.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test192");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 0, (long) 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test193");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean6 = board5.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean8 = board5.move(direction7);
        boolean boolean9 = board2.move(direction7);
        cn.edu.gtiit.game2048.Cell cell12 = null;
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 1, (int) '4', cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 52) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + direction7 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction7.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test194");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean13 = board12.hasEmptyCells();
        boolean boolean14 = board12.moveDown();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int20 = board19.getScore();
        cn.edu.gtiit.game2048.Cell cell23 = board19.getCell(0, (int) ' ');
        boolean boolean24 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Board board27 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int28 = board27.getScore();
        cn.edu.gtiit.game2048.Cell cell31 = board27.getCell(0, (int) ' ');
        boolean boolean32 = cell31.isEmpty();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        cn.edu.gtiit.game2048.Board board36 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int37 = board36.getScore();
        cn.edu.gtiit.game2048.Cell cell40 = board36.getCell(0, (int) ' ');
        boolean boolean41 = cell40.isEmpty();
        cn.edu.gtiit.game2048.Cell cell42 = cell40.clone();
        cn.edu.gtiit.game2048.Cell cell43 = cell42.clone();
        boolean boolean44 = cell31.canMergeWith(cell42);
        boolean boolean45 = cell23.canMergeWith(cell31);
        board12.setCell((int) (short) 1, (int) ' ', cell31);
        java.lang.String str47 = cell31.toString();
        boolean boolean48 = cell9.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell49 = cell31.clone();
        int int50 = cell49.getValue();
        java.lang.String str51 = cell49.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + int50 + "' != '" + 0 + "'", int50 == 0);
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "." + "'", str51, ".");
    }

    @Test
    public void test195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test195");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board8.hasEmptyCells();
        boolean boolean10 = board8.moveLeft();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int16 = board15.getScore();
        cn.edu.gtiit.game2048.Cell cell19 = board15.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int23 = board22.getScore();
        cn.edu.gtiit.game2048.Cell cell26 = board22.getCell(0, (int) ' ');
        boolean boolean27 = cell26.isEmpty();
        cn.edu.gtiit.game2048.Cell cell28 = cell26.clone();
        cn.edu.gtiit.game2048.Board board31 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int32 = board31.getScore();
        cn.edu.gtiit.game2048.Cell cell35 = board31.getCell(0, (int) ' ');
        boolean boolean36 = cell35.isEmpty();
        cn.edu.gtiit.game2048.Cell cell37 = cell35.clone();
        cn.edu.gtiit.game2048.Cell cell38 = cell37.clone();
        boolean boolean39 = cell26.canMergeWith(cell37);
        boolean boolean40 = cell19.canMergeWith(cell26);
        java.lang.String str41 = cell19.toString();
        cn.edu.gtiit.game2048.Board board44 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean45 = board44.hasEmptyCells();
        boolean boolean46 = board44.moveUp();
        boolean boolean47 = board44.isWinningBoard();
        boolean boolean48 = cell19.equals((java.lang.Object) boolean47);
        board8.setCell((int) (byte) 0, 0, cell19);
        java.lang.Class<?> wildcardClass50 = cell19.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(wildcardClass50);
    }

    @Test
    public void test196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test196");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean6 = board2.equals((java.lang.Object) (byte) 0);
        int int7 = board2.getMaxValue();
        int int8 = board2.getMaxValue();
        boolean boolean9 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean15 = board14.isWinningBoard();
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int21 = board20.getScore();
        cn.edu.gtiit.game2048.Cell cell24 = board20.getCell(0, (int) ' ');
        boolean boolean25 = cell24.isEmpty();
        cn.edu.gtiit.game2048.Cell cell26 = cell24.clone();
        cn.edu.gtiit.game2048.Cell cell27 = cell26.clone();
        java.lang.String str28 = cell26.toString();
        cn.edu.gtiit.game2048.Cell cell29 = cell26.clone();
        cn.edu.gtiit.game2048.Cell cell30 = cell29.clone();
        board14.setCell(1, 10, cell30);
        board2.setCell(1, 4, cell30);
        int int33 = cell30.getValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
    }

    @Test
    public void test197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test197");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean9 = cell6.equals((java.lang.Object) (short) 100);
        java.lang.String str10 = cell6.toString();
        java.lang.String str11 = cell6.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
    }

    @Test
    public void test198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test198");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board8.hasEmptyCells();
        boolean boolean10 = board8.moveLeft();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int16 = board15.getScore();
        cn.edu.gtiit.game2048.Cell cell19 = board15.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int23 = board22.getScore();
        cn.edu.gtiit.game2048.Cell cell26 = board22.getCell(0, (int) ' ');
        boolean boolean27 = cell26.isEmpty();
        cn.edu.gtiit.game2048.Cell cell28 = cell26.clone();
        cn.edu.gtiit.game2048.Board board31 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int32 = board31.getScore();
        cn.edu.gtiit.game2048.Cell cell35 = board31.getCell(0, (int) ' ');
        boolean boolean36 = cell35.isEmpty();
        cn.edu.gtiit.game2048.Cell cell37 = cell35.clone();
        cn.edu.gtiit.game2048.Cell cell38 = cell37.clone();
        boolean boolean39 = cell26.canMergeWith(cell37);
        boolean boolean40 = cell19.canMergeWith(cell26);
        java.lang.String str41 = cell19.toString();
        cn.edu.gtiit.game2048.Board board44 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean45 = board44.hasEmptyCells();
        boolean boolean46 = board44.moveUp();
        boolean boolean47 = board44.isWinningBoard();
        boolean boolean48 = cell19.equals((java.lang.Object) boolean47);
        board8.setCell((int) (byte) 0, 0, cell19);
        cn.edu.gtiit.game2048.Cell cell50 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean51 = cell19.canMergeWith(cell50);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
    }

    @Test
    public void test199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test199");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        boolean boolean8 = board2.moveRight();
        int int9 = board2.getScore();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell12 = board2.getCell(0, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 52) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test200");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        boolean boolean9 = cell8.isEmpty();
        boolean boolean10 = cell8.isEmpty();
        boolean boolean11 = cell8.isEmpty();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test201");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean10 = board9.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean12 = board9.move(direction11);
        boolean boolean13 = board2.equals((java.lang.Object) boolean12);
        boolean boolean14 = board2.hasEmptyCells();
        boolean boolean15 = board2.addRandomTile();
        boolean boolean16 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test202");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (short) 0);
        java.lang.String str13 = position12.toString();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int17 = board16.getScore();
        cn.edu.gtiit.game2048.Cell cell20 = board16.getCell(0, (int) ' ');
        boolean boolean21 = cell20.isEmpty();
        boolean boolean22 = position12.equals((java.lang.Object) boolean21);
        boolean boolean23 = position2.equals((java.lang.Object) boolean22);
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean27 = board26.hasEmptyCells();
        boolean boolean28 = board26.moveUp();
        boolean boolean29 = board26.isWinningBoard();
        boolean boolean30 = board26.addRandomTile();
        boolean boolean31 = position2.equals((java.lang.Object) boolean30);
        int int32 = position2.row();
        int int33 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "(0, 0)" + "'", str13, "(0, 0)");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + (-1) + "'", int32 == (-1));
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 100 + "'", int33 == 100);
    }

    @Test
    public void test203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test203");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board5.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test204");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1073741824, (int) 'a', cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, 97) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
    }

    @Test
    public void test205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test205");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        boolean boolean13 = board11.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board11.move(direction14);
        boolean boolean16 = cell8.equals((java.lang.Object) boolean15);
        cn.edu.gtiit.game2048.Cell cell17 = cell8.clone();
        java.lang.String str18 = cell8.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
    }

    @Test
    public void test206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test206");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board7.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test207");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(2, 2);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int14 = board13.getScore();
        cn.edu.gtiit.game2048.Cell cell17 = board13.getCell(0, (int) ' ');
        boolean boolean18 = cell17.isEmpty();
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int22 = board21.getScore();
        cn.edu.gtiit.game2048.Cell cell25 = board21.getCell(0, (int) ' ');
        boolean boolean26 = cell25.isEmpty();
        cn.edu.gtiit.game2048.Cell cell27 = cell25.clone();
        cn.edu.gtiit.game2048.Board board30 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int31 = board30.getScore();
        cn.edu.gtiit.game2048.Cell cell34 = board30.getCell(0, (int) ' ');
        boolean boolean35 = cell34.isEmpty();
        cn.edu.gtiit.game2048.Cell cell36 = cell34.clone();
        cn.edu.gtiit.game2048.Cell cell37 = cell36.clone();
        boolean boolean38 = cell25.canMergeWith(cell36);
        boolean boolean39 = cell17.canMergeWith(cell25);
        int int40 = cell25.getValue();
        boolean boolean41 = cell10.canMergeWith(cell25);
        java.lang.Class<?> wildcardClass42 = cell10.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 0 + "'", int40 == 0);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(wildcardClass42);
    }

    @Test
    public void test208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test208");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean6 = board2.equals((java.lang.Object) (byte) 0);
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int11 = board10.getScore();
        cn.edu.gtiit.game2048.Cell cell14 = board10.getCell(0, (int) ' ');
        boolean boolean15 = cell14.isEmpty();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean20 = board19.hasEmptyCells();
        int int21 = board19.getScore();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board(board19);
        boolean boolean23 = cell16.equals((java.lang.Object) board19);
        boolean boolean24 = board2.equals((java.lang.Object) board19);
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean30 = board29.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet31 = board29.getEmptyPositions();
        boolean boolean32 = board29.isFull();
        boolean boolean33 = board29.moveRight();
        cn.edu.gtiit.game2048.Cell cell36 = board29.getCell((int) (short) 0, 10);
        boolean boolean37 = board29.addRandomTile();
        cn.edu.gtiit.game2048.Board board42 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int43 = board42.getScore();
        cn.edu.gtiit.game2048.Cell cell46 = board42.getCell(0, (int) ' ');
        boolean boolean47 = cell46.isEmpty();
        cn.edu.gtiit.game2048.Cell cell48 = cell46.clone();
        cn.edu.gtiit.game2048.Cell cell49 = cell48.clone();
        board29.setCell((int) ' ', 3, cell49);
        board2.setCell((int) ' ', (int) (byte) 1, cell49);
        boolean boolean52 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(positionSet31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 0 + "'", int43 == 0);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
    }

    @Test
    public void test209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test209");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean9 = cell6.equals((java.lang.Object) (short) 100);
        boolean boolean10 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean14 = board13.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet15 = board13.getEmptyPositions();
        boolean boolean16 = board13.isFull();
        boolean boolean17 = board13.moveRight();
        cn.edu.gtiit.game2048.Cell cell20 = board13.getCell((int) (short) 0, 10);
        boolean boolean21 = cell6.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell22 = cell20.clone();
        cn.edu.gtiit.game2048.Board board25 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int26 = board25.getScore();
        cn.edu.gtiit.game2048.Cell cell29 = board25.getCell(0, (int) ' ');
        boolean boolean30 = cell29.isEmpty();
        cn.edu.gtiit.game2048.Cell cell31 = cell29.clone();
        boolean boolean32 = cell22.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell33 = cell22.clone();
        cn.edu.gtiit.game2048.Cell cell34 = cell33.clone();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertNotNull(cell34);
    }

    @Test
    public void test210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test210");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        java.lang.String str10 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell8.clone();
        java.lang.Object obj12 = null;
        boolean boolean13 = cell8.equals(obj12);
        java.lang.String str14 = cell8.toString();
        int int15 = cell8.getValue();
        boolean boolean16 = cell8.isEmpty();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test211");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.moveLeft();
        int int11 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test212");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int16 = board15.getScore();
        cn.edu.gtiit.game2048.Cell cell19 = board15.getCell(0, (int) ' ');
        boolean boolean20 = cell19.isEmpty();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell22 = cell21.clone();
        board2.setCell((int) ' ', 3, cell22);
        boolean boolean24 = board2.isFull();
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Cell cell33 = board29.getCell(0, (int) ' ');
        boolean boolean34 = cell33.isEmpty();
        boolean boolean36 = cell33.equals((java.lang.Object) (short) 100);
        boolean boolean37 = cell33.isEmpty();
        cn.edu.gtiit.game2048.Board board40 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean41 = board40.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet42 = board40.getEmptyPositions();
        boolean boolean43 = board40.isFull();
        boolean boolean44 = board40.moveRight();
        cn.edu.gtiit.game2048.Cell cell47 = board40.getCell((int) (short) 0, 10);
        boolean boolean48 = cell33.canMergeWith(cell47);
        java.lang.String str49 = cell47.toString();
        board2.setCell(0, (int) ' ', cell47);
        boolean boolean51 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(positionSet42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "." + "'", str49, ".");
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
    }

    @Test
    public void test213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test213");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean9 = board8.hasEmptyCells();
        boolean boolean10 = board8.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean12 = board8.move(direction11);
        boolean boolean13 = board2.move(direction11);
        boolean boolean14 = board2.moveRight();
        int int15 = board2.getScore();
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int21 = board20.getScore();
        cn.edu.gtiit.game2048.Cell cell24 = board20.getCell(0, (int) ' ');
        boolean boolean25 = cell24.isEmpty();
        cn.edu.gtiit.game2048.Cell cell26 = cell24.clone();
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Cell cell33 = board29.getCell(0, (int) ' ');
        boolean boolean34 = cell33.isEmpty();
        cn.edu.gtiit.game2048.Cell cell35 = cell33.clone();
        cn.edu.gtiit.game2048.Cell cell36 = cell35.clone();
        boolean boolean37 = cell24.canMergeWith(cell35);
        boolean boolean38 = cell24.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) -1, (int) 'a', cell24);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 97) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
    }

    @Test
    public void test214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test214");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        java.lang.String str9 = cell8.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
    }

    @Test
    public void test215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test215");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        int int10 = board2.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board2.getEmptyPositions();
        boolean boolean12 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test216");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        int int10 = position2.row();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean14 = board13.hasEmptyCells();
        boolean boolean15 = board13.addRandomTile();
        int int16 = board13.getScore();
        boolean boolean17 = position2.equals((java.lang.Object) int16);
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int21 = board20.getScore();
        boolean boolean23 = board20.equals((java.lang.Object) (byte) -1);
        boolean boolean24 = board20.isFull();
        int int25 = board20.getMaxValue();
        boolean boolean26 = position2.equals((java.lang.Object) int25);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 4 + "'", int25 == 4);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test217");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean10 = board9.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean12 = board9.move(direction11);
        boolean boolean13 = board2.equals((java.lang.Object) boolean12);
        java.lang.Class<?> wildcardClass14 = board2.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test218");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean9 = cell6.equals((java.lang.Object) (short) 100);
        boolean boolean10 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean14 = board13.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet15 = board13.getEmptyPositions();
        boolean boolean16 = board13.isFull();
        boolean boolean17 = board13.moveRight();
        cn.edu.gtiit.game2048.Cell cell20 = board13.getCell((int) (short) 0, 10);
        boolean boolean21 = cell6.canMergeWith(cell20);
        int int22 = cell6.getValue();
        java.lang.String str23 = cell6.toString();
        java.lang.String str24 = cell6.toString();
        boolean boolean25 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Board board28 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int29 = board28.getScore();
        cn.edu.gtiit.game2048.Cell cell32 = board28.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board33 = new cn.edu.gtiit.game2048.Board(board28);
        cn.edu.gtiit.game2048.Board board34 = new cn.edu.gtiit.game2048.Board(board33);
        boolean boolean35 = board34.hasEmptyCells();
        boolean boolean36 = board34.moveLeft();
        cn.edu.gtiit.game2048.Board board41 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int42 = board41.getScore();
        cn.edu.gtiit.game2048.Cell cell45 = board41.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board48 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int49 = board48.getScore();
        cn.edu.gtiit.game2048.Cell cell52 = board48.getCell(0, (int) ' ');
        boolean boolean53 = cell52.isEmpty();
        cn.edu.gtiit.game2048.Cell cell54 = cell52.clone();
        cn.edu.gtiit.game2048.Board board57 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int58 = board57.getScore();
        cn.edu.gtiit.game2048.Cell cell61 = board57.getCell(0, (int) ' ');
        boolean boolean62 = cell61.isEmpty();
        cn.edu.gtiit.game2048.Cell cell63 = cell61.clone();
        cn.edu.gtiit.game2048.Cell cell64 = cell63.clone();
        boolean boolean65 = cell52.canMergeWith(cell63);
        boolean boolean66 = cell45.canMergeWith(cell52);
        java.lang.String str67 = cell45.toString();
        cn.edu.gtiit.game2048.Board board70 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean71 = board70.hasEmptyCells();
        boolean boolean72 = board70.moveUp();
        boolean boolean73 = board70.isWinningBoard();
        boolean boolean74 = cell45.equals((java.lang.Object) boolean73);
        board34.setCell((int) (byte) 0, 0, cell45);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell76 = cell6.mergeWith(cell45);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 0 + "'", int49 == 0);
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertNotNull(cell54);
        org.junit.Assert.assertTrue("'" + int58 + "' != '" + 0 + "'", int58 == 0);
        org.junit.Assert.assertNotNull(cell61);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + true + "'", boolean62 == true);
        org.junit.Assert.assertNotNull(cell63);
        org.junit.Assert.assertNotNull(cell64);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "." + "'", str67, ".");
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + true + "'", boolean71 == true);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + true + "'", boolean72 == true);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
    }

    @Test
    public void test219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test219");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = board2.getCell((-1), (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 10) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test220");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int10 = board9.getScore();
        cn.edu.gtiit.game2048.Cell cell13 = board9.getCell(0, (int) ' ');
        boolean boolean14 = cell13.isEmpty();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int18 = board17.getScore();
        cn.edu.gtiit.game2048.Cell cell21 = board17.getCell(0, (int) ' ');
        boolean boolean22 = cell21.isEmpty();
        cn.edu.gtiit.game2048.Cell cell23 = cell21.clone();
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int27 = board26.getScore();
        cn.edu.gtiit.game2048.Cell cell30 = board26.getCell(0, (int) ' ');
        boolean boolean31 = cell30.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        cn.edu.gtiit.game2048.Cell cell33 = cell32.clone();
        boolean boolean34 = cell21.canMergeWith(cell32);
        boolean boolean35 = cell13.canMergeWith(cell21);
        board2.setCell((int) (short) 1, (int) ' ', cell21);
        boolean boolean37 = cell21.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
    }

    @Test
    public void test221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test221");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet6 = board2.getEmptyPositions();
        int int7 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test222");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int8 = board7.getScore();
        cn.edu.gtiit.game2048.Cell cell11 = board7.getCell(0, (int) ' ');
        boolean boolean12 = cell11.isEmpty();
        boolean boolean14 = cell11.equals((java.lang.Object) (short) 100);
        boolean boolean15 = cell11.isEmpty();
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean19 = board18.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet20 = board18.getEmptyPositions();
        boolean boolean21 = board18.isFull();
        boolean boolean22 = board18.moveRight();
        cn.edu.gtiit.game2048.Cell cell25 = board18.getCell((int) (short) 0, 10);
        boolean boolean26 = cell11.canMergeWith(cell25);
        int int27 = cell11.getValue();
        java.lang.String str28 = cell11.toString();
        boolean boolean29 = board2.equals((java.lang.Object) str28);
        boolean boolean30 = board2.isLosingBoard();
        boolean boolean31 = board2.moveUp();
        int int32 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(positionSet20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 52 + "'", int32 == 52);
    }

    @Test
    public void test223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test223");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) 100);
        int int3 = board2.getScore();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell6 = board2.getCell((int) (byte) 100, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, -1) is out of bounds for a board of size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test224");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        boolean boolean12 = board8.hasEmptyCells();
        boolean boolean13 = board8.hasEmptyCells();
        boolean boolean14 = board8.moveDown();
        cn.edu.gtiit.game2048.Cell cell17 = board8.getCell((int) (short) 10, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell17);
    }

    @Test
    public void test225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test225");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = board7.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test226");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (byte) 1);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean6 = board5.moveDown();
        int int7 = board5.getMaxValue();
        boolean boolean8 = board5.isWinningBoard();
        boolean boolean9 = board5.moveRight();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean13 = board12.addRandomTile();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int17 = board16.getScore();
        cn.edu.gtiit.game2048.Cell cell20 = board16.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board(board16);
        boolean boolean22 = board16.moveRight();
        cn.edu.gtiit.game2048.Board board25 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean26 = board25.hasEmptyCells();
        boolean boolean27 = board25.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction28 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean29 = board25.move(direction28);
        boolean boolean30 = board16.move(direction28);
        boolean boolean31 = board12.move(direction28);
        boolean boolean32 = board5.move(direction28);
        boolean boolean33 = board2.move(direction28);
        boolean boolean34 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + direction28 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction28.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
    }

    @Test
    public void test227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test227");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        int int10 = position2.row();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean14 = board13.hasEmptyCells();
        boolean boolean15 = board13.addRandomTile();
        int int16 = board13.getScore();
        boolean boolean17 = position2.equals((java.lang.Object) int16);
        java.lang.String str18 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "(-1, 100)" + "'", str18, "(-1, 100)");
    }

    @Test
    public void test228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test228");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int10 = board9.getScore();
        cn.edu.gtiit.game2048.Cell cell13 = board9.getCell(0, (int) ' ');
        boolean boolean14 = cell13.isEmpty();
        cn.edu.gtiit.game2048.Cell cell15 = cell13.clone();
        cn.edu.gtiit.game2048.Cell cell16 = cell15.clone();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int20 = board19.getScore();
        cn.edu.gtiit.game2048.Cell cell23 = board19.getCell(0, (int) ' ');
        boolean boolean24 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        cn.edu.gtiit.game2048.Cell cell26 = cell25.clone();
        java.lang.String str27 = cell25.toString();
        boolean boolean28 = cell25.isEmpty();
        boolean boolean29 = cell15.canMergeWith(cell25);
        int int30 = cell25.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell31 = cell6.mergeWith(cell25);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
    }

    @Test
    public void test229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test229");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean6 = board2.equals((java.lang.Object) (byte) 0);
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test230");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveLeft();
        int int10 = board2.getSize();
        boolean boolean11 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test231");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 0, (long) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test232");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        int int10 = position2.row();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean14 = board13.hasEmptyCells();
        boolean boolean15 = board13.addRandomTile();
        int int16 = board13.getScore();
        boolean boolean17 = position2.equals((java.lang.Object) int16);
        int int18 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
    }

    @Test
    public void test233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test233");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet6 = board2.getEmptyPositions();
        int int7 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
    }

    @Test
    public void test234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test234");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, 100L);
        boolean boolean3 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test235");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        java.lang.String str10 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell8.clone();
        cn.edu.gtiit.game2048.Cell cell12 = cell11.clone();
        int int13 = cell12.getValue();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean17 = board16.moveDown();
        int int18 = board16.getMaxValue();
        cn.edu.gtiit.game2048.Cell cell21 = board16.getCell((int) (short) 0, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell22 = cell12.mergeWith(cell21);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 2 + "'", int18 == 2);
        org.junit.Assert.assertNotNull(cell21);
    }

    @Test
    public void test236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test236");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.addRandomTile();
        boolean boolean10 = board2.addRandomTile();
        java.lang.Class<?> wildcardClass11 = board2.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test237");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (short) 0);
        boolean boolean4 = position2.equals((java.lang.Object) 0.0f);
        int int5 = position2.row();
        int int6 = position2.col();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean10 = board9.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean12 = board9.move(direction11);
        boolean boolean14 = board9.equals((java.lang.Object) (-1L));
        int int15 = board9.getSize();
        boolean boolean16 = board9.moveUp();
        boolean boolean17 = position2.equals((java.lang.Object) boolean16);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10 + "'", int15 == 10);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test238");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 10, (int) (byte) 1);
        int int3 = position2.row();
        int int4 = position2.row();
        int int5 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
    }

    @Test
    public void test239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test239");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getScore();
        boolean boolean6 = board2.hasEmptyCells();
        boolean boolean7 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test240");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board2.getScore();
        boolean boolean11 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        board2.setCell((int) (byte) 0, 32, cell15);
        boolean boolean17 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test241");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean10 = board9.hasEmptyCells();
        int int11 = board9.getScore();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board9);
        boolean boolean13 = board2.equals((java.lang.Object) board12);
        boolean boolean14 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        board2.setCell((int) (short) 10, (int) '#', cell17);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
    }

    @Test
    public void test242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test242");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        boolean boolean13 = board11.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board11.move(direction14);
        boolean boolean16 = board2.move(direction14);
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean22 = board21.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet23 = board21.getEmptyPositions();
        boolean boolean24 = board21.isFull();
        boolean boolean25 = board21.moveRight();
        cn.edu.gtiit.game2048.Cell cell28 = board21.getCell((int) (short) 0, 10);
        board2.setCell(2, 10, cell28);
        cn.edu.gtiit.game2048.Board board32 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int33 = board32.getScore();
        cn.edu.gtiit.game2048.Cell cell36 = board32.getCell(0, (int) ' ');
        boolean boolean37 = cell36.isEmpty();
        cn.edu.gtiit.game2048.Cell cell38 = cell36.clone();
        cn.edu.gtiit.game2048.Cell cell39 = cell38.clone();
        boolean boolean40 = cell28.canMergeWith(cell39);
        boolean boolean41 = cell28.isEmpty();
        cn.edu.gtiit.game2048.Board board44 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean45 = board44.hasEmptyCells();
        boolean boolean46 = board44.moveDown();
        cn.edu.gtiit.game2048.Board board51 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int52 = board51.getScore();
        cn.edu.gtiit.game2048.Cell cell55 = board51.getCell(0, (int) ' ');
        boolean boolean56 = cell55.isEmpty();
        cn.edu.gtiit.game2048.Board board59 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int60 = board59.getScore();
        cn.edu.gtiit.game2048.Cell cell63 = board59.getCell(0, (int) ' ');
        boolean boolean64 = cell63.isEmpty();
        cn.edu.gtiit.game2048.Cell cell65 = cell63.clone();
        cn.edu.gtiit.game2048.Board board68 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int69 = board68.getScore();
        cn.edu.gtiit.game2048.Cell cell72 = board68.getCell(0, (int) ' ');
        boolean boolean73 = cell72.isEmpty();
        cn.edu.gtiit.game2048.Cell cell74 = cell72.clone();
        cn.edu.gtiit.game2048.Cell cell75 = cell74.clone();
        boolean boolean76 = cell63.canMergeWith(cell74);
        boolean boolean77 = cell55.canMergeWith(cell63);
        board44.setCell((int) (short) 1, (int) ' ', cell63);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell79 = cell28.mergeWith(cell63);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(positionSet23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 0 + "'", int52 == 0);
        org.junit.Assert.assertNotNull(cell55);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + int60 + "' != '" + 0 + "'", int60 == 0);
        org.junit.Assert.assertNotNull(cell63);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertNotNull(cell65);
        org.junit.Assert.assertTrue("'" + int69 + "' != '" + 0 + "'", int69 == 0);
        org.junit.Assert.assertNotNull(cell72);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + true + "'", boolean73 == true);
        org.junit.Assert.assertNotNull(cell74);
        org.junit.Assert.assertNotNull(cell75);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
    }

    @Test
    public void test243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test243");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean5 = board2.move(direction4);
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test244");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getMaxValue();
        boolean boolean11 = board9.moveRight();
        cn.edu.gtiit.game2048.Cell cell14 = board9.getCell(0, 4);
        boolean boolean15 = board9.isLosingBoard();
        boolean boolean16 = board9.isWinningBoard();
        int int17 = board9.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test245");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test246");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int16 = board15.getScore();
        cn.edu.gtiit.game2048.Cell cell19 = board15.getCell(0, (int) ' ');
        boolean boolean20 = cell19.isEmpty();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell22 = cell21.clone();
        board2.setCell((int) ' ', 3, cell22);
        boolean boolean24 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Cell cell33 = board29.getCell(0, (int) ' ');
        boolean boolean34 = cell33.isEmpty();
        cn.edu.gtiit.game2048.Cell cell35 = cell33.clone();
        cn.edu.gtiit.game2048.Cell cell36 = cell35.clone();
        cn.edu.gtiit.game2048.Board board39 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean40 = board39.hasEmptyCells();
        boolean boolean41 = board39.moveDown();
        cn.edu.gtiit.game2048.Board board46 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int47 = board46.getScore();
        cn.edu.gtiit.game2048.Cell cell50 = board46.getCell(0, (int) ' ');
        boolean boolean51 = cell50.isEmpty();
        cn.edu.gtiit.game2048.Board board54 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int55 = board54.getScore();
        cn.edu.gtiit.game2048.Cell cell58 = board54.getCell(0, (int) ' ');
        boolean boolean59 = cell58.isEmpty();
        cn.edu.gtiit.game2048.Cell cell60 = cell58.clone();
        cn.edu.gtiit.game2048.Board board63 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int64 = board63.getScore();
        cn.edu.gtiit.game2048.Cell cell67 = board63.getCell(0, (int) ' ');
        boolean boolean68 = cell67.isEmpty();
        cn.edu.gtiit.game2048.Cell cell69 = cell67.clone();
        cn.edu.gtiit.game2048.Cell cell70 = cell69.clone();
        boolean boolean71 = cell58.canMergeWith(cell69);
        boolean boolean72 = cell50.canMergeWith(cell58);
        board39.setCell((int) (short) 1, (int) ' ', cell58);
        java.lang.String str74 = cell58.toString();
        boolean boolean75 = cell36.canMergeWith(cell58);
        board2.setCell((int) (byte) 10, 4, cell36);
        boolean boolean77 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell81 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        cn.edu.gtiit.game2048.Cell cell82 = cell81.clone();
        cn.edu.gtiit.game2048.Cell cell83 = cell82.clone();
        cn.edu.gtiit.game2048.Cell cell84 = cell82.clone();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(52, 10, cell84);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 10) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + int55 + "' != '" + 0 + "'", int55 == 0);
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertNotNull(cell60);
        org.junit.Assert.assertTrue("'" + int64 + "' != '" + 0 + "'", int64 == 0);
        org.junit.Assert.assertNotNull(cell67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertNotNull(cell69);
        org.junit.Assert.assertNotNull(cell70);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "." + "'", str74, ".");
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
        org.junit.Assert.assertNotNull(cell82);
        org.junit.Assert.assertNotNull(cell83);
        org.junit.Assert.assertNotNull(cell84);
    }

    @Test
    public void test247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test247");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (short) 0);
        boolean boolean4 = position2.equals((java.lang.Object) 0.0f);
        int int5 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test248");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test249");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int9 = board8.getScore();
        cn.edu.gtiit.game2048.Cell cell12 = board8.getCell(0, (int) ' ');
        boolean boolean13 = cell12.isEmpty();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cell14.clone();
        java.lang.String str16 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell14.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        board2.setCell(1, 10, cell18);
        boolean boolean21 = cell18.equals((java.lang.Object) '4');
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test250");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.moveRight();
        boolean boolean11 = board2.isWinningBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet12 = board2.getEmptyPositions();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell15 = board2.getCell((-1), (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(positionSet12);
    }

    @Test
    public void test251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test251");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 1, (int) '4');
    }

    @Test
    public void test252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test252");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (short) 0);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean6 = board5.hasEmptyCells();
        int int7 = board5.getScore();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board5);
        boolean boolean9 = board5.isLosingBoard();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean13 = board12.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean15 = board12.move(direction14);
        boolean boolean16 = board5.equals((java.lang.Object) boolean15);
        boolean boolean17 = board5.hasEmptyCells();
        boolean boolean18 = board5.addRandomTile();
        boolean boolean19 = position2.equals((java.lang.Object) boolean18);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test253");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int8 = board7.getScore();
        cn.edu.gtiit.game2048.Cell cell11 = board7.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean13 = board7.isFull();
        boolean boolean14 = position2.equals((java.lang.Object) boolean13);
        java.lang.String str15 = position2.toString();
        int int16 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "(-1, 100)" + "'", str15, "(-1, 100)");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
    }

    @Test
    public void test254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test254");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(100, (long) (-1));
        boolean boolean3 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test255");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (int) (short) 100);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(97, 100)" + "'", str4, "(97, 100)");
    }

    @Test
    public void test256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test256");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) '4');
    }

    @Test
    public void test257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test257");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test258");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet6 = board2.getEmptyPositions();
        boolean boolean7 = board2.moveLeft();
        boolean boolean8 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test259");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int10 = board9.getScore();
        cn.edu.gtiit.game2048.Cell cell13 = board9.getCell(0, (int) ' ');
        boolean boolean14 = cell13.isEmpty();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int18 = board17.getScore();
        cn.edu.gtiit.game2048.Cell cell21 = board17.getCell(0, (int) ' ');
        boolean boolean22 = cell21.isEmpty();
        cn.edu.gtiit.game2048.Cell cell23 = cell21.clone();
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int27 = board26.getScore();
        cn.edu.gtiit.game2048.Cell cell30 = board26.getCell(0, (int) ' ');
        boolean boolean31 = cell30.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        cn.edu.gtiit.game2048.Cell cell33 = cell32.clone();
        boolean boolean34 = cell21.canMergeWith(cell32);
        boolean boolean35 = cell13.canMergeWith(cell21);
        board2.setCell((int) (short) 1, (int) ' ', cell21);
        cn.edu.gtiit.game2048.Board board39 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean40 = board39.hasEmptyCells();
        int int41 = board39.getScore();
        boolean boolean42 = board39.moveLeft();
        java.lang.Class<?> wildcardClass43 = board39.getClass();
        boolean boolean44 = board2.equals((java.lang.Object) wildcardClass43);
        boolean boolean45 = board2.isWinningBoard();
        int int46 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 0 + "'", int41 == 0);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(wildcardClass43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 4 + "'", int46 == 4);
    }

    @Test
    public void test260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test260");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, 1L);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test261");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.addRandomTile();
        java.lang.Class<?> wildcardClass10 = board2.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test262");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean13 = board8.moveDown();
        int int14 = board8.getScore();
        java.lang.Class<?> wildcardClass15 = board8.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test263");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean10 = board9.hasEmptyCells();
        int int11 = board9.getScore();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board9);
        boolean boolean13 = board2.equals((java.lang.Object) board12);
        boolean boolean14 = board2.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell17 = board2.getCell((int) '4', (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 0) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test264");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test265");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int10 = board9.getScore();
        cn.edu.gtiit.game2048.Cell cell13 = board9.getCell(0, (int) ' ');
        boolean boolean14 = cell13.isEmpty();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int18 = board17.getScore();
        cn.edu.gtiit.game2048.Cell cell21 = board17.getCell(0, (int) ' ');
        boolean boolean22 = cell21.isEmpty();
        cn.edu.gtiit.game2048.Cell cell23 = cell21.clone();
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int27 = board26.getScore();
        cn.edu.gtiit.game2048.Cell cell30 = board26.getCell(0, (int) ' ');
        boolean boolean31 = cell30.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        cn.edu.gtiit.game2048.Cell cell33 = cell32.clone();
        boolean boolean34 = cell21.canMergeWith(cell32);
        boolean boolean35 = cell13.canMergeWith(cell21);
        board2.setCell((int) (short) 1, (int) ' ', cell21);
        java.lang.String str37 = cell21.toString();
        java.lang.String str38 = cell21.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
    }

    @Test
    public void test266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test266");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 1, (int) '#');
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
    }

    @Test
    public void test267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test267");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean9 = board8.hasEmptyCells();
        boolean boolean10 = board8.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean12 = board8.move(direction11);
        boolean boolean13 = board2.move(direction11);
        boolean boolean14 = board2.isWinningBoard();
        boolean boolean15 = board2.isWinningBoard();
        boolean boolean16 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test268");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board7);
        cn.edu.gtiit.game2048.Board.Direction direction10 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = board7.move(direction10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"cn.edu.gtiit.game2048.Board$Direction.ordinal()\" because \"direction\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
    }

    @Test
    public void test269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test269");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = board2.getCell((int) (byte) 0, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test270");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        boolean boolean13 = board11.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board11.move(direction14);
        boolean boolean16 = board2.move(direction14);
        boolean boolean17 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test271");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) ' ');
        boolean boolean3 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test272");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board12);
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board17);
        boolean boolean20 = board18.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet21 = board18.getEmptyPositions();
        boolean boolean22 = position2.equals((java.lang.Object) positionSet21);
        int int23 = position2.col();
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int27 = board26.getScore();
        cn.edu.gtiit.game2048.Cell cell30 = board26.getCell(0, (int) ' ');
        boolean boolean31 = cell30.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        cn.edu.gtiit.game2048.Cell cell33 = cell32.clone();
        java.lang.String str34 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell35 = cell32.clone();
        java.lang.Object obj36 = null;
        boolean boolean37 = cell32.equals(obj36);
        cn.edu.gtiit.game2048.Cell cell38 = cell32.clone();
        java.lang.String str39 = cell38.toString();
        boolean boolean40 = position2.equals((java.lang.Object) cell38);
        java.lang.String str41 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(positionSet21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 100 + "'", int23 == 100);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "(-1, 100)" + "'", str41, "(-1, 100)");
    }

    @Test
    public void test273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test273");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
    }

    @Test
    public void test274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test274");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int9 = board8.getScore();
        cn.edu.gtiit.game2048.Cell cell12 = board8.getCell(0, (int) ' ');
        boolean boolean13 = cell12.isEmpty();
        cn.edu.gtiit.game2048.Cell cell14 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cell14.clone();
        java.lang.String str16 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell14.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        board2.setCell(1, 10, cell18);
        boolean boolean20 = board2.moveRight();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet21 = board2.getEmptyPositions();
        boolean boolean22 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(positionSet21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test275");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test276");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet3 = board2.getEmptyPositions();
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
    }

    @Test
    public void test277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test277");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((-1), (long) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test278");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        java.lang.Class<?> wildcardClass9 = board2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test279");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean9 = cell6.equals((java.lang.Object) (short) 100);
        boolean boolean10 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean14 = board13.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet15 = board13.getEmptyPositions();
        boolean boolean16 = board13.isFull();
        boolean boolean17 = board13.moveRight();
        cn.edu.gtiit.game2048.Cell cell20 = board13.getCell((int) (short) 0, 10);
        boolean boolean21 = cell6.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell22 = cell20.clone();
        java.lang.Class<?> wildcardClass23 = cell22.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertNotNull(wildcardClass23);
    }

    @Test
    public void test280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test280");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet3 = board2.getEmptyPositions();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isFull();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        int int7 = board6.getSize();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean11 = board10.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet12 = board10.getEmptyPositions();
        boolean boolean13 = board10.isFull();
        boolean boolean14 = board10.moveDown();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean18 = board17.hasEmptyCells();
        int int19 = board17.getScore();
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board(board17);
        boolean boolean21 = board10.equals((java.lang.Object) board20);
        boolean boolean22 = board10.hasEmptyCells();
        boolean boolean23 = board6.equals((java.lang.Object) boolean22);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(positionSet12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test281");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean13 = board12.hasEmptyCells();
        boolean boolean14 = board12.moveDown();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int20 = board19.getScore();
        cn.edu.gtiit.game2048.Cell cell23 = board19.getCell(0, (int) ' ');
        boolean boolean24 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Board board27 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int28 = board27.getScore();
        cn.edu.gtiit.game2048.Cell cell31 = board27.getCell(0, (int) ' ');
        boolean boolean32 = cell31.isEmpty();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        cn.edu.gtiit.game2048.Board board36 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int37 = board36.getScore();
        cn.edu.gtiit.game2048.Cell cell40 = board36.getCell(0, (int) ' ');
        boolean boolean41 = cell40.isEmpty();
        cn.edu.gtiit.game2048.Cell cell42 = cell40.clone();
        cn.edu.gtiit.game2048.Cell cell43 = cell42.clone();
        boolean boolean44 = cell31.canMergeWith(cell42);
        boolean boolean45 = cell23.canMergeWith(cell31);
        board12.setCell((int) (short) 1, (int) ' ', cell31);
        java.lang.String str47 = cell31.toString();
        boolean boolean48 = cell9.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell49 = cell31.clone();
        int int50 = cell49.getValue();
        int int51 = cell49.getValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + int50 + "' != '" + 0 + "'", int50 == 0);
        org.junit.Assert.assertTrue("'" + int51 + "' != '" + 0 + "'", int51 == 0);
    }

    @Test
    public void test282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test282");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean6 = board2.equals((java.lang.Object) (byte) 0);
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int11 = board10.getScore();
        cn.edu.gtiit.game2048.Cell cell14 = board10.getCell(0, (int) ' ');
        boolean boolean15 = cell14.isEmpty();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean20 = board19.hasEmptyCells();
        int int21 = board19.getScore();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board(board19);
        boolean boolean23 = cell16.equals((java.lang.Object) board19);
        boolean boolean24 = board2.equals((java.lang.Object) board19);
        boolean boolean25 = board2.moveDown();
        boolean boolean26 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test283");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.Class<?> wildcardClass2 = cell1.getClass();
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test284");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        int int3 = position2.row();
        int int4 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
    }

    @Test
    public void test285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test285");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
    }

    @Test
    public void test286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test286");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean10 = board9.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean12 = board9.move(direction11);
        boolean boolean13 = board2.equals((java.lang.Object) boolean12);
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int17 = board16.getScore();
        cn.edu.gtiit.game2048.Cell cell20 = board16.getCell(0, (int) ' ');
        boolean boolean21 = cell20.isEmpty();
        cn.edu.gtiit.game2048.Cell cell22 = cell20.clone();
        boolean boolean23 = cell22.isEmpty();
        java.lang.String str24 = cell22.toString();
        java.lang.String str25 = cell22.toString();
        cn.edu.gtiit.game2048.Cell cell26 = cell22.clone();
        boolean boolean27 = board2.equals((java.lang.Object) cell22);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test287");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, 0L);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.addRandomTile();
        boolean boolean5 = board3.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test288");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board2.getScore();
        boolean boolean11 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        board2.setCell((int) (byte) 0, 32, cell15);
        boolean boolean17 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean21 = board20.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet22 = board20.getEmptyPositions();
        boolean boolean23 = board20.isWinningBoard();
        boolean boolean24 = board20.moveLeft();
        int int25 = board20.getScore();
        cn.edu.gtiit.game2048.Cell cell28 = board20.getCell(2, 2);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell29 = cell15.mergeWith(cell28);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(positionSet22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertNotNull(cell28);
    }

    @Test
    public void test289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test289");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        boolean boolean12 = board8.hasEmptyCells();
        boolean boolean13 = board8.hasEmptyCells();
        boolean boolean14 = board8.moveDown();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean16 = board15.addRandomTile();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test290");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 1073741824);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test291");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (short) 0);
        java.lang.String str13 = position12.toString();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int17 = board16.getScore();
        cn.edu.gtiit.game2048.Cell cell20 = board16.getCell(0, (int) ' ');
        boolean boolean21 = cell20.isEmpty();
        boolean boolean22 = position12.equals((java.lang.Object) boolean21);
        boolean boolean23 = position2.equals((java.lang.Object) boolean22);
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int27 = board26.getScore();
        cn.edu.gtiit.game2048.Cell cell30 = board26.getCell(0, (int) ' ');
        boolean boolean31 = cell30.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        cn.edu.gtiit.game2048.Cell cell33 = cell32.clone();
        java.lang.String str34 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell35 = cell32.clone();
        java.lang.Object obj36 = null;
        boolean boolean37 = cell32.equals(obj36);
        java.lang.String str38 = cell32.toString();
        boolean boolean39 = position2.equals((java.lang.Object) str38);
        java.lang.String str40 = position2.toString();
        cn.edu.gtiit.game2048.Board board43 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean44 = board43.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet45 = board43.getEmptyPositions();
        boolean boolean46 = board43.moveRight();
        boolean boolean47 = position2.equals((java.lang.Object) board43);
        int int48 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "(0, 0)" + "'", str13, "(0, 0)");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "(-1, 100)" + "'", str40, "(-1, 100)");
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertNotNull(positionSet45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + 100 + "'", int48 == 100);
    }

    @Test
    public void test292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test292");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        int int13 = board11.getScore();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(board11);
        boolean boolean15 = cell8.equals((java.lang.Object) board11);
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int19 = board18.getScore();
        cn.edu.gtiit.game2048.Cell cell22 = board18.getCell(0, (int) ' ');
        boolean boolean23 = cell22.isEmpty();
        cn.edu.gtiit.game2048.Cell cell24 = cell22.clone();
        cn.edu.gtiit.game2048.Cell cell25 = cell24.clone();
        cn.edu.gtiit.game2048.Board board28 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int29 = board28.getScore();
        cn.edu.gtiit.game2048.Cell cell32 = board28.getCell(0, (int) ' ');
        boolean boolean33 = cell32.isEmpty();
        cn.edu.gtiit.game2048.Cell cell34 = cell32.clone();
        cn.edu.gtiit.game2048.Cell cell35 = cell34.clone();
        java.lang.String str36 = cell34.toString();
        boolean boolean37 = cell34.isEmpty();
        boolean boolean38 = cell24.canMergeWith(cell34);
        java.lang.String str39 = cell24.toString();
        boolean boolean40 = cell8.canMergeWith(cell24);
        cn.edu.gtiit.game2048.Cell cell41 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean42 = cell24.canMergeWith(cell41);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test293");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board4.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test294");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 35");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test295");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        int int2 = cell1.getValue();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int6 = board5.getScore();
        cn.edu.gtiit.game2048.Cell cell9 = board5.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        boolean boolean17 = cell16.isEmpty();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int22 = board21.getScore();
        cn.edu.gtiit.game2048.Cell cell25 = board21.getCell(0, (int) ' ');
        boolean boolean26 = cell25.isEmpty();
        cn.edu.gtiit.game2048.Cell cell27 = cell25.clone();
        cn.edu.gtiit.game2048.Cell cell28 = cell27.clone();
        boolean boolean29 = cell16.canMergeWith(cell27);
        boolean boolean30 = cell9.canMergeWith(cell16);
        cn.edu.gtiit.game2048.Cell cell31 = cell9.clone();
        boolean boolean32 = cell1.canMergeWith(cell9);
        java.lang.Class<?> wildcardClass33 = cell9.getClass();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(wildcardClass33);
    }

    @Test
    public void test296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test296");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean13 = board12.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell16 = board12.getCell((int) ' ', 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test297");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        boolean boolean9 = cell8.isEmpty();
        java.lang.String str10 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell8.clone();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
    }

    @Test
    public void test298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test298");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        cn.edu.gtiit.game2048.Cell cell2 = cell1.clone();
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean7 = position5.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean11 = board10.hasEmptyCells();
        boolean boolean12 = position5.equals((java.lang.Object) boolean11);
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int16 = board15.getScore();
        cn.edu.gtiit.game2048.Cell cell19 = board15.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board(board15);
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board(board20);
        boolean boolean23 = board21.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet24 = board21.getEmptyPositions();
        boolean boolean25 = position5.equals((java.lang.Object) positionSet24);
        int int26 = position5.col();
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Cell cell33 = board29.getCell(0, (int) ' ');
        boolean boolean34 = cell33.isEmpty();
        cn.edu.gtiit.game2048.Cell cell35 = cell33.clone();
        cn.edu.gtiit.game2048.Cell cell36 = cell35.clone();
        java.lang.String str37 = cell35.toString();
        cn.edu.gtiit.game2048.Cell cell38 = cell35.clone();
        java.lang.Object obj39 = null;
        boolean boolean40 = cell35.equals(obj39);
        cn.edu.gtiit.game2048.Cell cell41 = cell35.clone();
        java.lang.String str42 = cell41.toString();
        boolean boolean43 = position5.equals((java.lang.Object) cell41);
        cn.edu.gtiit.game2048.Cell cell44 = cell41.clone();
        java.lang.String str45 = cell41.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell46 = cell1.mergeWith(cell41);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(positionSet24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 100 + "'", int26 == 100);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
    }

    @Test
    public void test299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test299");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet12 = board8.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board8);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertNotNull(positionSet12);
    }

    @Test
    public void test300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test300");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test301");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        boolean boolean7 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test302");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (byte) -1);
    }

    @Test
    public void test303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test303");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveRight();
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', 1);
        boolean boolean11 = board2.equals((java.lang.Object) 'a');
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell14 = board2.getCell(1073741824, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, 97) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test304");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        java.lang.Class<?> wildcardClass10 = board2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test305");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, (int) (byte) 1);
    }

    @Test
    public void test306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test306");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
    }

    @Test
    public void test307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test307");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet6 = board2.getEmptyPositions();
        boolean boolean7 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test308");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet12 = board8.getEmptyPositions();
        boolean boolean13 = board8.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertNotNull(positionSet12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test309");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        boolean boolean13 = board11.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board11.move(direction14);
        boolean boolean16 = board2.move(direction14);
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean22 = board21.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet23 = board21.getEmptyPositions();
        boolean boolean24 = board21.isFull();
        boolean boolean25 = board21.moveRight();
        cn.edu.gtiit.game2048.Cell cell28 = board21.getCell((int) (short) 0, 10);
        board2.setCell(2, 10, cell28);
        cn.edu.gtiit.game2048.Board board32 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int33 = board32.getScore();
        cn.edu.gtiit.game2048.Cell cell36 = board32.getCell(0, (int) ' ');
        boolean boolean37 = cell36.isEmpty();
        cn.edu.gtiit.game2048.Cell cell38 = cell36.clone();
        cn.edu.gtiit.game2048.Cell cell39 = cell38.clone();
        boolean boolean40 = cell28.canMergeWith(cell39);
        cn.edu.gtiit.game2048.Board board43 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int44 = board43.getScore();
        cn.edu.gtiit.game2048.Cell cell47 = board43.getCell(0, (int) ' ');
        boolean boolean48 = cell47.isEmpty();
        boolean boolean50 = cell47.equals((java.lang.Object) (short) 100);
        boolean boolean51 = cell47.isEmpty();
        cn.edu.gtiit.game2048.Board board54 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean55 = board54.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet56 = board54.getEmptyPositions();
        boolean boolean57 = board54.isFull();
        boolean boolean58 = board54.moveRight();
        cn.edu.gtiit.game2048.Cell cell61 = board54.getCell((int) (short) 0, 10);
        boolean boolean62 = cell47.canMergeWith(cell61);
        cn.edu.gtiit.game2048.Cell cell63 = cell61.clone();
        cn.edu.gtiit.game2048.Board board66 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int67 = board66.getScore();
        cn.edu.gtiit.game2048.Cell cell70 = board66.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board71 = new cn.edu.gtiit.game2048.Board(board66);
        boolean boolean72 = board66.isFull();
        boolean boolean73 = board66.isWinningBoard();
        boolean boolean74 = cell61.equals((java.lang.Object) boolean73);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell75 = cell28.mergeWith(cell61);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(positionSet23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + 0 + "'", int44 == 0);
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + true + "'", boolean55 == true);
        org.junit.Assert.assertNotNull(positionSet56);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertNotNull(cell61);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertNotNull(cell63);
        org.junit.Assert.assertTrue("'" + int67 + "' != '" + 0 + "'", int67 == 0);
        org.junit.Assert.assertNotNull(cell70);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
    }

    @Test
    public void test310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test310");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test311");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) -1, (int) (short) 100);
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) ' ', (int) (byte) 1);
        int int6 = position5.col();
        int int7 = position5.col();
        boolean boolean8 = position2.equals((java.lang.Object) position5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 1 + "'", int6 == 1);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test312");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        boolean boolean13 = board11.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board11.move(direction14);
        boolean boolean16 = board2.move(direction14);
        boolean boolean17 = board2.hasEmptyCells();
        boolean boolean18 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test313");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) (byte) 1);
    }

    @Test
    public void test314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test314");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test315");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test316");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        int int8 = board7.getMaxValue();
        int int9 = board7.getSize();
        boolean boolean10 = board7.addRandomTile();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board7.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(positionSet11);
    }

    @Test
    public void test317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test317");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 100);
    }

    @Test
    public void test318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test318");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board12);
        boolean boolean18 = board12.isFull();
        boolean boolean19 = board12.isWinningBoard();
        boolean boolean20 = position2.equals((java.lang.Object) board12);
        boolean boolean21 = board12.addRandomTile();
        boolean boolean22 = board12.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test319");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        boolean boolean11 = board8.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test320");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean13 = board12.isWinningBoard();
        boolean boolean14 = board12.isFull();
        boolean boolean15 = board12.isFull();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet16 = board12.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(positionSet16);
    }

    @Test
    public void test321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test321");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board8);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell15 = board8.getCell(100, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 3) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
    }

    @Test
    public void test322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test322");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int10 = board9.getScore();
        cn.edu.gtiit.game2048.Cell cell13 = board9.getCell(0, (int) ' ');
        boolean boolean14 = cell13.isEmpty();
        cn.edu.gtiit.game2048.Cell cell15 = cell13.clone();
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int19 = board18.getScore();
        cn.edu.gtiit.game2048.Cell cell22 = board18.getCell(0, (int) ' ');
        boolean boolean23 = cell22.isEmpty();
        cn.edu.gtiit.game2048.Cell cell24 = cell22.clone();
        cn.edu.gtiit.game2048.Cell cell25 = cell24.clone();
        boolean boolean26 = cell13.canMergeWith(cell24);
        boolean boolean27 = cell6.canMergeWith(cell13);
        cn.edu.gtiit.game2048.Cell cell28 = cell6.clone();
        cn.edu.gtiit.game2048.Board board31 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean32 = board31.hasEmptyCells();
        boolean boolean33 = board31.moveDown();
        cn.edu.gtiit.game2048.Board board38 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int39 = board38.getScore();
        cn.edu.gtiit.game2048.Cell cell42 = board38.getCell(0, (int) ' ');
        boolean boolean43 = cell42.isEmpty();
        cn.edu.gtiit.game2048.Board board46 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int47 = board46.getScore();
        cn.edu.gtiit.game2048.Cell cell50 = board46.getCell(0, (int) ' ');
        boolean boolean51 = cell50.isEmpty();
        cn.edu.gtiit.game2048.Cell cell52 = cell50.clone();
        cn.edu.gtiit.game2048.Board board55 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int56 = board55.getScore();
        cn.edu.gtiit.game2048.Cell cell59 = board55.getCell(0, (int) ' ');
        boolean boolean60 = cell59.isEmpty();
        cn.edu.gtiit.game2048.Cell cell61 = cell59.clone();
        cn.edu.gtiit.game2048.Cell cell62 = cell61.clone();
        boolean boolean63 = cell50.canMergeWith(cell61);
        boolean boolean64 = cell42.canMergeWith(cell50);
        board31.setCell((int) (short) 1, (int) ' ', cell50);
        java.lang.String str66 = cell50.toString();
        boolean boolean67 = cell28.canMergeWith(cell50);
        cn.edu.gtiit.game2048.Cell cell68 = null;
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell69 = cell50.mergeWith(cell68);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + 0 + "'", int56 == 0);
        org.junit.Assert.assertNotNull(cell59);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
        org.junit.Assert.assertNotNull(cell61);
        org.junit.Assert.assertNotNull(cell62);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertEquals("'" + str66 + "' != '" + "." + "'", str66, ".");
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
    }

    @Test
    public void test323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test323");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean3 = board2.moveDown();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int11 = board10.getScore();
        cn.edu.gtiit.game2048.Cell cell14 = board10.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board10);
        boolean boolean16 = board10.moveRight();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean20 = board19.hasEmptyCells();
        boolean boolean21 = board19.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction22 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean23 = board19.move(direction22);
        boolean boolean24 = board10.move(direction22);
        boolean boolean25 = board7.move(direction22);
        boolean boolean26 = board2.move(direction22);
        boolean boolean27 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + direction22 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction22.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test324");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 100);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean6 = position2.equals((java.lang.Object) (short) -1);
        int int7 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
    }

    @Test
    public void test325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test325");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board2.getScore();
        boolean boolean11 = board2.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test326");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) -1, (int) ' ');
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
    }

    @Test
    public void test327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test327");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test328");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean13 = board8.moveDown();
        boolean boolean14 = board8.isLosingBoard();
        boolean boolean15 = board8.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test329");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int10 = board9.getScore();
        cn.edu.gtiit.game2048.Cell cell13 = board9.getCell(0, (int) ' ');
        boolean boolean14 = cell13.isEmpty();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int18 = board17.getScore();
        cn.edu.gtiit.game2048.Cell cell21 = board17.getCell(0, (int) ' ');
        boolean boolean22 = cell21.isEmpty();
        cn.edu.gtiit.game2048.Cell cell23 = cell21.clone();
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int27 = board26.getScore();
        cn.edu.gtiit.game2048.Cell cell30 = board26.getCell(0, (int) ' ');
        boolean boolean31 = cell30.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        cn.edu.gtiit.game2048.Cell cell33 = cell32.clone();
        boolean boolean34 = cell21.canMergeWith(cell32);
        boolean boolean35 = cell13.canMergeWith(cell21);
        board2.setCell((int) (short) 1, (int) ' ', cell21);
        cn.edu.gtiit.game2048.Board board39 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int40 = board39.getScore();
        cn.edu.gtiit.game2048.Cell cell43 = board39.getCell(0, (int) ' ');
        boolean boolean44 = cell43.isEmpty();
        boolean boolean46 = cell43.equals((java.lang.Object) (short) 100);
        boolean boolean47 = cell43.isEmpty();
        cn.edu.gtiit.game2048.Board board50 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean51 = board50.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet52 = board50.getEmptyPositions();
        boolean boolean53 = board50.isFull();
        boolean boolean54 = board50.moveRight();
        cn.edu.gtiit.game2048.Cell cell57 = board50.getCell((int) (short) 0, 10);
        boolean boolean58 = cell43.canMergeWith(cell57);
        cn.edu.gtiit.game2048.Cell cell59 = cell57.clone();
        boolean boolean60 = cell21.canMergeWith(cell59);
        cn.edu.gtiit.game2048.Board board63 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int64 = board63.getScore();
        cn.edu.gtiit.game2048.Cell cell67 = board63.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board68 = new cn.edu.gtiit.game2048.Board(board63);
        boolean boolean69 = board63.isFull();
        boolean boolean70 = board63.isWinningBoard();
        boolean boolean71 = board63.moveLeft();
        boolean boolean72 = cell59.equals((java.lang.Object) board63);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 0 + "'", int40 == 0);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertNotNull(positionSet52);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertNotNull(cell57);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertNotNull(cell59);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + int64 + "' != '" + 0 + "'", int64 == 0);
        org.junit.Assert.assertNotNull(cell67);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + true + "'", boolean71 == true);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
    }

    @Test
    public void test330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test330");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (short) 0);
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test331");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test332");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet3 = board2.getEmptyPositions();
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getMaxValue();
        int int6 = board2.getMaxValue();
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test333");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board(board14);
        boolean boolean20 = board14.moveRight();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean24 = board23.hasEmptyCells();
        boolean boolean25 = board23.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction26 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean27 = board23.move(direction26);
        boolean boolean28 = board14.move(direction26);
        boolean boolean29 = board11.move(direction26);
        boolean boolean30 = board8.move(direction26);
        boolean boolean31 = board8.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + direction26 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction26.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test334");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean8 = board7.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction9 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean10 = board7.move(direction9);
        boolean boolean11 = board2.move(direction9);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + direction9 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction9.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test335");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int12 = board11.getScore();
        cn.edu.gtiit.game2048.Cell cell15 = board11.getCell(0, (int) ' ');
        boolean boolean16 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        boolean boolean19 = cell6.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int23 = board22.getScore();
        cn.edu.gtiit.game2048.Cell cell26 = board22.getCell(0, (int) ' ');
        boolean boolean27 = cell26.isEmpty();
        cn.edu.gtiit.game2048.Cell cell28 = cell26.clone();
        cn.edu.gtiit.game2048.Board board31 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int32 = board31.getScore();
        cn.edu.gtiit.game2048.Cell cell35 = board31.getCell(0, (int) ' ');
        boolean boolean36 = cell35.isEmpty();
        cn.edu.gtiit.game2048.Cell cell37 = cell35.clone();
        cn.edu.gtiit.game2048.Cell cell38 = cell37.clone();
        boolean boolean39 = cell26.canMergeWith(cell37);
        cn.edu.gtiit.game2048.Cell cell40 = cell37.clone();
        java.lang.String str41 = cell37.toString();
        cn.edu.gtiit.game2048.Board board44 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int45 = board44.getScore();
        cn.edu.gtiit.game2048.Cell cell48 = board44.getCell(0, (int) ' ');
        boolean boolean49 = cell48.isEmpty();
        cn.edu.gtiit.game2048.Cell cell50 = cell48.clone();
        cn.edu.gtiit.game2048.Board board53 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int54 = board53.getScore();
        cn.edu.gtiit.game2048.Cell cell57 = board53.getCell(0, (int) ' ');
        boolean boolean58 = cell57.isEmpty();
        cn.edu.gtiit.game2048.Cell cell59 = cell57.clone();
        cn.edu.gtiit.game2048.Cell cell60 = cell59.clone();
        boolean boolean61 = cell48.canMergeWith(cell59);
        cn.edu.gtiit.game2048.Board board64 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int65 = board64.getScore();
        cn.edu.gtiit.game2048.Cell cell68 = board64.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board71 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int72 = board71.getScore();
        cn.edu.gtiit.game2048.Cell cell75 = board71.getCell(0, (int) ' ');
        boolean boolean76 = cell75.isEmpty();
        cn.edu.gtiit.game2048.Cell cell77 = cell75.clone();
        cn.edu.gtiit.game2048.Board board80 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int81 = board80.getScore();
        cn.edu.gtiit.game2048.Cell cell84 = board80.getCell(0, (int) ' ');
        boolean boolean85 = cell84.isEmpty();
        cn.edu.gtiit.game2048.Cell cell86 = cell84.clone();
        cn.edu.gtiit.game2048.Cell cell87 = cell86.clone();
        boolean boolean88 = cell75.canMergeWith(cell86);
        boolean boolean89 = cell68.canMergeWith(cell75);
        boolean boolean90 = cell59.canMergeWith(cell75);
        boolean boolean91 = cell37.equals((java.lang.Object) boolean90);
        boolean boolean92 = cell6.canMergeWith(cell37);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 0 + "'", int45 == 0);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertTrue("'" + int54 + "' != '" + 0 + "'", int54 == 0);
        org.junit.Assert.assertNotNull(cell57);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertNotNull(cell59);
        org.junit.Assert.assertNotNull(cell60);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + int65 + "' != '" + 0 + "'", int65 == 0);
        org.junit.Assert.assertNotNull(cell68);
        org.junit.Assert.assertTrue("'" + int72 + "' != '" + 0 + "'", int72 == 0);
        org.junit.Assert.assertNotNull(cell75);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + true + "'", boolean76 == true);
        org.junit.Assert.assertNotNull(cell77);
        org.junit.Assert.assertTrue("'" + int81 + "' != '" + 0 + "'", int81 == 0);
        org.junit.Assert.assertNotNull(cell84);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + true + "'", boolean85 == true);
        org.junit.Assert.assertNotNull(cell86);
        org.junit.Assert.assertNotNull(cell87);
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + false + "'", boolean88 == false);
        org.junit.Assert.assertTrue("'" + boolean89 + "' != '" + false + "'", boolean89 == false);
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + false + "'", boolean90 == false);
        org.junit.Assert.assertTrue("'" + boolean91 + "' != '" + false + "'", boolean91 == false);
        org.junit.Assert.assertTrue("'" + boolean92 + "' != '" + false + "'", boolean92 == false);
    }

    @Test
    public void test336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test336");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean11 = board10.hasEmptyCells();
        boolean boolean12 = board10.addRandomTile();
        int int13 = board10.getScore();
        boolean boolean14 = board2.equals((java.lang.Object) int13);
        int int15 = board2.getScore();
        boolean boolean16 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test337");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        boolean boolean5 = board2.isLosingBoard();
        int int6 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test338");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        boolean boolean10 = cell9.isEmpty();
        java.lang.String str11 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        int int14 = cell13.getValue();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int18 = board17.getScore();
        cn.edu.gtiit.game2048.Cell cell21 = board17.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int25 = board24.getScore();
        cn.edu.gtiit.game2048.Cell cell28 = board24.getCell(0, (int) ' ');
        boolean boolean29 = cell28.isEmpty();
        cn.edu.gtiit.game2048.Cell cell30 = cell28.clone();
        cn.edu.gtiit.game2048.Board board33 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int34 = board33.getScore();
        cn.edu.gtiit.game2048.Cell cell37 = board33.getCell(0, (int) ' ');
        boolean boolean38 = cell37.isEmpty();
        cn.edu.gtiit.game2048.Cell cell39 = cell37.clone();
        cn.edu.gtiit.game2048.Cell cell40 = cell39.clone();
        boolean boolean41 = cell28.canMergeWith(cell39);
        boolean boolean42 = cell21.canMergeWith(cell28);
        cn.edu.gtiit.game2048.Cell cell43 = cell21.clone();
        boolean boolean44 = cell13.canMergeWith(cell21);
        cn.edu.gtiit.game2048.Cell cell45 = cell21.clone();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell46 = cell9.mergeWith(cell21);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(cell45);
    }

    @Test
    public void test339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test339");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean6 = board5.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean8 = board5.move(direction7);
        boolean boolean9 = board2.move(direction7);
        boolean boolean10 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + direction7 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction7.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test340");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(2, 2);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int14 = board13.getScore();
        cn.edu.gtiit.game2048.Cell cell17 = board13.getCell(0, (int) ' ');
        boolean boolean18 = cell17.isEmpty();
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int22 = board21.getScore();
        cn.edu.gtiit.game2048.Cell cell25 = board21.getCell(0, (int) ' ');
        boolean boolean26 = cell25.isEmpty();
        cn.edu.gtiit.game2048.Cell cell27 = cell25.clone();
        cn.edu.gtiit.game2048.Board board30 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int31 = board30.getScore();
        cn.edu.gtiit.game2048.Cell cell34 = board30.getCell(0, (int) ' ');
        boolean boolean35 = cell34.isEmpty();
        cn.edu.gtiit.game2048.Cell cell36 = cell34.clone();
        cn.edu.gtiit.game2048.Cell cell37 = cell36.clone();
        boolean boolean38 = cell25.canMergeWith(cell36);
        boolean boolean39 = cell17.canMergeWith(cell25);
        int int40 = cell25.getValue();
        boolean boolean41 = cell10.canMergeWith(cell25);
        int int42 = cell10.getValue();
        cn.edu.gtiit.game2048.Board board45 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int46 = board45.getScore();
        cn.edu.gtiit.game2048.Cell cell49 = board45.getCell(0, (int) ' ');
        boolean boolean50 = cell49.isEmpty();
        cn.edu.gtiit.game2048.Cell cell51 = cell49.clone();
        cn.edu.gtiit.game2048.Cell cell52 = cell51.clone();
        cn.edu.gtiit.game2048.Board board55 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean56 = board55.hasEmptyCells();
        boolean boolean57 = board55.moveDown();
        cn.edu.gtiit.game2048.Board board62 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int63 = board62.getScore();
        cn.edu.gtiit.game2048.Cell cell66 = board62.getCell(0, (int) ' ');
        boolean boolean67 = cell66.isEmpty();
        cn.edu.gtiit.game2048.Board board70 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int71 = board70.getScore();
        cn.edu.gtiit.game2048.Cell cell74 = board70.getCell(0, (int) ' ');
        boolean boolean75 = cell74.isEmpty();
        cn.edu.gtiit.game2048.Cell cell76 = cell74.clone();
        cn.edu.gtiit.game2048.Board board79 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int80 = board79.getScore();
        cn.edu.gtiit.game2048.Cell cell83 = board79.getCell(0, (int) ' ');
        boolean boolean84 = cell83.isEmpty();
        cn.edu.gtiit.game2048.Cell cell85 = cell83.clone();
        cn.edu.gtiit.game2048.Cell cell86 = cell85.clone();
        boolean boolean87 = cell74.canMergeWith(cell85);
        boolean boolean88 = cell66.canMergeWith(cell74);
        board55.setCell((int) (short) 1, (int) ' ', cell74);
        java.lang.String str90 = cell74.toString();
        boolean boolean91 = cell52.canMergeWith(cell74);
        cn.edu.gtiit.game2048.Cell cell92 = cell74.clone();
        int int93 = cell92.getValue();
        boolean boolean94 = cell10.canMergeWith(cell92);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 0 + "'", int40 == 0);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 0 + "'", int46 == 0);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertTrue("'" + int63 + "' != '" + 0 + "'", int63 == 0);
        org.junit.Assert.assertNotNull(cell66);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + true + "'", boolean67 == true);
        org.junit.Assert.assertTrue("'" + int71 + "' != '" + 0 + "'", int71 == 0);
        org.junit.Assert.assertNotNull(cell74);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + true + "'", boolean75 == true);
        org.junit.Assert.assertNotNull(cell76);
        org.junit.Assert.assertTrue("'" + int80 + "' != '" + 0 + "'", int80 == 0);
        org.junit.Assert.assertNotNull(cell83);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + true + "'", boolean84 == true);
        org.junit.Assert.assertNotNull(cell85);
        org.junit.Assert.assertNotNull(cell86);
        org.junit.Assert.assertTrue("'" + boolean87 + "' != '" + false + "'", boolean87 == false);
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + false + "'", boolean88 == false);
        org.junit.Assert.assertEquals("'" + str90 + "' != '" + "." + "'", str90, ".");
        org.junit.Assert.assertTrue("'" + boolean91 + "' != '" + false + "'", boolean91 == false);
        org.junit.Assert.assertNotNull(cell92);
        org.junit.Assert.assertTrue("'" + int93 + "' != '" + 0 + "'", int93 == 0);
        org.junit.Assert.assertTrue("'" + boolean94 + "' != '" + false + "'", boolean94 == false);
    }

    @Test
    public void test341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test341");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean10 = board9.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean12 = board9.move(direction11);
        boolean boolean13 = board2.equals((java.lang.Object) boolean12);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet14 = board2.getEmptyPositions();
        java.lang.Class<?> wildcardClass15 = positionSet14.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(positionSet14);
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test342");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.addRandomTile();
        int int10 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int14 = board13.getScore();
        cn.edu.gtiit.game2048.Cell cell17 = board13.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board13);
        boolean boolean19 = board13.moveRight();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean23 = board22.hasEmptyCells();
        boolean boolean24 = board22.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction25 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean26 = board22.move(direction25);
        boolean boolean27 = board13.move(direction25);
        boolean boolean28 = board2.move(direction25);
        int int29 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + direction25 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction25.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
    }

    @Test
    public void test343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test343");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveRight();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet5 = board2.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test344");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(100, (int) (short) 0);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(4, (long) 100);
        int int6 = board5.getMaxValue();
        boolean boolean7 = board5.moveLeft();
        int int8 = board5.getSize();
        boolean boolean9 = position2.equals((java.lang.Object) board5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test345");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 100);
    }

    @Test
    public void test346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test346");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int8 = board7.getScore();
        cn.edu.gtiit.game2048.Cell cell11 = board7.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean13 = board7.isFull();
        boolean boolean14 = position2.equals((java.lang.Object) boolean13);
        int int15 = position2.col();
        int int16 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 100 + "'", int15 == 100);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 100 + "'", int16 == 100);
    }

    @Test
    public void test347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test347");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 1073741824);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test348");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        int int8 = board2.getSize();
        int int9 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test349");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(32, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell10);
    }

    @Test
    public void test350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test350");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int10 = board9.getScore();
        cn.edu.gtiit.game2048.Cell cell13 = board9.getCell(0, (int) ' ');
        boolean boolean14 = cell13.isEmpty();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int18 = board17.getScore();
        cn.edu.gtiit.game2048.Cell cell21 = board17.getCell(0, (int) ' ');
        boolean boolean22 = cell21.isEmpty();
        cn.edu.gtiit.game2048.Cell cell23 = cell21.clone();
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int27 = board26.getScore();
        cn.edu.gtiit.game2048.Cell cell30 = board26.getCell(0, (int) ' ');
        boolean boolean31 = cell30.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        cn.edu.gtiit.game2048.Cell cell33 = cell32.clone();
        boolean boolean34 = cell21.canMergeWith(cell32);
        boolean boolean35 = cell13.canMergeWith(cell21);
        board2.setCell((int) (short) 1, (int) ' ', cell21);
        cn.edu.gtiit.game2048.Board board41 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int42 = board41.getScore();
        cn.edu.gtiit.game2048.Cell cell45 = board41.getCell(0, (int) ' ');
        boolean boolean46 = cell45.isEmpty();
        cn.edu.gtiit.game2048.Cell cell47 = cell45.clone();
        cn.edu.gtiit.game2048.Cell cell48 = cell47.clone();
        cn.edu.gtiit.game2048.Board board51 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean52 = board51.hasEmptyCells();
        boolean boolean53 = board51.moveDown();
        cn.edu.gtiit.game2048.Board board58 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int59 = board58.getScore();
        cn.edu.gtiit.game2048.Cell cell62 = board58.getCell(0, (int) ' ');
        boolean boolean63 = cell62.isEmpty();
        cn.edu.gtiit.game2048.Board board66 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int67 = board66.getScore();
        cn.edu.gtiit.game2048.Cell cell70 = board66.getCell(0, (int) ' ');
        boolean boolean71 = cell70.isEmpty();
        cn.edu.gtiit.game2048.Cell cell72 = cell70.clone();
        cn.edu.gtiit.game2048.Board board75 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int76 = board75.getScore();
        cn.edu.gtiit.game2048.Cell cell79 = board75.getCell(0, (int) ' ');
        boolean boolean80 = cell79.isEmpty();
        cn.edu.gtiit.game2048.Cell cell81 = cell79.clone();
        cn.edu.gtiit.game2048.Cell cell82 = cell81.clone();
        boolean boolean83 = cell70.canMergeWith(cell81);
        boolean boolean84 = cell62.canMergeWith(cell70);
        board51.setCell((int) (short) 1, (int) ' ', cell70);
        java.lang.String str86 = cell70.toString();
        boolean boolean87 = cell48.canMergeWith(cell70);
        cn.edu.gtiit.game2048.Cell cell88 = cell70.clone();
        cn.edu.gtiit.game2048.Cell cell89 = cell88.clone();
        int int90 = cell89.getValue();
        board2.setCell(1, 1, cell89);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 0 + "'", int59 == 0);
        org.junit.Assert.assertNotNull(cell62);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertTrue("'" + int67 + "' != '" + 0 + "'", int67 == 0);
        org.junit.Assert.assertNotNull(cell70);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + true + "'", boolean71 == true);
        org.junit.Assert.assertNotNull(cell72);
        org.junit.Assert.assertTrue("'" + int76 + "' != '" + 0 + "'", int76 == 0);
        org.junit.Assert.assertNotNull(cell79);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + true + "'", boolean80 == true);
        org.junit.Assert.assertNotNull(cell81);
        org.junit.Assert.assertNotNull(cell82);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + false + "'", boolean84 == false);
        org.junit.Assert.assertEquals("'" + str86 + "' != '" + "." + "'", str86, ".");
        org.junit.Assert.assertTrue("'" + boolean87 + "' != '" + false + "'", boolean87 == false);
        org.junit.Assert.assertNotNull(cell88);
        org.junit.Assert.assertNotNull(cell89);
        org.junit.Assert.assertTrue("'" + int90 + "' != '" + 0 + "'", int90 == 0);
    }

    @Test
    public void test351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test351");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int10 = board9.getScore();
        cn.edu.gtiit.game2048.Cell cell13 = board9.getCell(0, (int) ' ');
        boolean boolean14 = cell13.isEmpty();
        cn.edu.gtiit.game2048.Cell cell15 = cell13.clone();
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int19 = board18.getScore();
        cn.edu.gtiit.game2048.Cell cell22 = board18.getCell(0, (int) ' ');
        boolean boolean23 = cell22.isEmpty();
        cn.edu.gtiit.game2048.Cell cell24 = cell22.clone();
        cn.edu.gtiit.game2048.Cell cell25 = cell24.clone();
        boolean boolean26 = cell13.canMergeWith(cell24);
        boolean boolean27 = cell6.canMergeWith(cell13);
        cn.edu.gtiit.game2048.Cell cell28 = cell6.clone();
        cn.edu.gtiit.game2048.Board board31 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean32 = board31.hasEmptyCells();
        boolean boolean33 = board31.moveDown();
        cn.edu.gtiit.game2048.Board board38 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int39 = board38.getScore();
        cn.edu.gtiit.game2048.Cell cell42 = board38.getCell(0, (int) ' ');
        boolean boolean43 = cell42.isEmpty();
        cn.edu.gtiit.game2048.Board board46 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int47 = board46.getScore();
        cn.edu.gtiit.game2048.Cell cell50 = board46.getCell(0, (int) ' ');
        boolean boolean51 = cell50.isEmpty();
        cn.edu.gtiit.game2048.Cell cell52 = cell50.clone();
        cn.edu.gtiit.game2048.Board board55 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int56 = board55.getScore();
        cn.edu.gtiit.game2048.Cell cell59 = board55.getCell(0, (int) ' ');
        boolean boolean60 = cell59.isEmpty();
        cn.edu.gtiit.game2048.Cell cell61 = cell59.clone();
        cn.edu.gtiit.game2048.Cell cell62 = cell61.clone();
        boolean boolean63 = cell50.canMergeWith(cell61);
        boolean boolean64 = cell42.canMergeWith(cell50);
        board31.setCell((int) (short) 1, (int) ' ', cell50);
        java.lang.String str66 = cell50.toString();
        boolean boolean67 = cell28.canMergeWith(cell50);
        boolean boolean68 = cell50.isEmpty();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + 0 + "'", int56 == 0);
        org.junit.Assert.assertNotNull(cell59);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
        org.junit.Assert.assertNotNull(cell61);
        org.junit.Assert.assertNotNull(cell62);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertEquals("'" + str66 + "' != '" + "." + "'", str66, ".");
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
    }

    @Test
    public void test352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test352");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isLosingBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet6 = board2.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
    }

    @Test
    public void test353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test353");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean6 = board2.equals((java.lang.Object) (byte) 0);
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int11 = board10.getScore();
        cn.edu.gtiit.game2048.Cell cell14 = board10.getCell(0, (int) ' ');
        boolean boolean15 = cell14.isEmpty();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean20 = board19.hasEmptyCells();
        int int21 = board19.getScore();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board(board19);
        boolean boolean23 = cell16.equals((java.lang.Object) board19);
        boolean boolean24 = board2.equals((java.lang.Object) board19);
        boolean boolean25 = board2.moveDown();
        boolean boolean26 = board2.isLosingBoard();
        boolean boolean27 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
    }

    @Test
    public void test354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test354");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        int int10 = board2.getSize();
        boolean boolean12 = board2.equals((java.lang.Object) 100L);
        boolean boolean13 = board2.moveUp();
        boolean boolean14 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean20 = board19.hasEmptyCells();
        boolean boolean21 = board19.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction22 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean23 = board19.move(direction22);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet24 = board19.getEmptyPositions();
        int int25 = board19.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet26 = board19.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board31 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int32 = board31.getScore();
        cn.edu.gtiit.game2048.Cell cell35 = board31.getCell(0, (int) ' ');
        boolean boolean36 = cell35.isEmpty();
        cn.edu.gtiit.game2048.Cell cell37 = cell35.clone();
        cn.edu.gtiit.game2048.Cell cell38 = cell37.clone();
        cn.edu.gtiit.game2048.Board board41 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int42 = board41.getScore();
        cn.edu.gtiit.game2048.Cell cell45 = board41.getCell(0, (int) ' ');
        boolean boolean46 = cell45.isEmpty();
        cn.edu.gtiit.game2048.Cell cell47 = cell45.clone();
        cn.edu.gtiit.game2048.Cell cell48 = cell47.clone();
        java.lang.String str49 = cell47.toString();
        boolean boolean50 = cell47.isEmpty();
        boolean boolean51 = cell37.canMergeWith(cell47);
        board19.setCell(0, (int) (short) 10, cell37);
        java.lang.String str53 = cell37.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) -1, (int) '#', cell37);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 35) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + direction22 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction22.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(positionSet24);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 52 + "'", int25 == 52);
        org.junit.Assert.assertNotNull(positionSet26);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "." + "'", str49, ".");
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
    }

    @Test
    public void test355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test355");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int16 = board15.getScore();
        cn.edu.gtiit.game2048.Cell cell19 = board15.getCell(0, (int) ' ');
        boolean boolean20 = cell19.isEmpty();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell22 = cell21.clone();
        board2.setCell((int) ' ', 3, cell22);
        boolean boolean24 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Cell cell33 = board29.getCell(0, (int) ' ');
        boolean boolean34 = cell33.isEmpty();
        cn.edu.gtiit.game2048.Cell cell35 = cell33.clone();
        cn.edu.gtiit.game2048.Cell cell36 = cell35.clone();
        cn.edu.gtiit.game2048.Board board39 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean40 = board39.hasEmptyCells();
        boolean boolean41 = board39.moveDown();
        cn.edu.gtiit.game2048.Board board46 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int47 = board46.getScore();
        cn.edu.gtiit.game2048.Cell cell50 = board46.getCell(0, (int) ' ');
        boolean boolean51 = cell50.isEmpty();
        cn.edu.gtiit.game2048.Board board54 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int55 = board54.getScore();
        cn.edu.gtiit.game2048.Cell cell58 = board54.getCell(0, (int) ' ');
        boolean boolean59 = cell58.isEmpty();
        cn.edu.gtiit.game2048.Cell cell60 = cell58.clone();
        cn.edu.gtiit.game2048.Board board63 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int64 = board63.getScore();
        cn.edu.gtiit.game2048.Cell cell67 = board63.getCell(0, (int) ' ');
        boolean boolean68 = cell67.isEmpty();
        cn.edu.gtiit.game2048.Cell cell69 = cell67.clone();
        cn.edu.gtiit.game2048.Cell cell70 = cell69.clone();
        boolean boolean71 = cell58.canMergeWith(cell69);
        boolean boolean72 = cell50.canMergeWith(cell58);
        board39.setCell((int) (short) 1, (int) ' ', cell58);
        java.lang.String str74 = cell58.toString();
        boolean boolean75 = cell36.canMergeWith(cell58);
        board2.setCell((int) (byte) 10, 4, cell36);
        boolean boolean77 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board78 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean79 = board2.hasEmptyCells();
        java.lang.Class<?> wildcardClass80 = board2.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + int55 + "' != '" + 0 + "'", int55 == 0);
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertNotNull(cell60);
        org.junit.Assert.assertTrue("'" + int64 + "' != '" + 0 + "'", int64 == 0);
        org.junit.Assert.assertNotNull(cell67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertNotNull(cell69);
        org.junit.Assert.assertNotNull(cell70);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "." + "'", str74, ".");
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + true + "'", boolean79 == true);
        org.junit.Assert.assertNotNull(wildcardClass80);
    }

    @Test
    public void test356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test356");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        boolean boolean17 = cell16.isEmpty();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        cn.edu.gtiit.game2048.Cell cell19 = cell18.clone();
        java.lang.String str20 = cell18.toString();
        boolean boolean21 = cell18.isEmpty();
        boolean boolean22 = cell8.canMergeWith(cell18);
        java.lang.String str23 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        cn.edu.gtiit.game2048.Cell cell26 = cell25.clone();
        boolean boolean27 = cell8.canMergeWith(cell25);
        cn.edu.gtiit.game2048.Cell cell28 = cell25.clone();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
    }

    @Test
    public void test357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test357");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test358");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
    }

    @Test
    public void test359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test359");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        java.lang.String str3 = position2.toString();
        boolean boolean5 = position2.equals((java.lang.Object) '4');
        java.lang.Object obj6 = null;
        boolean boolean7 = position2.equals(obj6);
        int int8 = position2.row();
        java.lang.String str9 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 100)" + "'", str3, "(-1, 100)");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(-1, 100)" + "'", str9, "(-1, 100)");
    }

    @Test
    public void test360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test360");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.moveLeft();
        int int6 = board2.getSize();
        int int7 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
    }

    @Test
    public void test361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test361");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean9 = board8.hasEmptyCells();
        boolean boolean10 = board8.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean12 = board8.move(direction11);
        boolean boolean13 = board2.move(direction11);
        boolean boolean14 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell17 = board2.getCell((int) (byte) 10, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell17);
    }

    @Test
    public void test362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test362");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        boolean boolean12 = board8.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell15 = board8.getCell((int) (byte) 10, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(cell15);
    }

    @Test
    public void test363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test363");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, (long) ' ');
        java.lang.String str3 = board2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+\n|     2|\n+------+\n" + "'", str3, "Score: 0\n+------+\n|     2|\n+------+\n");
    }

    @Test
    public void test364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test364");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean6 = board2.equals((java.lang.Object) (byte) 0);
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int11 = board10.getScore();
        cn.edu.gtiit.game2048.Cell cell14 = board10.getCell(0, (int) ' ');
        boolean boolean15 = cell14.isEmpty();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean20 = board19.hasEmptyCells();
        int int21 = board19.getScore();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board(board19);
        boolean boolean23 = cell16.equals((java.lang.Object) board19);
        boolean boolean24 = board2.equals((java.lang.Object) board19);
        boolean boolean25 = board19.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board(board19);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
    }

    @Test
    public void test365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test365");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        java.lang.String str5 = position2.toString();
        int int6 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(-1, 100)" + "'", str5, "(-1, 100)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
    }

    @Test
    public void test366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test366");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        int int5 = position2.col();
        int int6 = position2.col();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int10 = board9.getScore();
        cn.edu.gtiit.game2048.Cell cell13 = board9.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(board9);
        boolean boolean15 = board9.moveRight();
        boolean boolean16 = board9.addRandomTile();
        boolean boolean17 = board9.moveUp();
        boolean boolean18 = position2.equals((java.lang.Object) board9);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell21 = board9.getCell((-1), (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test367");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        java.lang.String str10 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell8.clone();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        boolean boolean19 = cell18.isEmpty();
        cn.edu.gtiit.game2048.Cell cell20 = cell18.clone();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean24 = board23.hasEmptyCells();
        int int25 = board23.getScore();
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board(board23);
        boolean boolean27 = cell20.equals((java.lang.Object) board23);
        boolean boolean28 = cell11.equals((java.lang.Object) cell20);
        cn.edu.gtiit.game2048.Cell cell29 = cell20.clone();
        cn.edu.gtiit.game2048.Cell cell30 = null;
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell31 = cell20.mergeWith(cell30);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(cell29);
    }

    @Test
    public void test368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test368");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (short) 0);
        boolean boolean4 = position2.equals((java.lang.Object) 0.0f);
        java.lang.String str5 = position2.toString();
        java.lang.String str6 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 0)" + "'", str5, "(0, 0)");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(0, 0)" + "'", str6, "(0, 0)");
    }

    @Test
    public void test369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test369");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet3 = board2.getEmptyPositions();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isFull();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isWinningBoard();
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test370");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean6 = board2.equals((java.lang.Object) (byte) 0);
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int11 = board10.getScore();
        cn.edu.gtiit.game2048.Cell cell14 = board10.getCell(0, (int) ' ');
        boolean boolean15 = cell14.isEmpty();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean20 = board19.hasEmptyCells();
        int int21 = board19.getScore();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board(board19);
        boolean boolean23 = cell16.equals((java.lang.Object) board19);
        boolean boolean24 = board2.equals((java.lang.Object) board19);
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Cell cell33 = board29.getCell(0, (int) ' ');
        boolean boolean34 = cell33.isEmpty();
        cn.edu.gtiit.game2048.Board board37 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean38 = board37.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet39 = board37.getEmptyPositions();
        boolean boolean40 = board37.isWinningBoard();
        boolean boolean41 = board37.moveLeft();
        int int42 = board37.getScore();
        cn.edu.gtiit.game2048.Cell cell45 = board37.getCell(2, 2);
        cn.edu.gtiit.game2048.Board board48 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int49 = board48.getScore();
        cn.edu.gtiit.game2048.Cell cell52 = board48.getCell(0, (int) ' ');
        boolean boolean53 = cell52.isEmpty();
        cn.edu.gtiit.game2048.Board board56 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int57 = board56.getScore();
        cn.edu.gtiit.game2048.Cell cell60 = board56.getCell(0, (int) ' ');
        boolean boolean61 = cell60.isEmpty();
        cn.edu.gtiit.game2048.Cell cell62 = cell60.clone();
        cn.edu.gtiit.game2048.Board board65 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int66 = board65.getScore();
        cn.edu.gtiit.game2048.Cell cell69 = board65.getCell(0, (int) ' ');
        boolean boolean70 = cell69.isEmpty();
        cn.edu.gtiit.game2048.Cell cell71 = cell69.clone();
        cn.edu.gtiit.game2048.Cell cell72 = cell71.clone();
        boolean boolean73 = cell60.canMergeWith(cell71);
        boolean boolean74 = cell52.canMergeWith(cell60);
        int int75 = cell60.getValue();
        boolean boolean76 = cell45.canMergeWith(cell60);
        cn.edu.gtiit.game2048.Cell cell77 = cell45.clone();
        boolean boolean78 = cell33.canMergeWith(cell45);
        cn.edu.gtiit.game2048.Board board81 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean82 = board81.hasEmptyCells();
        boolean boolean83 = board81.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction84 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean85 = board81.move(direction84);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet86 = board81.getEmptyPositions();
        int int87 = board81.getSize();
        cn.edu.gtiit.game2048.Cell cell91 = new cn.edu.gtiit.game2048.Cell((int) ' ');
        board81.setCell(10, (int) (short) 1, cell91);
        boolean boolean93 = cell33.equals((java.lang.Object) (short) 1);
        cn.edu.gtiit.game2048.Cell cell94 = cell33.clone();
        // The following exception was thrown during execution in test generation
        try {
            board19.setCell((int) '4', 0, cell33);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 0) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(positionSet39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 0 + "'", int49 == 0);
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + 0 + "'", int57 == 0);
        org.junit.Assert.assertNotNull(cell60);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
        org.junit.Assert.assertNotNull(cell62);
        org.junit.Assert.assertTrue("'" + int66 + "' != '" + 0 + "'", int66 == 0);
        org.junit.Assert.assertNotNull(cell69);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertNotNull(cell71);
        org.junit.Assert.assertNotNull(cell72);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertTrue("'" + int75 + "' != '" + 0 + "'", int75 == 0);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertNotNull(cell77);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + true + "'", boolean82 == true);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + true + "'", boolean83 == true);
        org.junit.Assert.assertTrue("'" + direction84 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction84.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + true + "'", boolean85 == true);
        org.junit.Assert.assertNotNull(positionSet86);
        org.junit.Assert.assertTrue("'" + int87 + "' != '" + 52 + "'", int87 == 52);
        org.junit.Assert.assertTrue("'" + boolean93 + "' != '" + false + "'", boolean93 == false);
        org.junit.Assert.assertNotNull(cell94);
    }

    @Test
    public void test371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test371");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isWinningBoard();
        boolean boolean11 = board9.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test372");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 1073741824);
        int int3 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test373");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 0, (int) (short) 0);
    }

    @Test
    public void test374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test374");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.moveRight();
        java.lang.Object obj11 = null;
        boolean boolean12 = board2.equals(obj11);
        int int13 = board2.getScore();
        boolean boolean14 = board2.moveDown();
        int int15 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
    }

    @Test
    public void test375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test375");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) '#');
    }

    @Test
    public void test376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test376");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int16 = board15.getScore();
        cn.edu.gtiit.game2048.Cell cell19 = board15.getCell(0, (int) ' ');
        boolean boolean20 = cell19.isEmpty();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell22 = cell21.clone();
        board2.setCell((int) ' ', 3, cell22);
        boolean boolean24 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Cell cell33 = board29.getCell(0, (int) ' ');
        boolean boolean34 = cell33.isEmpty();
        cn.edu.gtiit.game2048.Cell cell35 = cell33.clone();
        cn.edu.gtiit.game2048.Cell cell36 = cell35.clone();
        cn.edu.gtiit.game2048.Board board39 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean40 = board39.hasEmptyCells();
        boolean boolean41 = board39.moveDown();
        cn.edu.gtiit.game2048.Board board46 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int47 = board46.getScore();
        cn.edu.gtiit.game2048.Cell cell50 = board46.getCell(0, (int) ' ');
        boolean boolean51 = cell50.isEmpty();
        cn.edu.gtiit.game2048.Board board54 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int55 = board54.getScore();
        cn.edu.gtiit.game2048.Cell cell58 = board54.getCell(0, (int) ' ');
        boolean boolean59 = cell58.isEmpty();
        cn.edu.gtiit.game2048.Cell cell60 = cell58.clone();
        cn.edu.gtiit.game2048.Board board63 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int64 = board63.getScore();
        cn.edu.gtiit.game2048.Cell cell67 = board63.getCell(0, (int) ' ');
        boolean boolean68 = cell67.isEmpty();
        cn.edu.gtiit.game2048.Cell cell69 = cell67.clone();
        cn.edu.gtiit.game2048.Cell cell70 = cell69.clone();
        boolean boolean71 = cell58.canMergeWith(cell69);
        boolean boolean72 = cell50.canMergeWith(cell58);
        board39.setCell((int) (short) 1, (int) ' ', cell58);
        java.lang.String str74 = cell58.toString();
        boolean boolean75 = cell36.canMergeWith(cell58);
        board2.setCell((int) (byte) 10, 4, cell36);
        boolean boolean77 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board78 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean79 = board78.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + int55 + "' != '" + 0 + "'", int55 == 0);
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertNotNull(cell60);
        org.junit.Assert.assertTrue("'" + int64 + "' != '" + 0 + "'", int64 == 0);
        org.junit.Assert.assertNotNull(cell67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertNotNull(cell69);
        org.junit.Assert.assertNotNull(cell70);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "." + "'", str74, ".");
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
    }

    @Test
    public void test377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test377");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean13 = board12.hasEmptyCells();
        boolean boolean14 = board12.moveDown();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int20 = board19.getScore();
        cn.edu.gtiit.game2048.Cell cell23 = board19.getCell(0, (int) ' ');
        boolean boolean24 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Board board27 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int28 = board27.getScore();
        cn.edu.gtiit.game2048.Cell cell31 = board27.getCell(0, (int) ' ');
        boolean boolean32 = cell31.isEmpty();
        cn.edu.gtiit.game2048.Cell cell33 = cell31.clone();
        cn.edu.gtiit.game2048.Board board36 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int37 = board36.getScore();
        cn.edu.gtiit.game2048.Cell cell40 = board36.getCell(0, (int) ' ');
        boolean boolean41 = cell40.isEmpty();
        cn.edu.gtiit.game2048.Cell cell42 = cell40.clone();
        cn.edu.gtiit.game2048.Cell cell43 = cell42.clone();
        boolean boolean44 = cell31.canMergeWith(cell42);
        boolean boolean45 = cell23.canMergeWith(cell31);
        board12.setCell((int) (short) 1, (int) ' ', cell31);
        java.lang.String str47 = cell31.toString();
        boolean boolean48 = cell9.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell49 = cell31.clone();
        cn.edu.gtiit.game2048.Board board52 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int53 = board52.getScore();
        cn.edu.gtiit.game2048.Cell cell56 = board52.getCell(0, (int) ' ');
        boolean boolean57 = cell56.isEmpty();
        cn.edu.gtiit.game2048.Cell cell58 = cell56.clone();
        cn.edu.gtiit.game2048.Board board61 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int62 = board61.getScore();
        cn.edu.gtiit.game2048.Cell cell65 = board61.getCell(0, (int) ' ');
        boolean boolean66 = cell65.isEmpty();
        cn.edu.gtiit.game2048.Cell cell67 = cell65.clone();
        cn.edu.gtiit.game2048.Cell cell68 = cell67.clone();
        boolean boolean69 = cell56.canMergeWith(cell67);
        boolean boolean70 = cell49.canMergeWith(cell67);
        java.lang.String str71 = cell49.toString();
        java.lang.String str72 = cell49.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + 0 + "'", int53 == 0);
        org.junit.Assert.assertNotNull(cell56);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 0 + "'", int62 == 0);
        org.junit.Assert.assertNotNull(cell65);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertNotNull(cell67);
        org.junit.Assert.assertNotNull(cell68);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "." + "'", str71, ".");
        org.junit.Assert.assertEquals("'" + str72 + "' != '" + "." + "'", str72, ".");
    }

    @Test
    public void test378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test378");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, (long) 1073741824);
        boolean boolean3 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test379");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int12 = board11.getScore();
        cn.edu.gtiit.game2048.Cell cell15 = board11.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board(board11);
        boolean boolean17 = board11.moveRight();
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean21 = board20.hasEmptyCells();
        boolean boolean22 = board20.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction23 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean24 = board20.move(direction23);
        boolean boolean25 = board11.move(direction23);
        cn.edu.gtiit.game2048.Board board30 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean31 = board30.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet32 = board30.getEmptyPositions();
        boolean boolean33 = board30.isFull();
        boolean boolean34 = board30.moveRight();
        cn.edu.gtiit.game2048.Cell cell37 = board30.getCell((int) (short) 0, 10);
        board11.setCell(2, 10, cell37);
        boolean boolean39 = cell37.isEmpty();
        cn.edu.gtiit.game2048.Board board42 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int43 = board42.getScore();
        cn.edu.gtiit.game2048.Cell cell46 = board42.getCell(0, (int) ' ');
        boolean boolean47 = cell46.isEmpty();
        cn.edu.gtiit.game2048.Cell cell48 = cell46.clone();
        cn.edu.gtiit.game2048.Cell cell49 = cell48.clone();
        cn.edu.gtiit.game2048.Board board52 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean53 = board52.hasEmptyCells();
        boolean boolean54 = board52.moveDown();
        cn.edu.gtiit.game2048.Board board59 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int60 = board59.getScore();
        cn.edu.gtiit.game2048.Cell cell63 = board59.getCell(0, (int) ' ');
        boolean boolean64 = cell63.isEmpty();
        cn.edu.gtiit.game2048.Board board67 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int68 = board67.getScore();
        cn.edu.gtiit.game2048.Cell cell71 = board67.getCell(0, (int) ' ');
        boolean boolean72 = cell71.isEmpty();
        cn.edu.gtiit.game2048.Cell cell73 = cell71.clone();
        cn.edu.gtiit.game2048.Board board76 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int77 = board76.getScore();
        cn.edu.gtiit.game2048.Cell cell80 = board76.getCell(0, (int) ' ');
        boolean boolean81 = cell80.isEmpty();
        cn.edu.gtiit.game2048.Cell cell82 = cell80.clone();
        cn.edu.gtiit.game2048.Cell cell83 = cell82.clone();
        boolean boolean84 = cell71.canMergeWith(cell82);
        boolean boolean85 = cell63.canMergeWith(cell71);
        board52.setCell((int) (short) 1, (int) ' ', cell71);
        java.lang.String str87 = cell71.toString();
        boolean boolean88 = cell49.canMergeWith(cell71);
        cn.edu.gtiit.game2048.Cell cell89 = cell71.clone();
        cn.edu.gtiit.game2048.Cell cell90 = cell89.clone();
        boolean boolean91 = cell37.canMergeWith(cell90);
        boolean boolean92 = cell8.canMergeWith(cell90);
        int int93 = cell90.getValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + direction23 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction23.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(positionSet32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 0 + "'", int43 == 0);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertTrue("'" + int60 + "' != '" + 0 + "'", int60 == 0);
        org.junit.Assert.assertNotNull(cell63);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertTrue("'" + int68 + "' != '" + 0 + "'", int68 == 0);
        org.junit.Assert.assertNotNull(cell71);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + true + "'", boolean72 == true);
        org.junit.Assert.assertNotNull(cell73);
        org.junit.Assert.assertTrue("'" + int77 + "' != '" + 0 + "'", int77 == 0);
        org.junit.Assert.assertNotNull(cell80);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + true + "'", boolean81 == true);
        org.junit.Assert.assertNotNull(cell82);
        org.junit.Assert.assertNotNull(cell83);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + false + "'", boolean84 == false);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + false + "'", boolean85 == false);
        org.junit.Assert.assertEquals("'" + str87 + "' != '" + "." + "'", str87, ".");
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + false + "'", boolean88 == false);
        org.junit.Assert.assertNotNull(cell89);
        org.junit.Assert.assertNotNull(cell90);
        org.junit.Assert.assertTrue("'" + boolean91 + "' != '" + false + "'", boolean91 == false);
        org.junit.Assert.assertTrue("'" + boolean92 + "' != '" + false + "'", boolean92 == false);
        org.junit.Assert.assertTrue("'" + int93 + "' != '" + 0 + "'", int93 == 0);
    }

    @Test
    public void test380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test380");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test381");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) -1, (long) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test382");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 1);
        int int3 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test383");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        boolean boolean13 = board11.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board11.move(direction14);
        boolean boolean16 = cell8.equals((java.lang.Object) boolean15);
        cn.edu.gtiit.game2048.Cell cell17 = cell8.clone();
        boolean boolean18 = cell8.isEmpty();
        cn.edu.gtiit.game2048.Cell cell19 = cell8.clone();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(cell19);
    }

    @Test
    public void test384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test384");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        boolean boolean5 = board2.equals((java.lang.Object) (byte) -1);
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.moveUp();
        int int8 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
    }

    @Test
    public void test385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test385");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        boolean boolean13 = board11.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board11.move(direction14);
        boolean boolean16 = board2.move(direction14);
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean22 = board21.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet23 = board21.getEmptyPositions();
        boolean boolean24 = board21.isFull();
        boolean boolean25 = board21.moveRight();
        cn.edu.gtiit.game2048.Cell cell28 = board21.getCell((int) (short) 0, 10);
        board2.setCell(2, 10, cell28);
        boolean boolean30 = cell28.isEmpty();
        cn.edu.gtiit.game2048.Board board33 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean34 = board33.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet35 = board33.getEmptyPositions();
        boolean boolean36 = board33.isFull();
        boolean boolean37 = board33.moveRight();
        cn.edu.gtiit.game2048.Cell cell40 = board33.getCell((int) (short) 0, 10);
        boolean boolean41 = board33.moveRight();
        java.lang.Class<?> wildcardClass42 = board33.getClass();
        boolean boolean43 = cell28.equals((java.lang.Object) board33);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(positionSet23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(positionSet35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(wildcardClass42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
    }

    @Test
    public void test386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test386");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test387");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean5 = board2.move(direction4);
        boolean boolean7 = board2.equals((java.lang.Object) (-1L));
        int int8 = board2.getSize();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test388");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board8);
        int int13 = board12.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
    }

    @Test
    public void test389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test389");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 1073741824);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test390");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (int) (byte) 0);
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        cn.edu.gtiit.game2048.Cell cell5 = cell4.clone();
        cn.edu.gtiit.game2048.Cell cell6 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        boolean boolean8 = position2.equals((java.lang.Object) cell5);
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int12 = board11.getScore();
        cn.edu.gtiit.game2048.Cell cell15 = board11.getCell(0, (int) ' ');
        boolean boolean16 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int20 = board19.getScore();
        cn.edu.gtiit.game2048.Cell cell23 = board19.getCell(0, (int) ' ');
        boolean boolean24 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        cn.edu.gtiit.game2048.Board board28 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int29 = board28.getScore();
        cn.edu.gtiit.game2048.Cell cell32 = board28.getCell(0, (int) ' ');
        boolean boolean33 = cell32.isEmpty();
        cn.edu.gtiit.game2048.Cell cell34 = cell32.clone();
        cn.edu.gtiit.game2048.Cell cell35 = cell34.clone();
        boolean boolean36 = cell23.canMergeWith(cell34);
        boolean boolean37 = cell15.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Board board40 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int41 = board40.getScore();
        cn.edu.gtiit.game2048.Cell cell44 = board40.getCell(0, (int) ' ');
        boolean boolean45 = cell44.isEmpty();
        cn.edu.gtiit.game2048.Cell cell46 = cell44.clone();
        cn.edu.gtiit.game2048.Cell cell47 = cell46.clone();
        cn.edu.gtiit.game2048.Board board50 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean51 = board50.hasEmptyCells();
        boolean boolean52 = board50.moveDown();
        cn.edu.gtiit.game2048.Board board57 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int58 = board57.getScore();
        cn.edu.gtiit.game2048.Cell cell61 = board57.getCell(0, (int) ' ');
        boolean boolean62 = cell61.isEmpty();
        cn.edu.gtiit.game2048.Board board65 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int66 = board65.getScore();
        cn.edu.gtiit.game2048.Cell cell69 = board65.getCell(0, (int) ' ');
        boolean boolean70 = cell69.isEmpty();
        cn.edu.gtiit.game2048.Cell cell71 = cell69.clone();
        cn.edu.gtiit.game2048.Board board74 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int75 = board74.getScore();
        cn.edu.gtiit.game2048.Cell cell78 = board74.getCell(0, (int) ' ');
        boolean boolean79 = cell78.isEmpty();
        cn.edu.gtiit.game2048.Cell cell80 = cell78.clone();
        cn.edu.gtiit.game2048.Cell cell81 = cell80.clone();
        boolean boolean82 = cell69.canMergeWith(cell80);
        boolean boolean83 = cell61.canMergeWith(cell69);
        board50.setCell((int) (short) 1, (int) ' ', cell69);
        java.lang.String str85 = cell69.toString();
        boolean boolean86 = cell47.canMergeWith(cell69);
        cn.edu.gtiit.game2048.Cell cell87 = cell69.clone();
        boolean boolean88 = cell23.equals((java.lang.Object) cell69);
        boolean boolean89 = cell5.canMergeWith(cell69);
        boolean boolean90 = cell5.isEmpty();
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 0 + "'", int41 == 0);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + int58 + "' != '" + 0 + "'", int58 == 0);
        org.junit.Assert.assertNotNull(cell61);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + true + "'", boolean62 == true);
        org.junit.Assert.assertTrue("'" + int66 + "' != '" + 0 + "'", int66 == 0);
        org.junit.Assert.assertNotNull(cell69);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertNotNull(cell71);
        org.junit.Assert.assertTrue("'" + int75 + "' != '" + 0 + "'", int75 == 0);
        org.junit.Assert.assertNotNull(cell78);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + true + "'", boolean79 == true);
        org.junit.Assert.assertNotNull(cell80);
        org.junit.Assert.assertNotNull(cell81);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
        org.junit.Assert.assertEquals("'" + str85 + "' != '" + "." + "'", str85, ".");
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + false + "'", boolean86 == false);
        org.junit.Assert.assertNotNull(cell87);
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + true + "'", boolean88 == true);
        org.junit.Assert.assertTrue("'" + boolean89 + "' != '" + false + "'", boolean89 == false);
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + true + "'", boolean90 == true);
    }

    @Test
    public void test391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test391");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        boolean boolean9 = cell6.equals((java.lang.Object) (short) 100);
        boolean boolean10 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean14 = board13.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet15 = board13.getEmptyPositions();
        boolean boolean16 = board13.isFull();
        boolean boolean17 = board13.moveRight();
        cn.edu.gtiit.game2048.Cell cell20 = board13.getCell((int) (short) 0, 10);
        boolean boolean21 = cell6.canMergeWith(cell20);
        int int22 = cell6.getValue();
        java.lang.String str23 = cell6.toString();
        boolean boolean24 = cell6.isEmpty();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test392");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) -1);
        boolean boolean3 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test393");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isLosingBoard();
        boolean boolean5 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test394");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test395");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, (long) (byte) 100);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet3 = board2.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int7 = board6.getScore();
        cn.edu.gtiit.game2048.Cell cell10 = board6.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean12 = board6.isFull();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean16 = board15.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction17 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean18 = board15.move(direction17);
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int22 = board21.getScore();
        cn.edu.gtiit.game2048.Cell cell25 = board21.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board(board21);
        boolean boolean27 = board21.moveRight();
        cn.edu.gtiit.game2048.Board board30 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean31 = board30.hasEmptyCells();
        boolean boolean32 = board30.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction33 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean34 = board30.move(direction33);
        boolean boolean35 = board21.move(direction33);
        boolean boolean36 = board15.move(direction33);
        boolean boolean37 = board6.move(direction33);
        boolean boolean38 = board2.move(direction33);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + direction17 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction17.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + direction33 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction33.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
    }

    @Test
    public void test396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test396");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean12 = board11.hasEmptyCells();
        boolean boolean13 = board11.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = board11.move(direction14);
        boolean boolean16 = board2.move(direction14);
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean22 = board21.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet23 = board21.getEmptyPositions();
        boolean boolean24 = board21.isFull();
        boolean boolean25 = board21.moveRight();
        cn.edu.gtiit.game2048.Cell cell28 = board21.getCell((int) (short) 0, 10);
        board2.setCell(2, 10, cell28);
        cn.edu.gtiit.game2048.Board board32 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int33 = board32.getScore();
        cn.edu.gtiit.game2048.Cell cell36 = board32.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board37 = new cn.edu.gtiit.game2048.Board(board32);
        cn.edu.gtiit.game2048.Board board38 = new cn.edu.gtiit.game2048.Board(board37);
        boolean boolean40 = board38.equals((java.lang.Object) 'a');
        cn.edu.gtiit.game2048.Board board45 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean46 = board45.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet47 = board45.getEmptyPositions();
        boolean boolean48 = board45.isFull();
        boolean boolean49 = board45.moveRight();
        cn.edu.gtiit.game2048.Cell cell52 = board45.getCell((int) (short) 0, 10);
        boolean boolean53 = board45.addRandomTile();
        cn.edu.gtiit.game2048.Board board58 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int59 = board58.getScore();
        cn.edu.gtiit.game2048.Cell cell62 = board58.getCell(0, (int) ' ');
        boolean boolean63 = cell62.isEmpty();
        cn.edu.gtiit.game2048.Cell cell64 = cell62.clone();
        cn.edu.gtiit.game2048.Cell cell65 = cell64.clone();
        board45.setCell((int) ' ', 3, cell65);
        board38.setCell((int) (short) 10, (int) (byte) 1, cell65);
        boolean boolean68 = cell28.canMergeWith(cell65);
        cn.edu.gtiit.game2048.Board board71 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int72 = board71.getScore();
        cn.edu.gtiit.game2048.Cell cell75 = board71.getCell(0, (int) ' ');
        boolean boolean76 = cell75.isEmpty();
        cn.edu.gtiit.game2048.Board board79 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int80 = board79.getScore();
        cn.edu.gtiit.game2048.Cell cell83 = board79.getCell(0, (int) ' ');
        boolean boolean84 = cell83.isEmpty();
        cn.edu.gtiit.game2048.Cell cell85 = cell83.clone();
        cn.edu.gtiit.game2048.Board board88 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int89 = board88.getScore();
        cn.edu.gtiit.game2048.Cell cell92 = board88.getCell(0, (int) ' ');
        boolean boolean93 = cell92.isEmpty();
        cn.edu.gtiit.game2048.Cell cell94 = cell92.clone();
        cn.edu.gtiit.game2048.Cell cell95 = cell94.clone();
        boolean boolean96 = cell83.canMergeWith(cell94);
        boolean boolean97 = cell75.canMergeWith(cell83);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell98 = cell65.mergeWith(cell75);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(positionSet23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(positionSet47);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 0 + "'", int59 == 0);
        org.junit.Assert.assertNotNull(cell62);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertNotNull(cell64);
        org.junit.Assert.assertNotNull(cell65);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + int72 + "' != '" + 0 + "'", int72 == 0);
        org.junit.Assert.assertNotNull(cell75);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + true + "'", boolean76 == true);
        org.junit.Assert.assertTrue("'" + int80 + "' != '" + 0 + "'", int80 == 0);
        org.junit.Assert.assertNotNull(cell83);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + true + "'", boolean84 == true);
        org.junit.Assert.assertNotNull(cell85);
        org.junit.Assert.assertTrue("'" + int89 + "' != '" + 0 + "'", int89 == 0);
        org.junit.Assert.assertNotNull(cell92);
        org.junit.Assert.assertTrue("'" + boolean93 + "' != '" + true + "'", boolean93 == true);
        org.junit.Assert.assertNotNull(cell94);
        org.junit.Assert.assertNotNull(cell95);
        org.junit.Assert.assertTrue("'" + boolean96 + "' != '" + false + "'", boolean96 == false);
        org.junit.Assert.assertTrue("'" + boolean97 + "' != '" + false + "'", boolean97 == false);
    }

    @Test
    public void test397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test397");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(32);
    }

    @Test
    public void test398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test398");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.addRandomTile();
        boolean boolean10 = board2.addRandomTile();
        boolean boolean11 = board2.isFull();
        boolean boolean12 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test399");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(2, 2);
        int int11 = cell10.getValue();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        boolean boolean19 = cell18.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell20 = cell10.mergeWith(cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test400");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 10, (int) (byte) 1);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean6 = board5.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board5.getEmptyPositions();
        boolean boolean8 = board5.isFull();
        int int9 = board5.getMaxValue();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet10 = board5.getEmptyPositions();
        boolean boolean11 = board5.hasEmptyCells();
        int int12 = board5.getSize();
        boolean boolean13 = position2.equals((java.lang.Object) int12);
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean17 = board16.addRandomTile();
        boolean boolean18 = board16.moveUp();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet19 = board16.getEmptyPositions();
        boolean boolean20 = position2.equals((java.lang.Object) board16);
        int int21 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertNotNull(positionSet10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 52 + "'", int12 == 52);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(positionSet19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 1 + "'", int21 == 1);
    }

    @Test
    public void test401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test401");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) -1, 100L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test402");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        int int10 = cell8.getValue();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int14 = board13.getScore();
        cn.edu.gtiit.game2048.Cell cell17 = board13.getCell(0, (int) ' ');
        boolean boolean18 = cell17.isEmpty();
        cn.edu.gtiit.game2048.Cell cell19 = cell17.clone();
        cn.edu.gtiit.game2048.Cell cell20 = cell19.clone();
        java.lang.String str21 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell22 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell23 = cell22.clone();
        int int24 = cell23.getValue();
        boolean boolean25 = cell8.canMergeWith(cell23);
        java.lang.Class<?> wildcardClass26 = cell23.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(wildcardClass26);
    }

    @Test
    public void test403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test403");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 32);
    }

    @Test
    public void test404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test404");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.moveRight();
        boolean boolean11 = board2.isFull();
        boolean boolean12 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test405");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 1073741824);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getMaxValue();
        int int5 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test406");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.moveLeft();
        boolean boolean11 = board2.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell14 = board2.getCell((int) (short) 10, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 97) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test407");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int12 = board11.getScore();
        cn.edu.gtiit.game2048.Cell cell15 = board11.getCell(0, (int) ' ');
        boolean boolean16 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        boolean boolean19 = cell6.canMergeWith(cell17);
        boolean boolean20 = cell17.isEmpty();
        boolean boolean21 = cell17.isEmpty();
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean25 = board24.hasEmptyCells();
        boolean boolean26 = board24.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction27 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean28 = board24.move(direction27);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet29 = board24.getEmptyPositions();
        int int30 = board24.getSize();
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell((int) ' ');
        board24.setCell(10, (int) (short) 1, cell34);
        cn.edu.gtiit.game2048.Board board38 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean39 = board38.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet40 = board38.getEmptyPositions();
        boolean boolean41 = board38.isFull();
        boolean boolean42 = board38.moveRight();
        cn.edu.gtiit.game2048.Cell cell45 = board38.getCell((int) (short) 0, 10);
        boolean boolean46 = board38.addRandomTile();
        cn.edu.gtiit.game2048.Board board51 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int52 = board51.getScore();
        cn.edu.gtiit.game2048.Cell cell55 = board51.getCell(0, (int) ' ');
        boolean boolean56 = cell55.isEmpty();
        cn.edu.gtiit.game2048.Cell cell57 = cell55.clone();
        cn.edu.gtiit.game2048.Cell cell58 = cell57.clone();
        board38.setCell((int) ' ', 3, cell58);
        boolean boolean60 = board38.isFull();
        cn.edu.gtiit.game2048.Board board65 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int66 = board65.getScore();
        cn.edu.gtiit.game2048.Cell cell69 = board65.getCell(0, (int) ' ');
        boolean boolean70 = cell69.isEmpty();
        boolean boolean72 = cell69.equals((java.lang.Object) (short) 100);
        boolean boolean73 = cell69.isEmpty();
        cn.edu.gtiit.game2048.Board board76 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean77 = board76.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet78 = board76.getEmptyPositions();
        boolean boolean79 = board76.isFull();
        boolean boolean80 = board76.moveRight();
        cn.edu.gtiit.game2048.Cell cell83 = board76.getCell((int) (short) 0, 10);
        boolean boolean84 = cell69.canMergeWith(cell83);
        java.lang.String str85 = cell83.toString();
        board38.setCell(0, (int) ' ', cell83);
        boolean boolean87 = cell34.canMergeWith(cell83);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell88 = cell17.mergeWith(cell34);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + direction27 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction27.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(positionSet29);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 52 + "'", int30 == 52);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(positionSet40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 0 + "'", int52 == 0);
        org.junit.Assert.assertNotNull(cell55);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(cell57);
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + int66 + "' != '" + 0 + "'", int66 == 0);
        org.junit.Assert.assertNotNull(cell69);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + true + "'", boolean73 == true);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + true + "'", boolean77 == true);
        org.junit.Assert.assertNotNull(positionSet78);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + true + "'", boolean80 == true);
        org.junit.Assert.assertNotNull(cell83);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + false + "'", boolean84 == false);
        org.junit.Assert.assertEquals("'" + str85 + "' != '" + "." + "'", str85, ".");
        org.junit.Assert.assertTrue("'" + boolean87 + "' != '" + false + "'", boolean87 == false);
    }

    @Test
    public void test408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test408");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', 1073741824);
    }

    @Test
    public void test409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test409");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(100, (long) (byte) 0);
    }

    @Test
    public void test410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test410");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int12 = board11.getScore();
        cn.edu.gtiit.game2048.Cell cell15 = board11.getCell(0, (int) ' ');
        boolean boolean16 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        boolean boolean19 = cell6.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Cell cell20 = cell17.clone();
        java.lang.String str21 = cell17.toString();
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int25 = board24.getScore();
        cn.edu.gtiit.game2048.Cell cell28 = board24.getCell(0, (int) ' ');
        boolean boolean29 = cell28.isEmpty();
        cn.edu.gtiit.game2048.Cell cell30 = cell28.clone();
        cn.edu.gtiit.game2048.Board board33 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int34 = board33.getScore();
        cn.edu.gtiit.game2048.Cell cell37 = board33.getCell(0, (int) ' ');
        boolean boolean38 = cell37.isEmpty();
        cn.edu.gtiit.game2048.Cell cell39 = cell37.clone();
        cn.edu.gtiit.game2048.Cell cell40 = cell39.clone();
        boolean boolean41 = cell28.canMergeWith(cell39);
        cn.edu.gtiit.game2048.Board board44 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int45 = board44.getScore();
        cn.edu.gtiit.game2048.Cell cell48 = board44.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board51 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int52 = board51.getScore();
        cn.edu.gtiit.game2048.Cell cell55 = board51.getCell(0, (int) ' ');
        boolean boolean56 = cell55.isEmpty();
        cn.edu.gtiit.game2048.Cell cell57 = cell55.clone();
        cn.edu.gtiit.game2048.Board board60 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int61 = board60.getScore();
        cn.edu.gtiit.game2048.Cell cell64 = board60.getCell(0, (int) ' ');
        boolean boolean65 = cell64.isEmpty();
        cn.edu.gtiit.game2048.Cell cell66 = cell64.clone();
        cn.edu.gtiit.game2048.Cell cell67 = cell66.clone();
        boolean boolean68 = cell55.canMergeWith(cell66);
        boolean boolean69 = cell48.canMergeWith(cell55);
        boolean boolean70 = cell39.canMergeWith(cell55);
        boolean boolean71 = cell17.equals((java.lang.Object) boolean70);
        int int72 = cell17.getValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 0 + "'", int45 == 0);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 0 + "'", int52 == 0);
        org.junit.Assert.assertNotNull(cell55);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(cell57);
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + 0 + "'", int61 == 0);
        org.junit.Assert.assertNotNull(cell64);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertNotNull(cell66);
        org.junit.Assert.assertNotNull(cell67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + int72 + "' != '" + 0 + "'", int72 == 0);
    }

    @Test
    public void test411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test411");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.isWinningBoard();
        boolean boolean12 = board2.equals((java.lang.Object) 10L);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test412");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, (long) 10);
        cn.edu.gtiit.game2048.Cell cell5 = board2.getCell(32, (int) (byte) 10);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean9 = board8.isWinningBoard();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        boolean boolean19 = cell18.isEmpty();
        cn.edu.gtiit.game2048.Cell cell20 = cell18.clone();
        cn.edu.gtiit.game2048.Cell cell21 = cell20.clone();
        java.lang.String str22 = cell20.toString();
        cn.edu.gtiit.game2048.Cell cell23 = cell20.clone();
        cn.edu.gtiit.game2048.Cell cell24 = cell23.clone();
        board8.setCell(1, 10, cell24);
        boolean boolean26 = board8.moveRight();
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Cell cell33 = board29.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board34 = new cn.edu.gtiit.game2048.Board(board29);
        boolean boolean35 = board29.moveRight();
        cn.edu.gtiit.game2048.Board board38 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean39 = board38.hasEmptyCells();
        boolean boolean40 = board38.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction41 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean42 = board38.move(direction41);
        boolean boolean43 = board29.move(direction41);
        boolean boolean44 = board8.move(direction41);
        boolean boolean45 = board2.move(direction41);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + direction41 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction41.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
    }

    @Test
    public void test413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test413");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        java.lang.String str10 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell8.clone();
        boolean boolean12 = cell11.isEmpty();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test414");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.moveRight();
        boolean boolean11 = board2.isFull();
        boolean boolean12 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test415");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 1, (long) 0);
        int int3 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test416");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, 100);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = board5.moveRight();
        boolean boolean8 = board5.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board5);
        cn.edu.gtiit.game2048.Cell cell12 = board5.getCell((int) (short) 1, (int) (short) 1);
        boolean boolean13 = position2.equals((java.lang.Object) cell12);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test417");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int16 = board15.getScore();
        cn.edu.gtiit.game2048.Cell cell19 = board15.getCell(0, (int) ' ');
        boolean boolean20 = cell19.isEmpty();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell22 = cell21.clone();
        board2.setCell((int) ' ', 3, cell22);
        boolean boolean24 = board2.isFull();
        boolean boolean25 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board28 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        cn.edu.gtiit.game2048.Board board31 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean32 = board31.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction33 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean34 = board31.move(direction33);
        boolean boolean35 = board28.move(direction33);
        boolean boolean36 = board28.isFull();
        boolean boolean37 = board2.equals((java.lang.Object) boolean36);
        boolean boolean38 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + direction33 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction33.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
    }

    @Test
    public void test418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test418");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(2, 2);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int14 = board13.getScore();
        cn.edu.gtiit.game2048.Cell cell17 = board13.getCell(0, (int) ' ');
        boolean boolean18 = cell17.isEmpty();
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int22 = board21.getScore();
        cn.edu.gtiit.game2048.Cell cell25 = board21.getCell(0, (int) ' ');
        boolean boolean26 = cell25.isEmpty();
        cn.edu.gtiit.game2048.Cell cell27 = cell25.clone();
        cn.edu.gtiit.game2048.Board board30 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int31 = board30.getScore();
        cn.edu.gtiit.game2048.Cell cell34 = board30.getCell(0, (int) ' ');
        boolean boolean35 = cell34.isEmpty();
        cn.edu.gtiit.game2048.Cell cell36 = cell34.clone();
        cn.edu.gtiit.game2048.Cell cell37 = cell36.clone();
        boolean boolean38 = cell25.canMergeWith(cell36);
        boolean boolean39 = cell17.canMergeWith(cell25);
        int int40 = cell25.getValue();
        boolean boolean41 = cell10.canMergeWith(cell25);
        cn.edu.gtiit.game2048.Cell cell42 = cell10.clone();
        cn.edu.gtiit.game2048.Board board45 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int46 = board45.getScore();
        cn.edu.gtiit.game2048.Cell cell49 = board45.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board50 = new cn.edu.gtiit.game2048.Board(board45);
        boolean boolean51 = board45.isFull();
        boolean boolean52 = board45.isWinningBoard();
        boolean boolean53 = board45.moveLeft();
        boolean boolean54 = cell42.equals((java.lang.Object) boolean53);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 0 + "'", int40 == 0);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 0 + "'", int46 == 0);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
    }

    @Test
    public void test419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test419");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet3 = board2.getEmptyPositions();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isFull();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 1, (int) (short) 1);
        boolean boolean10 = board2.isWinningBoard();
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test420");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        int int8 = board7.getMaxValue();
        boolean boolean9 = board7.moveLeft();
        java.lang.Class<?> wildcardClass10 = board7.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test421");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 1);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(52, 1)" + "'", str4, "(52, 1)");
    }

    @Test
    public void test422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test422");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test423");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean6 = board5.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean8 = board5.move(direction7);
        boolean boolean9 = board2.move(direction7);
        int int10 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + direction7 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction7.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test424");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean6 = board2.equals((java.lang.Object) (byte) 0);
        int int7 = board2.getMaxValue();
        int int8 = board2.getMaxValue();
        int int9 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        boolean boolean17 = cell16.isEmpty();
        boolean boolean19 = cell16.equals((java.lang.Object) (short) 100);
        java.lang.String str20 = cell16.toString();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (byte) 1);
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean27 = board26.moveDown();
        int int28 = board26.getMaxValue();
        boolean boolean29 = board26.isWinningBoard();
        boolean boolean30 = board26.moveRight();
        cn.edu.gtiit.game2048.Board board33 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean34 = board33.addRandomTile();
        cn.edu.gtiit.game2048.Board board37 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int38 = board37.getScore();
        cn.edu.gtiit.game2048.Cell cell41 = board37.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board42 = new cn.edu.gtiit.game2048.Board(board37);
        boolean boolean43 = board37.moveRight();
        cn.edu.gtiit.game2048.Board board46 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean47 = board46.hasEmptyCells();
        boolean boolean48 = board46.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction49 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean50 = board46.move(direction49);
        boolean boolean51 = board37.move(direction49);
        boolean boolean52 = board33.move(direction49);
        boolean boolean53 = board26.move(direction49);
        boolean boolean54 = board23.move(direction49);
        boolean boolean55 = cell16.equals((java.lang.Object) direction49);
        boolean boolean56 = board2.move(direction49);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 2 + "'", int28 == 2);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertTrue("'" + direction49 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction49.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
    }

    @Test
    public void test425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test425");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((-1), (long) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test426");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean6 = board2.equals((java.lang.Object) (byte) 0);
        boolean boolean7 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int11 = board10.getScore();
        cn.edu.gtiit.game2048.Cell cell14 = board10.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board10);
        boolean boolean16 = board10.moveRight();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean20 = board19.hasEmptyCells();
        boolean boolean21 = board19.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction22 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean23 = board19.move(direction22);
        boolean boolean24 = board10.move(direction22);
        boolean boolean25 = board2.move(direction22);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + direction22 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction22.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test427");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int12 = board11.getScore();
        cn.edu.gtiit.game2048.Cell cell15 = board11.getCell(0, (int) ' ');
        boolean boolean16 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        boolean boolean19 = cell6.canMergeWith(cell17);
        boolean boolean20 = cell17.isEmpty();
        boolean boolean21 = cell17.isEmpty();
        cn.edu.gtiit.game2048.Cell cell22 = cell17.clone();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(cell22);
    }

    @Test
    public void test428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test428");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) ' ');
        boolean boolean3 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test429");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        java.lang.String str3 = position2.toString();
        boolean boolean5 = position2.equals((java.lang.Object) '4');
        int int6 = position2.col();
        java.lang.String str7 = position2.toString();
        int int8 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 100)" + "'", str3, "(-1, 100)");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(-1, 100)" + "'", str7, "(-1, 100)");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
    }

    @Test
    public void test430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test430");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int11 = board10.getScore();
        cn.edu.gtiit.game2048.Cell cell14 = board10.getCell(0, (int) ' ');
        boolean boolean15 = cell14.isEmpty();
        cn.edu.gtiit.game2048.Cell cell16 = cell14.clone();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int20 = board19.getScore();
        cn.edu.gtiit.game2048.Cell cell23 = board19.getCell(0, (int) ' ');
        boolean boolean24 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        cn.edu.gtiit.game2048.Cell cell26 = cell25.clone();
        boolean boolean27 = cell14.canMergeWith(cell25);
        boolean boolean28 = cell6.canMergeWith(cell14);
        boolean boolean30 = cell6.equals((java.lang.Object) "(0, 32)");
        java.lang.String str31 = cell6.toString();
        boolean boolean32 = cell6.isEmpty();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test431");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) -1, (int) (short) 100);
        java.lang.String str3 = position2.toString();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean7 = board6.hasEmptyCells();
        boolean boolean8 = board6.moveUp();
        boolean boolean9 = board6.isWinningBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet10 = board6.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean15 = board13.move(direction14);
        boolean boolean16 = board6.move(direction14);
        boolean boolean17 = position2.equals((java.lang.Object) boolean16);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 100)" + "'", str3, "(-1, 100)");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(positionSet10);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test432");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.moveRight();
        boolean boolean11 = board2.isWinningBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet12 = board2.getEmptyPositions();
        boolean boolean13 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean17 = board16.hasEmptyCells();
        int int18 = board16.getScore();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board(board16);
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean23 = board22.hasEmptyCells();
        boolean boolean24 = board22.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction25 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean26 = board22.move(direction25);
        boolean boolean27 = board16.move(direction25);
        boolean boolean28 = board2.move(direction25);
        boolean boolean29 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(positionSet12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + direction25 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction25.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
    }

    @Test
    public void test433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test433");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean3 = board2.moveDown();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int11 = board10.getScore();
        cn.edu.gtiit.game2048.Cell cell14 = board10.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board10);
        boolean boolean16 = board10.moveRight();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean20 = board19.hasEmptyCells();
        boolean boolean21 = board19.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction22 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean23 = board19.move(direction22);
        boolean boolean24 = board10.move(direction22);
        boolean boolean25 = board7.move(direction22);
        boolean boolean26 = board2.move(direction22);
        boolean boolean27 = board2.moveDown();
        boolean boolean28 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + direction22 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction22.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test434");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) ' ', (int) ' ');
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
    }

    @Test
    public void test435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test435");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 100)" + "'", str3, "(-1, 100)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(-1, 100)" + "'", str5, "(-1, 100)");
    }

    @Test
    public void test436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test436");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean11 = board10.moveLeft();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell14 = board10.getCell((int) (short) 100, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, -1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test437");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean5 = board2.move(direction4);
        boolean boolean7 = board2.equals((java.lang.Object) (-1L));
        boolean boolean8 = board2.isFull();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell((int) '4', (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 0) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test438");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) ' ', (int) (byte) -1);
    }

    @Test
    public void test439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test439");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) (byte) 0);
    }

    @Test
    public void test440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test440");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int12 = board11.getScore();
        cn.edu.gtiit.game2048.Cell cell15 = board11.getCell(0, (int) ' ');
        boolean boolean16 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell18 = cell17.clone();
        boolean boolean19 = cell6.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int23 = board22.getScore();
        cn.edu.gtiit.game2048.Cell cell26 = board22.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board27 = new cn.edu.gtiit.game2048.Board(board22);
        boolean boolean28 = board22.isFull();
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board(board22);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Board board33 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean34 = board33.hasEmptyCells();
        int int35 = board33.getScore();
        cn.edu.gtiit.game2048.Board board36 = new cn.edu.gtiit.game2048.Board(board33);
        boolean boolean37 = board33.isLosingBoard();
        cn.edu.gtiit.game2048.Board board40 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean41 = board40.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction42 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean43 = board40.move(direction42);
        boolean boolean44 = board33.equals((java.lang.Object) boolean43);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet45 = board33.getEmptyPositions();
        boolean boolean46 = board29.equals((java.lang.Object) board33);
        boolean boolean47 = board29.moveRight();
        boolean boolean48 = cell6.equals((java.lang.Object) boolean47);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + direction42 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction42.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(positionSet45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
    }

    @Test
    public void test441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test441");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, 0L);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test442");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        boolean boolean12 = board8.hasEmptyCells();
        boolean boolean13 = board8.hasEmptyCells();
        boolean boolean14 = board8.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test443");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        int int9 = board2.getMaxValue();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet10 = board2.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertNotNull(positionSet10);
    }

    @Test
    public void test444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test444");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test445");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        int int2 = cell1.getValue();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int6 = board5.getScore();
        cn.edu.gtiit.game2048.Cell cell9 = board5.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        boolean boolean17 = cell16.isEmpty();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int22 = board21.getScore();
        cn.edu.gtiit.game2048.Cell cell25 = board21.getCell(0, (int) ' ');
        boolean boolean26 = cell25.isEmpty();
        cn.edu.gtiit.game2048.Cell cell27 = cell25.clone();
        cn.edu.gtiit.game2048.Cell cell28 = cell27.clone();
        boolean boolean29 = cell16.canMergeWith(cell27);
        boolean boolean30 = cell9.canMergeWith(cell16);
        cn.edu.gtiit.game2048.Cell cell31 = cell9.clone();
        boolean boolean32 = cell1.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell33 = cell9.clone();
        cn.edu.gtiit.game2048.Board board36 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int37 = board36.getScore();
        cn.edu.gtiit.game2048.Cell cell40 = board36.getCell(0, (int) ' ');
        boolean boolean41 = cell40.isEmpty();
        cn.edu.gtiit.game2048.Cell cell42 = cell40.clone();
        cn.edu.gtiit.game2048.Cell cell43 = cell42.clone();
        java.lang.String str44 = cell42.toString();
        cn.edu.gtiit.game2048.Cell cell45 = cell42.clone();
        cn.edu.gtiit.game2048.Cell cell46 = cell45.clone();
        int int47 = cell46.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell48 = cell33.mergeWith(cell46);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
    }

    @Test
    public void test446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test446");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, 100L);
        boolean boolean3 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test447");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.isFull();
        int int11 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test448");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        int int10 = cell8.getValue();
        boolean boolean11 = cell8.isEmpty();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test449");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isWinningBoard();
        int int11 = board9.getSize();
        int int12 = board9.getMaxValue();
        boolean boolean13 = board9.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test450");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int5 = board4.getScore();
        cn.edu.gtiit.game2048.Cell cell8 = board4.getCell(0, (int) ' ');
        int int9 = cell8.getValue();
        boolean boolean10 = cell0.canMergeWith(cell8);
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        cn.edu.gtiit.game2048.Cell cell13 = cell12.clone();
        cn.edu.gtiit.game2048.Cell cell14 = cell13.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cell14.clone();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell16 = cell0.mergeWith(cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
    }

    @Test
    public void test451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test451");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.addRandomTile();
        boolean boolean10 = board2.moveUp();
        boolean boolean11 = board2.hasEmptyCells();
        boolean boolean12 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test452");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board7.moveRight();
        int int9 = board7.getMaxValue();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board(board14);
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board(board19);
        boolean boolean21 = board20.hasEmptyCells();
        boolean boolean22 = board20.moveLeft();
        cn.edu.gtiit.game2048.Board board27 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int28 = board27.getScore();
        cn.edu.gtiit.game2048.Cell cell31 = board27.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board34 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int35 = board34.getScore();
        cn.edu.gtiit.game2048.Cell cell38 = board34.getCell(0, (int) ' ');
        boolean boolean39 = cell38.isEmpty();
        cn.edu.gtiit.game2048.Cell cell40 = cell38.clone();
        cn.edu.gtiit.game2048.Board board43 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int44 = board43.getScore();
        cn.edu.gtiit.game2048.Cell cell47 = board43.getCell(0, (int) ' ');
        boolean boolean48 = cell47.isEmpty();
        cn.edu.gtiit.game2048.Cell cell49 = cell47.clone();
        cn.edu.gtiit.game2048.Cell cell50 = cell49.clone();
        boolean boolean51 = cell38.canMergeWith(cell49);
        boolean boolean52 = cell31.canMergeWith(cell38);
        java.lang.String str53 = cell31.toString();
        cn.edu.gtiit.game2048.Board board56 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean57 = board56.hasEmptyCells();
        boolean boolean58 = board56.moveUp();
        boolean boolean59 = board56.isWinningBoard();
        boolean boolean60 = cell31.equals((java.lang.Object) boolean59);
        board20.setCell((int) (byte) 0, 0, cell31);
        cn.edu.gtiit.game2048.Board board64 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int65 = board64.getScore();
        cn.edu.gtiit.game2048.Cell cell68 = board64.getCell(0, (int) ' ');
        boolean boolean69 = cell68.isEmpty();
        cn.edu.gtiit.game2048.Cell cell70 = cell68.clone();
        cn.edu.gtiit.game2048.Cell cell71 = cell70.clone();
        java.lang.String str72 = cell70.toString();
        cn.edu.gtiit.game2048.Cell cell73 = cell70.clone();
        java.lang.Object obj74 = null;
        boolean boolean75 = cell70.equals(obj74);
        java.lang.String str76 = cell70.toString();
        int int77 = cell70.getValue();
        cn.edu.gtiit.game2048.Cell cell78 = cell70.clone();
        boolean boolean79 = cell31.equals((java.lang.Object) cell70);
        // The following exception was thrown during execution in test generation
        try {
            board7.setCell((int) (short) 100, 1, cell31);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + 0 + "'", int44 == 0);
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + int65 + "' != '" + 0 + "'", int65 == 0);
        org.junit.Assert.assertNotNull(cell68);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertNotNull(cell70);
        org.junit.Assert.assertNotNull(cell71);
        org.junit.Assert.assertEquals("'" + str72 + "' != '" + "." + "'", str72, ".");
        org.junit.Assert.assertNotNull(cell73);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertEquals("'" + str76 + "' != '" + "." + "'", str76, ".");
        org.junit.Assert.assertTrue("'" + int77 + "' != '" + 0 + "'", int77 == 0);
        org.junit.Assert.assertNotNull(cell78);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + true + "'", boolean79 == true);
    }

    @Test
    public void test453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test453");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean4 = board3.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet5 = board3.getEmptyPositions();
        boolean boolean6 = board3.isFull();
        boolean boolean7 = board3.moveRight();
        cn.edu.gtiit.game2048.Cell cell10 = board3.getCell((int) (short) 0, 10);
        int int11 = board3.getSize();
        boolean boolean12 = cell0.equals((java.lang.Object) board3);
        boolean boolean13 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test454");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean13 = board12.isWinningBoard();
        boolean boolean14 = board12.isFull();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int20 = board19.getScore();
        cn.edu.gtiit.game2048.Cell cell23 = board19.getCell(0, (int) ' ');
        boolean boolean24 = cell23.isEmpty();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        cn.edu.gtiit.game2048.Cell cell26 = cell25.clone();
        boolean boolean27 = cell26.isEmpty();
        cn.edu.gtiit.game2048.Board board30 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int31 = board30.getScore();
        cn.edu.gtiit.game2048.Cell cell34 = board30.getCell(0, (int) ' ');
        boolean boolean35 = cell34.isEmpty();
        cn.edu.gtiit.game2048.Board board38 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int39 = board38.getScore();
        cn.edu.gtiit.game2048.Cell cell42 = board38.getCell(0, (int) ' ');
        boolean boolean43 = cell42.isEmpty();
        cn.edu.gtiit.game2048.Cell cell44 = cell42.clone();
        cn.edu.gtiit.game2048.Board board47 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int48 = board47.getScore();
        cn.edu.gtiit.game2048.Cell cell51 = board47.getCell(0, (int) ' ');
        boolean boolean52 = cell51.isEmpty();
        cn.edu.gtiit.game2048.Cell cell53 = cell51.clone();
        cn.edu.gtiit.game2048.Cell cell54 = cell53.clone();
        boolean boolean55 = cell42.canMergeWith(cell53);
        boolean boolean56 = cell34.canMergeWith(cell42);
        boolean boolean58 = cell34.equals((java.lang.Object) "(0, 32)");
        boolean boolean59 = cell26.canMergeWith(cell34);
        cn.edu.gtiit.game2048.Board board62 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int63 = board62.getScore();
        cn.edu.gtiit.game2048.Cell cell66 = board62.getCell(0, (int) ' ');
        boolean boolean67 = cell66.isEmpty();
        cn.edu.gtiit.game2048.Cell cell68 = cell66.clone();
        cn.edu.gtiit.game2048.Cell cell69 = cell68.clone();
        java.lang.String str70 = cell68.toString();
        cn.edu.gtiit.game2048.Cell cell71 = cell68.clone();
        java.lang.Object obj72 = null;
        boolean boolean73 = cell68.equals(obj72);
        cn.edu.gtiit.game2048.Cell cell74 = cell68.clone();
        boolean boolean75 = cell26.equals((java.lang.Object) cell68);
        // The following exception was thrown during execution in test generation
        try {
            board12.setCell((int) (short) 1, (int) (short) 100, cell68);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + 0 + "'", int48 == 0);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertNotNull(cell54);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + int63 + "' != '" + 0 + "'", int63 == 0);
        org.junit.Assert.assertNotNull(cell66);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + true + "'", boolean67 == true);
        org.junit.Assert.assertNotNull(cell68);
        org.junit.Assert.assertNotNull(cell69);
        org.junit.Assert.assertEquals("'" + str70 + "' != '" + "." + "'", str70, ".");
        org.junit.Assert.assertNotNull(cell71);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertNotNull(cell74);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + true + "'", boolean75 == true);
    }

    @Test
    public void test455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test455");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board12);
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board17);
        boolean boolean20 = board18.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet21 = board18.getEmptyPositions();
        boolean boolean22 = position2.equals((java.lang.Object) positionSet21);
        int int23 = position2.col();
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int27 = board26.getScore();
        cn.edu.gtiit.game2048.Cell cell30 = board26.getCell(0, (int) ' ');
        boolean boolean31 = cell30.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        cn.edu.gtiit.game2048.Cell cell33 = cell32.clone();
        java.lang.String str34 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell35 = cell32.clone();
        java.lang.Object obj36 = null;
        boolean boolean37 = cell32.equals(obj36);
        cn.edu.gtiit.game2048.Cell cell38 = cell32.clone();
        java.lang.String str39 = cell38.toString();
        boolean boolean40 = position2.equals((java.lang.Object) cell38);
        cn.edu.gtiit.game2048.Cell cell41 = cell38.clone();
        cn.edu.gtiit.game2048.Cell cell42 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str43 = cell42.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell44 = cell38.mergeWith(cell42);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(positionSet21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 100 + "'", int23 == 100);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
    }

    @Test
    public void test456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test456");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test457");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveRight();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(positionSet7);
    }

    @Test
    public void test458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test458");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) ' ');
    }

    @Test
    public void test459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test459");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board2.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test460");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.moveLeft();
        boolean boolean11 = board2.moveUp();
        int int12 = board2.getSize();
        int int13 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 52 + "'", int12 == 52);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
    }

    @Test
    public void test461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test461");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        int int8 = board2.getSize();
        boolean boolean9 = board2.hasEmptyCells();
        int int10 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test462");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        java.lang.String str3 = position2.toString();
        boolean boolean5 = position2.equals((java.lang.Object) '4');
        int int6 = position2.col();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean10 = board9.hasEmptyCells();
        boolean boolean11 = position2.equals((java.lang.Object) board9);
        boolean boolean12 = board9.isWinningBoard();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 100)" + "'", str3, "(-1, 100)");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test463");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet3 = board2.getEmptyPositions();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isFull();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.moveLeft();
        boolean boolean8 = board2.hasEmptyCells();
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test464");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean10 = board8.equals((java.lang.Object) 'a');
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet11 = board8.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean13 = board8.moveDown();
        int int14 = board8.getSize();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean18 = board17.hasEmptyCells();
        boolean boolean19 = board17.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction20 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean21 = board17.move(direction20);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet22 = board17.getEmptyPositions();
        boolean boolean23 = board17.moveRight();
        boolean boolean24 = board17.addRandomTile();
        boolean boolean25 = board17.addRandomTile();
        cn.edu.gtiit.game2048.Board board28 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean29 = board28.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction30 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean31 = board28.move(direction30);
        cn.edu.gtiit.game2048.Board board34 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int35 = board34.getScore();
        cn.edu.gtiit.game2048.Cell cell38 = board34.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board39 = new cn.edu.gtiit.game2048.Board(board34);
        boolean boolean40 = board34.moveRight();
        cn.edu.gtiit.game2048.Board board43 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean44 = board43.hasEmptyCells();
        boolean boolean45 = board43.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction46 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean47 = board43.move(direction46);
        boolean boolean48 = board34.move(direction46);
        boolean boolean49 = board28.move(direction46);
        boolean boolean50 = board17.move(direction46);
        boolean boolean51 = board8.move(direction46);
        boolean boolean52 = board8.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 52 + "'", int14 == 52);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + direction20 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction20.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(positionSet22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + direction30 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction30.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + direction46 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction46.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
    }

    @Test
    public void test465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test465");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test466");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.moveRight();
        int int11 = board9.getScore();
        java.lang.Class<?> wildcardClass12 = board9.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test467");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Cell cell10 = cell8.clone();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
    }

    @Test
    public void test468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test468");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        int int8 = board2.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board2.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        boolean boolean19 = cell18.isEmpty();
        cn.edu.gtiit.game2048.Cell cell20 = cell18.clone();
        cn.edu.gtiit.game2048.Cell cell21 = cell20.clone();
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int25 = board24.getScore();
        cn.edu.gtiit.game2048.Cell cell28 = board24.getCell(0, (int) ' ');
        boolean boolean29 = cell28.isEmpty();
        cn.edu.gtiit.game2048.Cell cell30 = cell28.clone();
        cn.edu.gtiit.game2048.Cell cell31 = cell30.clone();
        java.lang.String str32 = cell30.toString();
        boolean boolean33 = cell30.isEmpty();
        boolean boolean34 = cell20.canMergeWith(cell30);
        board2.setCell(0, (int) (short) 10, cell20);
        boolean boolean36 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertNotNull(positionSet9);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
    }

    @Test
    public void test469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test469");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean6 = board2.equals((java.lang.Object) (byte) 0);
        int int7 = board2.getMaxValue();
        int int8 = board2.getMaxValue();
        int int9 = board2.getMaxValue();
        boolean boolean10 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test470");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        int int8 = board7.getMaxValue();
        int int9 = board7.getSize();
        int int10 = board7.getSize();
        boolean boolean11 = board7.hasEmptyCells();
        java.lang.Class<?> wildcardClass12 = board7.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test471");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        java.lang.String str10 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell8.clone();
        java.lang.Object obj12 = null;
        boolean boolean13 = cell8.equals(obj12);
        cn.edu.gtiit.game2048.Cell cell14 = cell8.clone();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean18 = board17.hasEmptyCells();
        boolean boolean19 = board17.moveUp();
        boolean boolean20 = board17.addRandomTile();
        boolean boolean21 = cell8.equals((java.lang.Object) boolean20);
        int int22 = cell8.getValue();
        java.lang.String str23 = cell8.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
    }

    @Test
    public void test472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test472");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        int int6 = board2.getMaxValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (byte) 100, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test473");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int10 = board9.getScore();
        cn.edu.gtiit.game2048.Cell cell13 = board9.getCell(0, (int) ' ');
        boolean boolean14 = cell13.isEmpty();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int18 = board17.getScore();
        cn.edu.gtiit.game2048.Cell cell21 = board17.getCell(0, (int) ' ');
        boolean boolean22 = cell21.isEmpty();
        cn.edu.gtiit.game2048.Cell cell23 = cell21.clone();
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int27 = board26.getScore();
        cn.edu.gtiit.game2048.Cell cell30 = board26.getCell(0, (int) ' ');
        boolean boolean31 = cell30.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        cn.edu.gtiit.game2048.Cell cell33 = cell32.clone();
        boolean boolean34 = cell21.canMergeWith(cell32);
        boolean boolean35 = cell13.canMergeWith(cell21);
        board2.setCell((int) (short) 1, (int) ' ', cell21);
        boolean boolean37 = board2.moveRight();
        boolean boolean38 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
    }

    @Test
    public void test474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test474");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet8 = board7.getEmptyPositions();
        boolean boolean9 = board7.hasEmptyCells();
        boolean boolean10 = board7.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test475");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean8 = board7.hasEmptyCells();
        boolean boolean9 = position2.equals((java.lang.Object) boolean8);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board12);
        boolean boolean18 = board12.isFull();
        boolean boolean19 = board12.isWinningBoard();
        boolean boolean20 = position2.equals((java.lang.Object) board12);
        int int21 = position2.col();
        int int22 = position2.col();
        int int23 = position2.row();
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int27 = board26.getScore();
        cn.edu.gtiit.game2048.Cell cell30 = board26.getCell(0, (int) ' ');
        boolean boolean31 = cell30.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        cn.edu.gtiit.game2048.Board board35 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean36 = board35.hasEmptyCells();
        boolean boolean37 = board35.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction38 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean39 = board35.move(direction38);
        boolean boolean40 = cell32.equals((java.lang.Object) boolean39);
        int int41 = cell32.getValue();
        java.lang.String str42 = cell32.toString();
        boolean boolean43 = position2.equals((java.lang.Object) cell32);
        int int44 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 100 + "'", int21 == 100);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 100 + "'", int22 == 100);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + direction38 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction38.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 0 + "'", int41 == 0);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + 100 + "'", int44 == 100);
    }

    @Test
    public void test476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test476");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell11 = board2.getCell(0, 4);
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int17 = board16.getScore();
        cn.edu.gtiit.game2048.Cell cell20 = board16.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int24 = board23.getScore();
        cn.edu.gtiit.game2048.Cell cell27 = board23.getCell(0, (int) ' ');
        boolean boolean28 = cell27.isEmpty();
        cn.edu.gtiit.game2048.Cell cell29 = cell27.clone();
        cn.edu.gtiit.game2048.Board board32 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int33 = board32.getScore();
        cn.edu.gtiit.game2048.Cell cell36 = board32.getCell(0, (int) ' ');
        boolean boolean37 = cell36.isEmpty();
        cn.edu.gtiit.game2048.Cell cell38 = cell36.clone();
        cn.edu.gtiit.game2048.Cell cell39 = cell38.clone();
        boolean boolean40 = cell27.canMergeWith(cell38);
        boolean boolean41 = cell20.canMergeWith(cell27);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) 100, (int) '#', cell20);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 35) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
    }

    @Test
    public void test477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test477");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (short) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 0)" + "'", str3, "(0, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 0)" + "'", str5, "(0, 0)");
    }

    @Test
    public void test478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test478");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int8 = board7.getScore();
        cn.edu.gtiit.game2048.Cell cell11 = board7.getCell(0, (int) ' ');
        boolean boolean12 = cell11.isEmpty();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean17 = board16.hasEmptyCells();
        boolean boolean18 = board16.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction19 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean20 = board16.move(direction19);
        boolean boolean21 = cell13.equals((java.lang.Object) boolean20);
        boolean boolean22 = board2.equals((java.lang.Object) boolean21);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + direction19 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction19.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test479");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet8 = board2.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertNotNull(positionSet8);
    }

    @Test
    public void test480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test480");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean5 = board2.move(direction4);
        boolean boolean7 = board2.equals((java.lang.Object) (-1L));
        int int8 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
    }

    @Test
    public void test481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test481");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean5 = board2.move(direction4);
        boolean boolean7 = board2.equals((java.lang.Object) (-1L));
        int int8 = board2.getSize();
        boolean boolean9 = board2.moveUp();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet10 = board2.getEmptyPositions();
        boolean boolean11 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(positionSet10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test482");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(2, 2);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int14 = board13.getScore();
        cn.edu.gtiit.game2048.Cell cell17 = board13.getCell(0, (int) ' ');
        boolean boolean18 = cell17.isEmpty();
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int22 = board21.getScore();
        cn.edu.gtiit.game2048.Cell cell25 = board21.getCell(0, (int) ' ');
        boolean boolean26 = cell25.isEmpty();
        cn.edu.gtiit.game2048.Cell cell27 = cell25.clone();
        cn.edu.gtiit.game2048.Board board30 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int31 = board30.getScore();
        cn.edu.gtiit.game2048.Cell cell34 = board30.getCell(0, (int) ' ');
        boolean boolean35 = cell34.isEmpty();
        cn.edu.gtiit.game2048.Cell cell36 = cell34.clone();
        cn.edu.gtiit.game2048.Cell cell37 = cell36.clone();
        boolean boolean38 = cell25.canMergeWith(cell36);
        boolean boolean39 = cell17.canMergeWith(cell25);
        int int40 = cell25.getValue();
        boolean boolean41 = cell10.canMergeWith(cell25);
        int int42 = cell10.getValue();
        java.lang.String str43 = cell10.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 0 + "'", int40 == 0);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
    }

    @Test
    public void test483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test483");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.isFull();
        boolean boolean10 = board2.isLosingBoard();
        int int11 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test484");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.moveUp();
        int int8 = board2.getScore();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell(1, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, -1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test485");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        java.lang.String str10 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell8.clone();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        boolean boolean19 = cell18.isEmpty();
        cn.edu.gtiit.game2048.Cell cell20 = cell18.clone();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean24 = board23.hasEmptyCells();
        int int25 = board23.getScore();
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board(board23);
        boolean boolean27 = cell20.equals((java.lang.Object) board23);
        boolean boolean28 = cell11.equals((java.lang.Object) cell20);
        cn.edu.gtiit.game2048.Cell cell29 = cell20.clone();
        boolean boolean30 = cell29.isEmpty();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test486");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean18 = board17.hasEmptyCells();
        boolean boolean19 = board17.moveDown();
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int25 = board24.getScore();
        cn.edu.gtiit.game2048.Cell cell28 = board24.getCell(0, (int) ' ');
        boolean boolean29 = cell28.isEmpty();
        cn.edu.gtiit.game2048.Board board32 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int33 = board32.getScore();
        cn.edu.gtiit.game2048.Cell cell36 = board32.getCell(0, (int) ' ');
        boolean boolean37 = cell36.isEmpty();
        cn.edu.gtiit.game2048.Cell cell38 = cell36.clone();
        cn.edu.gtiit.game2048.Board board41 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int42 = board41.getScore();
        cn.edu.gtiit.game2048.Cell cell45 = board41.getCell(0, (int) ' ');
        boolean boolean46 = cell45.isEmpty();
        cn.edu.gtiit.game2048.Cell cell47 = cell45.clone();
        cn.edu.gtiit.game2048.Cell cell48 = cell47.clone();
        boolean boolean49 = cell36.canMergeWith(cell47);
        boolean boolean50 = cell28.canMergeWith(cell36);
        board17.setCell((int) (short) 1, (int) ' ', cell36);
        boolean boolean52 = cell13.canMergeWith(cell36);
        board2.setCell(32, (int) (short) 10, cell36);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
    }

    @Test
    public void test487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test487");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, 0L);
        boolean boolean4 = board2.equals((java.lang.Object) "(0, 0)");
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.moveUp();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet8 = board2.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int12 = board11.getScore();
        cn.edu.gtiit.game2048.Cell cell15 = board11.getCell(0, (int) ' ');
        boolean boolean16 = cell15.isEmpty();
        boolean boolean18 = cell15.equals((java.lang.Object) (short) 100);
        boolean boolean19 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean23 = board22.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet24 = board22.getEmptyPositions();
        boolean boolean25 = board22.isFull();
        boolean boolean26 = board22.moveRight();
        cn.edu.gtiit.game2048.Cell cell29 = board22.getCell((int) (short) 0, 10);
        boolean boolean30 = cell15.canMergeWith(cell29);
        cn.edu.gtiit.game2048.Cell cell31 = cell29.clone();
        cn.edu.gtiit.game2048.Board board34 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int35 = board34.getScore();
        cn.edu.gtiit.game2048.Cell cell38 = board34.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board39 = new cn.edu.gtiit.game2048.Board(board34);
        boolean boolean40 = board34.isFull();
        boolean boolean41 = board34.isWinningBoard();
        boolean boolean42 = cell29.equals((java.lang.Object) boolean41);
        boolean boolean43 = cell29.isEmpty();
        boolean boolean44 = board2.equals((java.lang.Object) boolean43);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(positionSet24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
    }

    @Test
    public void test488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test488");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int13 = board12.getScore();
        cn.edu.gtiit.game2048.Cell cell16 = board12.getCell(0, (int) ' ');
        boolean boolean17 = cell16.isEmpty();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        cn.edu.gtiit.game2048.Cell cell19 = cell18.clone();
        java.lang.String str20 = cell18.toString();
        boolean boolean21 = cell18.isEmpty();
        boolean boolean22 = cell8.canMergeWith(cell18);
        cn.edu.gtiit.game2048.Cell cell23 = null;
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell24 = cell8.mergeWith(cell23);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test489");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet3 = board2.getEmptyPositions();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.moveDown();
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test490");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test491");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet7 = board2.getEmptyPositions();
        int int8 = board2.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board2.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int15 = board14.getScore();
        cn.edu.gtiit.game2048.Cell cell18 = board14.getCell(0, (int) ' ');
        boolean boolean19 = cell18.isEmpty();
        cn.edu.gtiit.game2048.Cell cell20 = cell18.clone();
        cn.edu.gtiit.game2048.Cell cell21 = cell20.clone();
        cn.edu.gtiit.game2048.Board board24 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int25 = board24.getScore();
        cn.edu.gtiit.game2048.Cell cell28 = board24.getCell(0, (int) ' ');
        boolean boolean29 = cell28.isEmpty();
        cn.edu.gtiit.game2048.Cell cell30 = cell28.clone();
        cn.edu.gtiit.game2048.Cell cell31 = cell30.clone();
        java.lang.String str32 = cell30.toString();
        boolean boolean33 = cell30.isEmpty();
        boolean boolean34 = cell20.canMergeWith(cell30);
        board2.setCell(0, (int) (short) 10, cell20);
        java.lang.String str36 = cell20.toString();
        cn.edu.gtiit.game2048.Cell cell37 = cell20.clone();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertNotNull(positionSet9);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertNotNull(cell37);
    }

    @Test
    public void test492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test492");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        boolean boolean7 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        boolean boolean9 = cell8.isEmpty();
        boolean boolean10 = cell8.isEmpty();
        int int11 = cell8.getValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test493");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) ' ');
        boolean boolean3 = board2.moveRight();
        boolean boolean4 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test494");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        java.lang.String str3 = position2.toString();
        boolean boolean5 = position2.equals((java.lang.Object) '4');
        java.lang.Object obj6 = null;
        boolean boolean7 = position2.equals(obj6);
        java.lang.String str8 = position2.toString();
        int int9 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 100)" + "'", str3, "(-1, 100)");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(-1, 100)" + "'", str8, "(-1, 100)");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
    }

    @Test
    public void test495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test495");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (short) 0, 10);
        boolean boolean10 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int16 = board15.getScore();
        cn.edu.gtiit.game2048.Cell cell19 = board15.getCell(0, (int) ' ');
        boolean boolean20 = cell19.isEmpty();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell22 = cell21.clone();
        board2.setCell((int) ' ', 3, cell22);
        boolean boolean24 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int30 = board29.getScore();
        cn.edu.gtiit.game2048.Cell cell33 = board29.getCell(0, (int) ' ');
        boolean boolean34 = cell33.isEmpty();
        cn.edu.gtiit.game2048.Cell cell35 = cell33.clone();
        cn.edu.gtiit.game2048.Cell cell36 = cell35.clone();
        cn.edu.gtiit.game2048.Board board39 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean40 = board39.hasEmptyCells();
        boolean boolean41 = board39.moveDown();
        cn.edu.gtiit.game2048.Board board46 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int47 = board46.getScore();
        cn.edu.gtiit.game2048.Cell cell50 = board46.getCell(0, (int) ' ');
        boolean boolean51 = cell50.isEmpty();
        cn.edu.gtiit.game2048.Board board54 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int55 = board54.getScore();
        cn.edu.gtiit.game2048.Cell cell58 = board54.getCell(0, (int) ' ');
        boolean boolean59 = cell58.isEmpty();
        cn.edu.gtiit.game2048.Cell cell60 = cell58.clone();
        cn.edu.gtiit.game2048.Board board63 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int64 = board63.getScore();
        cn.edu.gtiit.game2048.Cell cell67 = board63.getCell(0, (int) ' ');
        boolean boolean68 = cell67.isEmpty();
        cn.edu.gtiit.game2048.Cell cell69 = cell67.clone();
        cn.edu.gtiit.game2048.Cell cell70 = cell69.clone();
        boolean boolean71 = cell58.canMergeWith(cell69);
        boolean boolean72 = cell50.canMergeWith(cell58);
        board39.setCell((int) (short) 1, (int) ' ', cell58);
        java.lang.String str74 = cell58.toString();
        boolean boolean75 = cell36.canMergeWith(cell58);
        board2.setCell((int) (byte) 10, 4, cell36);
        boolean boolean77 = board2.isWinningBoard();
        int int78 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + int55 + "' != '" + 0 + "'", int55 == 0);
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertNotNull(cell60);
        org.junit.Assert.assertTrue("'" + int64 + "' != '" + 0 + "'", int64 == 0);
        org.junit.Assert.assertNotNull(cell67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertNotNull(cell69);
        org.junit.Assert.assertNotNull(cell70);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "." + "'", str74, ".");
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
        org.junit.Assert.assertTrue("'" + int78 + "' != '" + 4 + "'", int78 == 4);
    }

    @Test
    public void test496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test496");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (short) 0);
        boolean boolean3 = board2.moveDown();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet4 = board2.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int11 = board10.getScore();
        cn.edu.gtiit.game2048.Cell cell14 = board10.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board10);
        boolean boolean16 = board10.moveRight();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean20 = board19.hasEmptyCells();
        boolean boolean21 = board19.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction22 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean23 = board19.move(direction22);
        boolean boolean24 = board10.move(direction22);
        boolean boolean25 = board7.move(direction22);
        boolean boolean26 = board2.move(direction22);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet27 = board2.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + direction22 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction22.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(positionSet27);
    }

    @Test
    public void test497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test497");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test498");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
        java.lang.String str3 = position2.toString();
        boolean boolean5 = position2.equals((java.lang.Object) '4');
        int int6 = position2.col();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean10 = board9.hasEmptyCells();
        boolean boolean11 = position2.equals((java.lang.Object) board9);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell14 = board9.getCell((int) 'a', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 2) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 100)" + "'", str3, "(-1, 100)");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test499");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = board2.getCell(0, (int) ' ');
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.moveRight();
        boolean boolean11 = board9.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test500");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) '#');
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 1073741824);
        boolean boolean7 = board2.equals((java.lang.Object) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }
}

