package randoopTests;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest1 {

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
    public void test501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test501");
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
        java.lang.String str21 = position2.toString();
        java.lang.String str22 = position2.toString();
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "(0, 10)" + "'", str21, "(0, 10)");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "(0, 10)" + "'", str22, "(0, 10)");
    }

    @Test
    public void test502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test502");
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
        cn.edu.gtiit.game2048.Cell cell11 = cell5.clone();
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
        org.junit.Assert.assertNotNull(cell11);
    }

    @Test
    public void test503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test503");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 0, (int) (byte) -1);
        int int3 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test504");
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
        int int31 = cell21.getValue();
        java.lang.String str32 = cell21.toString();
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
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
    }

    @Test
    public void test505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test505");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        boolean boolean3 = board2.isLosingBoard();
        boolean boolean4 = board2.isLosingBoard();
        int int5 = board2.getMaxValue();
        int int6 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
    }

    @Test
    public void test506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test506");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (long) 1073741824);
    }

    @Test
    public void test507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test507");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.isFull();
        int int5 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
    }

    @Test
    public void test508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test508");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell22 = cell10.mergeWith(cell12);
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
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test509");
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
        boolean boolean32 = board21.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 4 + "'", int26 == 4);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 52 + "'", int27 == 52);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test510");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) (-1));
        int int3 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
    }

    @Test
    public void test511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test511");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test512");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board2.hasEmptyCells();
        boolean boolean11 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test513");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveUp();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test514");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test515");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, 1073741824);
        int int3 = position2.row();
        int int4 = position2.col();
        int int5 = position2.col();
        int int6 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1073741824 + "'", int4 == 1073741824);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1073741824 + "'", int5 == 1073741824);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
    }

    @Test
    public void test516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test516");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test517");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(10, 2048, cell54);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 2048) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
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
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 10 + "'", int29 == 10);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "." + "'", str49, ".");
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertNotNull(cell54);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "." + "'", str55, ".");
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 0 + "'", int62 == 0);
        org.junit.Assert.assertNotNull(cell63);
    }

    @Test
    public void test518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test518");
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
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test519");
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
        boolean boolean16 = board13.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test520");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        int int8 = board7.getSize();
        int int9 = board7.getMaxValue();
        int int10 = board7.getMaxValue();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
    }

    @Test
    public void test521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test521");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.addRandomTile();
        int int9 = board2.getSize();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        int int11 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test522");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 52);
    }

    @Test
    public void test523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test523");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        boolean boolean6 = board3.moveLeft();
        boolean boolean7 = board3.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board3);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test524");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cell3.clone();
        int int5 = cell4.getValue();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(cell6);
    }

    @Test
    public void test525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test525");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (-1L));
        int int3 = board2.getSize();
        boolean boolean4 = board2.isWinningBoard();
        int int5 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
    }

    @Test
    public void test526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test526");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.moveDown();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test527");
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
        boolean boolean14 = board13.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test528");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test529");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.isFull();
        boolean boolean6 = board4.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test530");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean53 = board18.equals((java.lang.Object) cell47);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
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
        org.junit.Assert.assertNotNull(cell52);
    }

    @Test
    public void test531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test531");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, 1073741824);
        boolean boolean8 = position2.equals((java.lang.Object) (short) 10);
        int int9 = position2.col();
        int int10 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
    }

    @Test
    public void test532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test532");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test533");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isFull();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board7.moveRight();
        boolean boolean10 = board7.isLosingBoard();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean12 = board2.equals((java.lang.Object) board7);
        boolean boolean13 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test534");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(52, (long) '4');
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 97);
        boolean boolean6 = board5.addRandomTile();
        boolean boolean7 = board5.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board5);
        boolean boolean9 = board2.equals((java.lang.Object) board8);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test535");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.Object obj4 = null;
        boolean boolean5 = cell0.equals(obj4);
        java.lang.String str6 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell0.clone();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
    }

    @Test
    public void test536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test536");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 1, (int) (byte) -1);
    }

    @Test
    public void test537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test537");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, (int) (short) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(100, 0)" + "'", str3, "(100, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
    }

    @Test
    public void test538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test538");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        int int8 = board2.getScore();
        int int9 = board2.getScore();
        boolean boolean10 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test539");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean21 = board12.equals((java.lang.Object) cell20);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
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
        org.junit.Assert.assertNotNull(cell20);
    }

    @Test
    public void test540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test540");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) 35);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test541");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.isWinningBoard();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.isFull();
        int int10 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
    }

    @Test
    public void test542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test542");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test543");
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
        boolean boolean12 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test544");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test545");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.isLosingBoard();
        boolean boolean7 = board3.moveUp();
        boolean boolean8 = board3.moveRight();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board3);
        int int10 = board9.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test546");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        boolean boolean11 = board2.isFull();
        boolean boolean12 = board2.addRandomTile();
        boolean boolean13 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test547");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(35, 2048);
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int6 = position5.col();
        boolean boolean7 = position2.equals((java.lang.Object) int6);
        int int8 = position2.row();
        int int9 = position2.row();
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 97 + "'", int6 == 97);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
    }

    @Test
    public void test548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test548");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        int int5 = board2.getMaxValue();
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test549");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        int int6 = board4.getMaxValue();
        int int7 = board4.getMaxValue();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board4);
        boolean boolean9 = board4.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test550");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.isWinningBoard();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isFull();
        boolean boolean10 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test551");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveLeft();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell((int) (short) 10, 1073741824);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 1073741824) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test552");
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
        boolean boolean28 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 4 + "'", int16 == 4);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test553");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = cell0.clone();
        int int2 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell6 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell7 = cell6.clone();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = cell0.mergeWith(cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
    }

    @Test
    public void test554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test554");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board2.getCell(100, 2048);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 2048) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test555");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        int int3 = position2.row();
        java.lang.String str4 = position2.toString();
        int int5 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(52, 0)" + "'", str4, "(52, 0)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
    }

    @Test
    public void test556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test556");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board9.getCell((int) (byte) 100, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 35) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test557");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        boolean boolean6 = board4.hasEmptyCells();
        boolean boolean7 = board4.moveUp();
        boolean boolean8 = board4.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test558");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test559");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.hasEmptyCells();
        boolean boolean6 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test560");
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
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
    }

    @Test
    public void test561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test561");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        int int5 = board2.getScore();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test562");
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
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        boolean boolean18 = cell17.isEmpty();
        boolean boolean19 = cell12.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Cell cell20 = cell17.clone();
        boolean boolean22 = cell17.equals((java.lang.Object) ' ');
        boolean boolean23 = cell9.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Board.Position position26 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        boolean boolean28 = position26.equals((java.lang.Object) (short) 0);
        cn.edu.gtiit.game2048.Board.Position position31 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int32 = position31.col();
        int int33 = position31.row();
        boolean boolean34 = position26.equals((java.lang.Object) position31);
        int int35 = position31.col();
        cn.edu.gtiit.game2048.Cell cell36 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str37 = cell36.toString();
        cn.edu.gtiit.game2048.Cell cell38 = cell36.clone();
        cn.edu.gtiit.game2048.Cell cell39 = cell38.clone();
        boolean boolean40 = position31.equals((java.lang.Object) cell38);
        cn.edu.gtiit.game2048.Cell cell41 = cell38.clone();
        boolean boolean42 = cell9.canMergeWith(cell38);
        java.lang.Object obj43 = null;
        boolean boolean44 = cell9.equals(obj43);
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 10 + "'", int32 == 10);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 10 + "'", int35 == 10);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
    }

    @Test
    public void test563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test563");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test564");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, 1073741824);
        int int3 = position2.row();
        int int4 = position2.col();
        int int5 = position2.col();
        java.lang.String str6 = position2.toString();
        java.lang.Class<?> wildcardClass7 = position2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1073741824 + "'", int4 == 1073741824);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1073741824 + "'", int5 == 1073741824);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(10, 1073741824)" + "'", str6, "(10, 1073741824)");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test565");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board8.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test566");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(52, (long) (byte) 10);
        boolean boolean3 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test567");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) -1, (int) (short) 100, cell25);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 10 + "'", int23 == 10);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 10 + "'", int36 == 10);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 97 + "'", int37 == 97);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 97 + "'", int38 == 97);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 97 + "'", int39 == 97);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test568");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.Object obj4 = null;
        boolean boolean5 = cell0.equals(obj4);
        cn.edu.gtiit.game2048.Cell cell6 = cell0.clone();
        boolean boolean7 = cell0.isEmpty();
        java.lang.String str8 = cell0.toString();
        java.lang.String str9 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
    }

    @Test
    public void test569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test569");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 0, (int) (byte) -1);
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 0, (int) (short) 0);
        java.lang.String str6 = position5.toString();
        int int7 = position5.col();
        boolean boolean8 = position2.equals((java.lang.Object) position5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(0, 0)" + "'", str6, "(0, 0)");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test570");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 0);
    }

    @Test
    public void test571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test571");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        int int3 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
    }

    @Test
    public void test572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test572");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        int int6 = board2.getSize();
        boolean boolean7 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test573");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2048, 0, cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 0) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
    }

    @Test
    public void test574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test574");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isLosingBoard();
        int int9 = board2.getSize();
        boolean boolean10 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test575");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, 10L);
        boolean boolean3 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test576");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.hasEmptyCells();
        boolean boolean5 = board3.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test577");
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
        boolean boolean17 = board9.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 52 + "'", int14 == 52);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test578");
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
        int int20 = board9.getScore();
        int int21 = board9.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 52 + "'", int21 == 52);
    }

    @Test
    public void test579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test579");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        boolean boolean9 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test580");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) -1, (int) (short) -1);
    }

    @Test
    public void test581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test581");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        int int8 = board2.getScore();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test582");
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
        boolean boolean15 = board2.isWinningBoard();
        boolean boolean16 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test583");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        int int7 = position2.row();
        int int8 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 10)" + "'", str3, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
    }

    @Test
    public void test584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test584");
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
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test585");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test586");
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
        boolean boolean16 = board13.isWinningBoard();
        boolean boolean17 = board13.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test587");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        int int5 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell6 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        int int10 = cell9.getValue();
        java.lang.String str11 = cell9.toString();
        boolean boolean12 = cell9.isEmpty();
        boolean boolean13 = cell9.isEmpty();
        boolean boolean14 = cell0.equals((java.lang.Object) boolean13);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test588");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (long) (byte) 0);
        boolean boolean3 = board2.isFull();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board10);
        boolean boolean12 = board10.moveLeft();
        int int13 = board10.getMaxValue();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board16);
        int int18 = board16.getScore();
        boolean boolean19 = board10.equals((java.lang.Object) board16);
        boolean boolean20 = board7.equals((java.lang.Object) board16);
        boolean boolean21 = board16.isFull();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board(board16);
        boolean boolean23 = board2.equals((java.lang.Object) board16);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test589");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell5 = cell4.clone();
        boolean boolean6 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean11 = position9.equals((java.lang.Object) (byte) 1);
        cn.edu.gtiit.game2048.Board.Position position14 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        boolean boolean15 = position9.equals((java.lang.Object) 0);
        java.lang.String str16 = position9.toString();
        int int17 = position9.row();
        boolean boolean18 = cell4.equals((java.lang.Object) position9);
        java.lang.Class<?> wildcardClass19 = position9.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "(0, 10)" + "'", str16, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test590");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getMaxValue();
        boolean boolean9 = board2.isFull();
        boolean boolean10 = board2.moveRight();
        boolean boolean11 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test591");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (byte) 100);
    }

    @Test
    public void test592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test592");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test593");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        boolean boolean10 = cell9.isEmpty();
        boolean boolean11 = cell4.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell12 = cell9.clone();
        boolean boolean14 = cell9.equals((java.lang.Object) ' ');
        boolean boolean15 = cell0.canMergeWith(cell9);
        int int16 = cell0.getValue();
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
        cn.edu.gtiit.game2048.Cell cell27 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Cell cell29 = cell27.clone();
        cn.edu.gtiit.game2048.Cell cell30 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str31 = cell30.toString();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        boolean boolean33 = cell32.isEmpty();
        boolean boolean34 = cell27.canMergeWith(cell32);
        boolean boolean35 = cell19.canMergeWith(cell32);
        boolean boolean36 = cell0.canMergeWith(cell32);
        cn.edu.gtiit.game2048.Cell cell37 = cell32.clone();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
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
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(cell37);
    }

    @Test
    public void test594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test594");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test595");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2048, (int) (short) 100, cell82);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "(0, 10)" + "'", str32, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 10 + "'", int33 == 10);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + 10 + "'", int57 == 10);
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertNotNull(cell59);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertNotNull(cell61);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "." + "'", str62, ".");
        org.junit.Assert.assertNotNull(cell63);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertNotNull(cell66);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "." + "'", str67, ".");
        org.junit.Assert.assertNotNull(cell68);
        org.junit.Assert.assertNotNull(cell69);
        org.junit.Assert.assertNotNull(cell70);
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "." + "'", str71, ".");
        org.junit.Assert.assertNotNull(cell72);
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "." + "'", str73, ".");
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + true + "'", boolean74 == true);
        org.junit.Assert.assertNotNull(cell75);
        org.junit.Assert.assertEquals("'" + str76 + "' != '" + "." + "'", str76, ".");
        org.junit.Assert.assertEquals("'" + str77 + "' != '" + "." + "'", str77, ".");
        org.junit.Assert.assertEquals("'" + str78 + "' != '" + "." + "'", str78, ".");
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertNotNull(cell80);
        org.junit.Assert.assertEquals("'" + str81 + "' != '" + "." + "'", str81, ".");
        org.junit.Assert.assertNotNull(cell82);
        org.junit.Assert.assertEquals("'" + str83 + "' != '" + "." + "'", str83, ".");
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + false + "'", boolean84 == false);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + false + "'", boolean85 == false);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + false + "'", boolean86 == false);
        org.junit.Assert.assertTrue("'" + boolean87 + "' != '" + false + "'", boolean87 == false);
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + false + "'", boolean88 == false);
        org.junit.Assert.assertEquals("'" + str89 + "' != '" + "." + "'", str89, ".");
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + false + "'", boolean90 == false);
        org.junit.Assert.assertTrue("'" + boolean91 + "' != '" + true + "'", boolean91 == true);
        org.junit.Assert.assertTrue("'" + boolean92 + "' != '" + true + "'", boolean92 == true);
        org.junit.Assert.assertTrue("'" + boolean93 + "' != '" + false + "'", boolean93 == false);
    }

    @Test
    public void test596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test596");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board8.moveRight();
        boolean boolean11 = board8.moveDown();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board14);
        boolean boolean16 = board8.equals((java.lang.Object) board15);
        int int17 = board8.getSize();
        int int18 = board8.getMaxValue();
        boolean boolean19 = board8.isFull();
        boolean boolean20 = board2.equals((java.lang.Object) board8);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 52 + "'", int17 == 52);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 4 + "'", int18 == 4);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test597");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean24 = board2.equals((java.lang.Object) boolean23);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 52 + "'", int12 == 52);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test598");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 0, 52);
        int int3 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test599");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        boolean boolean3 = board2.isLosingBoard();
        boolean boolean4 = board2.isLosingBoard();
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test600");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isFull();
        boolean boolean11 = board9.moveRight();
        boolean boolean12 = board9.moveLeft();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test601");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, 0);
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean4 = position2.equals((java.lang.Object) direction3);
        int int5 = position2.row();
        java.lang.String str6 = position2.toString();
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.DOWN + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.DOWN));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(100, 0)" + "'", str6, "(100, 0)");
    }

    @Test
    public void test602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test602");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) '4', 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 10) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test603");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.isWinningBoard();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test604");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test605");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        boolean boolean8 = position2.equals((java.lang.Object) 0);
        java.lang.String str9 = position2.toString();
        int int10 = position2.row();
        int int11 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(0, 10)" + "'", str9, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
    }

    @Test
    public void test606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test606");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board3);
        boolean boolean7 = board3.moveRight();
        boolean boolean8 = board3.moveRight();
        boolean boolean9 = board3.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test607");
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
        boolean boolean15 = board2.isWinningBoard();
        boolean boolean16 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test608");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test609");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test610");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        int int6 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell8 = cell7.clone();
        int int9 = cell7.getValue();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = board2.equals((java.lang.Object) cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test611");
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
        cn.edu.gtiit.game2048.Cell cell32 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str33 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell34 = cell32.clone();
        boolean boolean35 = cell32.isEmpty();
        java.lang.String str36 = cell32.toString();
        boolean boolean37 = cell28.equals((java.lang.Object) str36);
        int int38 = cell28.getValue();
        boolean boolean39 = cell10.equals((java.lang.Object) int38);
        java.lang.String str40 = cell10.toString();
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
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
    }

    @Test
    public void test612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test612");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int3 = position2.col();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell5 = cell4.clone();
        boolean boolean6 = position2.equals((java.lang.Object) cell5);
        int int7 = position2.col();
        int int8 = position2.row();
        cn.edu.gtiit.game2048.Board.Position position11 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int12 = position11.col();
        cn.edu.gtiit.game2048.Cell cell13 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell14 = cell13.clone();
        boolean boolean15 = position11.equals((java.lang.Object) cell14);
        cn.edu.gtiit.game2048.Cell cell16 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Cell cell18 = cell16.clone();
        boolean boolean19 = cell18.isEmpty();
        boolean boolean20 = cell14.canMergeWith(cell18);
        cn.edu.gtiit.game2048.Cell cell21 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Cell cell23 = cell21.clone();
        cn.edu.gtiit.game2048.Cell cell24 = cell23.clone();
        cn.edu.gtiit.game2048.Cell cell25 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str26 = cell25.toString();
        cn.edu.gtiit.game2048.Cell cell27 = cell25.clone();
        java.lang.String str28 = cell25.toString();
        boolean boolean29 = cell25.isEmpty();
        cn.edu.gtiit.game2048.Cell cell30 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str31 = cell30.toString();
        java.lang.String str32 = cell30.toString();
        java.lang.String str33 = cell30.toString();
        boolean boolean34 = cell25.canMergeWith(cell30);
        cn.edu.gtiit.game2048.Cell cell35 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str36 = cell35.toString();
        cn.edu.gtiit.game2048.Cell cell37 = cell35.clone();
        java.lang.String str38 = cell37.toString();
        boolean boolean39 = cell25.canMergeWith(cell37);
        boolean boolean40 = cell23.canMergeWith(cell37);
        boolean boolean41 = cell14.canMergeWith(cell37);
        cn.edu.gtiit.game2048.Cell cell42 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str43 = cell42.toString();
        cn.edu.gtiit.game2048.Cell cell44 = cell42.clone();
        boolean boolean45 = cell44.isEmpty();
        java.lang.String str46 = cell44.toString();
        boolean boolean47 = cell14.canMergeWith(cell44);
        boolean boolean48 = position2.equals((java.lang.Object) boolean47);
        java.lang.Class<?> wildcardClass49 = position2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(wildcardClass49);
    }

    @Test
    public void test613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test613");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test614");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test615");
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
        boolean boolean16 = cell7.isEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test616");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cell3.clone();
        java.lang.String str5 = cell3.toString();
        java.lang.String str6 = cell3.toString();
        int int7 = cell3.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test617");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
    }

    @Test
    public void test618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test618");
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
        int int26 = board12.getScore();
        boolean boolean27 = board12.moveRight();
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
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
    }

    @Test
    public void test619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test619");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        int int7 = board2.getSize();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test620");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test621");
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
        boolean boolean20 = board5.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test622");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isLosingBoard();
        int int9 = board2.getSize();
        boolean boolean10 = board2.moveLeft();
        boolean boolean11 = board2.moveUp();
        boolean boolean12 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test623");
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
        boolean boolean16 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 52 + "'", int14 == 52);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test624");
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
        cn.edu.gtiit.game2048.Board.Position position17 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, (int) (byte) 1);
        boolean boolean18 = cell0.equals((java.lang.Object) (byte) 100);
        cn.edu.gtiit.game2048.Cell cell19 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell21 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell22 = cell19.clone();
        cn.edu.gtiit.game2048.Cell cell23 = cell19.clone();
        boolean boolean24 = cell0.canMergeWith(cell23);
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test625");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
    }

    @Test
    public void test626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test626");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        java.lang.String str7 = position2.toString();
        boolean boolean9 = position2.equals((java.lang.Object) "(0, 1)");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 10)" + "'", str3, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(0, 10)" + "'", str7, "(0, 10)");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test627");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        boolean boolean4 = cell3.isEmpty();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        int int6 = cell5.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test628");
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
        int int10 = cell9.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test629");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(10, (int) (short) 100);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(10, 100)" + "'", str3, "(10, 100)");
    }

    @Test
    public void test630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test630");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.isWinningBoard();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell(100, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, -1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test631");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        boolean boolean5 = cell3.equals((java.lang.Object) (short) -1);
        cn.edu.gtiit.game2048.Cell cell6 = cell3.clone();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell6);
    }

    @Test
    public void test632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test632");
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
        boolean boolean20 = board12.isFull();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test633");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        boolean boolean10 = cell9.isEmpty();
        boolean boolean11 = cell4.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell12 = cell9.clone();
        boolean boolean14 = cell9.equals((java.lang.Object) ' ');
        boolean boolean15 = cell0.canMergeWith(cell9);
        int int16 = cell0.getValue();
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
        cn.edu.gtiit.game2048.Cell cell27 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Cell cell29 = cell27.clone();
        cn.edu.gtiit.game2048.Cell cell30 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str31 = cell30.toString();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        boolean boolean33 = cell32.isEmpty();
        boolean boolean34 = cell27.canMergeWith(cell32);
        boolean boolean35 = cell19.canMergeWith(cell32);
        boolean boolean36 = cell0.canMergeWith(cell32);
        boolean boolean37 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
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
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
    }

    @Test
    public void test634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test634");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.isLosingBoard();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test635");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 100);
    }

    @Test
    public void test636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test636");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        boolean boolean4 = cell0.isEmpty();
        java.lang.String str5 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
    }

    @Test
    public void test637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test637");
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
        cn.edu.gtiit.game2048.Cell cell54 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str55 = cell54.toString();
        cn.edu.gtiit.game2048.Cell cell56 = cell54.clone();
        boolean boolean57 = cell56.isEmpty();
        boolean boolean58 = cell51.canMergeWith(cell56);
        cn.edu.gtiit.game2048.Cell cell59 = cell56.clone();
        boolean boolean61 = cell56.equals((java.lang.Object) ' ');
        boolean boolean62 = cell48.canMergeWith(cell56);
        cn.edu.gtiit.game2048.Board.Position position65 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        boolean boolean67 = position65.equals((java.lang.Object) (short) 0);
        cn.edu.gtiit.game2048.Board.Position position70 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int71 = position70.col();
        int int72 = position70.row();
        boolean boolean73 = position65.equals((java.lang.Object) position70);
        int int74 = position70.col();
        cn.edu.gtiit.game2048.Cell cell75 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str76 = cell75.toString();
        cn.edu.gtiit.game2048.Cell cell77 = cell75.clone();
        cn.edu.gtiit.game2048.Cell cell78 = cell77.clone();
        boolean boolean79 = position70.equals((java.lang.Object) cell77);
        cn.edu.gtiit.game2048.Cell cell80 = cell77.clone();
        boolean boolean81 = cell48.canMergeWith(cell77);
        boolean boolean82 = cell2.canMergeWith(cell77);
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
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 10 + "'", int42 == 10);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "." + "'", str52, ".");
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertNotNull(cell54);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "." + "'", str55, ".");
        org.junit.Assert.assertNotNull(cell56);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertNotNull(cell59);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + int71 + "' != '" + 10 + "'", int71 == 10);
        org.junit.Assert.assertTrue("'" + int72 + "' != '" + 0 + "'", int72 == 0);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertTrue("'" + int74 + "' != '" + 10 + "'", int74 == 10);
        org.junit.Assert.assertNotNull(cell75);
        org.junit.Assert.assertEquals("'" + str76 + "' != '" + "." + "'", str76, ".");
        org.junit.Assert.assertNotNull(cell77);
        org.junit.Assert.assertNotNull(cell78);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertNotNull(cell80);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
    }

    @Test
    public void test638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test638");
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
        boolean boolean17 = board13.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test639");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell2 = cell1.clone();
        boolean boolean3 = cell2.isEmpty();
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test640");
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
        boolean boolean12 = cell3.isEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test641");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 35);
        boolean boolean3 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test642");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = board2.equals((java.lang.Object) boolean13);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test643");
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
        int int14 = board9.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
    }

    @Test
    public void test644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test644");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        int int10 = board8.getScore();
        boolean boolean11 = board2.equals((java.lang.Object) board8);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test645");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test646");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        int int5 = board2.getScore();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test647");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean15 = board2.equals((java.lang.Object) cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
    }

    @Test
    public void test648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test648");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell26 = cell6.mergeWith(cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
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
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(cell25);
    }

    @Test
    public void test649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test649");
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
        int int24 = cell23.getValue();
        cn.edu.gtiit.game2048.Cell cell25 = cell23.clone();
        boolean boolean26 = cell10.canMergeWith(cell25);
        cn.edu.gtiit.game2048.Cell cell27 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        java.lang.String str29 = cell27.toString();
        boolean boolean31 = cell27.equals((java.lang.Object) (byte) 1);
        boolean boolean32 = cell10.canMergeWith(cell27);
        boolean boolean33 = cell8.canMergeWith(cell10);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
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
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test650");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 10, 100);
        java.lang.Class<?> wildcardClass3 = position2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test651");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        int int8 = board2.getMaxValue();
        int int9 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
    }

    @Test
    public void test652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test652");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.addRandomTile();
        int int9 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test653");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        boolean boolean10 = cell9.isEmpty();
        boolean boolean11 = cell4.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell12 = cell9.clone();
        boolean boolean14 = cell9.equals((java.lang.Object) ' ');
        boolean boolean15 = cell0.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell16 = cell9.clone();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
    }

    @Test
    public void test654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test654");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, 1L);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test655");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        boolean boolean11 = board2.isFull();
        boolean boolean12 = board2.isFull();
        int int13 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
    }

    @Test
    public void test656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test656");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 0, 100);
    }

    @Test
    public void test657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test657");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 0, (int) (short) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        int int5 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 0)" + "'", str3, "(0, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test658");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        int int6 = board4.getMaxValue();
        int int7 = board4.getMaxValue();
        boolean boolean8 = board4.isLosingBoard();
        boolean boolean9 = board4.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test659");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell2.canMergeWith(cell6);
        boolean boolean9 = cell6.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test660");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test661");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean10 = board9.moveLeft();
        boolean boolean11 = board2.equals((java.lang.Object) board9);
        boolean boolean12 = board9.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell15 = board9.getCell((int) (byte) 100, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 10) is out of bounds for a board of size 100");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test662");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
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
        boolean boolean39 = cell0.canMergeWith(cell11);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
    }

    @Test
    public void test663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test663");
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
        int int19 = board12.getScore();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
    }

    @Test
    public void test664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test664");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test665");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (byte) 100);
        boolean boolean3 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test666");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean32 = board2.equals((java.lang.Object) cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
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
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
    }

    @Test
    public void test667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test667");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.addRandomTile();
        int int11 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test668");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 2048);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell5 = board2.getCell(0, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 10) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test669");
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
        boolean boolean20 = board12.moveRight();
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board(board12);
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
    public void test670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test670");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        boolean boolean6 = board3.moveLeft();
        boolean boolean7 = board3.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board3);
        int int9 = board8.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
    }

    @Test
    public void test671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test671");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board8.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test672");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) 'a', (int) (short) 100, cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test673");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, 0L);
        boolean boolean3 = board2.isLosingBoard();
        int int4 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position(10, 1073741824);
        int int8 = position7.col();
        java.lang.String str9 = position7.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = board2.equals((java.lang.Object) str9);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1073741824 + "'", int8 == 1073741824);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(10, 1073741824)" + "'", str9, "(10, 1073741824)");
    }

    @Test
    public void test674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test674");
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
        cn.edu.gtiit.game2048.Cell cell16 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        boolean boolean18 = cell11.canMergeWith(cell16);
        cn.edu.gtiit.game2048.Board.Direction direction19 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean20 = cell16.equals((java.lang.Object) direction19);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + direction19 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction19.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test675");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test676");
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
        boolean boolean15 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test677");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board2.hasEmptyCells();
        int int11 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test678");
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
        java.lang.String str64 = position2.toString();
        cn.edu.gtiit.game2048.Board.Direction direction65 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean66 = position2.equals((java.lang.Object) direction65);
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
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "(0, 10)" + "'", str64, "(0, 10)");
        org.junit.Assert.assertTrue("'" + direction65 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction65.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
    }

    @Test
    public void test679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test679");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        java.lang.String str3 = cell2.toString();
        boolean boolean4 = cell2.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test680");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2048, (int) '#', cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 35) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
    }

    @Test
    public void test681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test681");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test682");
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
        int int22 = board12.getMaxValue();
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
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 4 + "'", int22 == 4);
    }

    @Test
    public void test683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test683");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        int int3 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test684");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(35, (int) '#');
        int int3 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
    }

    @Test
    public void test685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test685");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) 97);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell5 = board2.getCell((int) (byte) 0, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 100) is out of bounds for a board of size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test686");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 10)" + "'", str3, "(0, 10)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(0, 10)" + "'", str4, "(0, 10)");
    }

    @Test
    public void test687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test687");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test688");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 97);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell6 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell8 = cell6.clone();
        int int9 = cell8.getValue();
        cn.edu.gtiit.game2048.Cell cell10 = cell8.clone();
        int int11 = cell10.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) 0, 100, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 100) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test689");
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
        int int16 = board9.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 52 + "'", int16 == 52);
    }

    @Test
    public void test690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test690");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test691");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, 1073741824);
        boolean boolean8 = position2.equals((java.lang.Object) (short) 10);
        java.lang.String str9 = position2.toString();
        int int10 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(0, 10)" + "'", str9, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
    }

    @Test
    public void test692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test692");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getMaxValue();
        int int9 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
    }

    @Test
    public void test693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test693");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.moveLeft();
        boolean boolean13 = board9.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test694");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        boolean boolean6 = board3.moveLeft();
        int int7 = board3.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
    }

    @Test
    public void test695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test695");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell21 = cell3.mergeWith(cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test696");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(10, 1073741824);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(10, 1073741824)" + "'", str3, "(10, 1073741824)");
    }

    @Test
    public void test697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test697");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.isFull();
        boolean boolean11 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test698");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell5 = cell4.clone();
        cn.edu.gtiit.game2048.Cell cell6 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = cell6.canMergeWith(cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
    }

    @Test
    public void test699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test699");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        int int8 = board7.getSize();
        int int9 = board7.getScore();
        int int10 = board7.getSize();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
    }

    @Test
    public void test700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test700");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(1, (int) '4');
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test701");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board12);
        int int14 = board12.getScore();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board12);
        boolean boolean16 = board12.moveLeft();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board12);
        boolean boolean18 = board12.isLosingBoard();
        int int19 = board12.getSize();
        boolean boolean20 = board12.moveLeft();
        boolean boolean21 = board12.moveUp();
        boolean boolean22 = board2.equals((java.lang.Object) board12);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 52 + "'", int19 == 52);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test702");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 1, (long) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test703");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        int int7 = board2.getSize();
        boolean boolean8 = board2.moveLeft();
        int int9 = board2.getMaxValue();
        int int10 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test704");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(97, (int) (short) 0);
    }

    @Test
    public void test705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test705");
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
        // The following exception was thrown during execution in test generation
        try {
            board9.setCell((int) (byte) 1, 2048, cell21);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 2048) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(cell21);
    }

    @Test
    public void test706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test706");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        int int6 = board4.getMaxValue();
        boolean boolean7 = board4.addRandomTile();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test707");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(52, (long) (byte) 10);
        boolean boolean3 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test708");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.isLosingBoard();
        boolean boolean7 = board3.isLosingBoard();
        int int8 = board3.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
    }

    @Test
    public void test709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test709");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, 1073741824);
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        java.lang.String str5 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        boolean boolean10 = cell7.isEmpty();
        java.lang.Object obj11 = null;
        boolean boolean12 = cell7.equals(obj11);
        cn.edu.gtiit.game2048.Cell cell13 = cell7.clone();
        boolean boolean14 = cell6.canMergeWith(cell13);
        boolean boolean15 = position2.equals((java.lang.Object) cell13);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test710");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test711");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.row();
        int int7 = position2.col();
        int int8 = position2.row();
        int int9 = position2.col();
        java.lang.String str10 = position2.toString();
        int int11 = position2.row();
        int int12 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(0, 10)" + "'", str10, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test712");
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
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test713");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        int int7 = board2.getMaxValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(97, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 52) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test714");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, (int) (short) 0);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        java.lang.Class<?> wildcardClass7 = position2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(100, 0)" + "'", str3, "(100, 0)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(100, 0)" + "'", str4, "(100, 0)");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(100, 0)" + "'", str5, "(100, 0)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test715");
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
        int int15 = board9.getScore();
        int int16 = board9.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 4 + "'", int16 == 4);
    }

    @Test
    public void test716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test716");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        boolean boolean6 = board4.moveDown();
        boolean boolean7 = board4.moveLeft();
        boolean boolean8 = board4.isWinningBoard();
        boolean boolean9 = board4.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test717");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test718");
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
        cn.edu.gtiit.game2048.Cell cell16 = cell4.clone();
        cn.edu.gtiit.game2048.Cell cell17 = cell16.clone();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
    }

    @Test
    public void test719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test719");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(10, 1073741824);
        int int3 = position2.row();
        cn.edu.gtiit.game2048.Board.Position position6 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        java.lang.String str7 = position6.toString();
        int int8 = position6.col();
        java.lang.String str9 = position6.toString();
        int int10 = position6.col();
        java.lang.String str11 = position6.toString();
        boolean boolean12 = position2.equals((java.lang.Object) str11);
        java.lang.String str13 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(0, 10)" + "'", str7, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(0, 10)" + "'", str9, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(0, 10)" + "'", str11, "(0, 10)");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "(10, 1073741824)" + "'", str13, "(10, 1073741824)");
    }

    @Test
    public void test720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test720");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell22 = cell3.mergeWith(cell5);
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
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
    }

    @Test
    public void test721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test721");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.isFull();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board4);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board7.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test722");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test723");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.isLosingBoard();
        int int9 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
    }

    @Test
    public void test724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test724");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position(97, (int) '#');
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = board2.equals((java.lang.Object) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test725");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 97);
        boolean boolean3 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test726");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isFull();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board7.moveRight();
        boolean boolean10 = board7.isLosingBoard();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean12 = board2.equals((java.lang.Object) board7);
        boolean boolean13 = board7.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test727");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test728");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell8 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cell9.clone();
        java.lang.String str12 = cell9.toString();
        boolean boolean13 = cell5.canMergeWith(cell9);
        boolean boolean14 = cell3.equals((java.lang.Object) cell5);
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        java.lang.String str17 = cell15.toString();
        java.lang.String str18 = cell15.toString();
        java.lang.String str19 = cell15.toString();
        boolean boolean20 = cell15.isEmpty();
        boolean boolean21 = cell5.canMergeWith(cell15);
        boolean boolean22 = cell15.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test729");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell45 = cell0.mergeWith(cell26);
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
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
    }

    @Test
    public void test730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test730");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getSize();
        int int12 = board2.getMaxValue();
        boolean boolean13 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test731");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test732");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, 0L);
        int int3 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        boolean boolean8 = board6.moveRight();
        boolean boolean9 = board6.moveDown();
        int int10 = board6.getMaxValue();
        boolean boolean11 = board6.isFull();
        boolean boolean12 = board2.equals((java.lang.Object) board6);
        boolean boolean13 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test733");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) -1);
    }

    @Test
    public void test734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test734");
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
        int int11 = cell2.getValue();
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
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test735");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test736");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(10, 1073741824);
        int int3 = position2.col();
        int int4 = position2.row();
        int int5 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1073741824 + "'", int3 == 1073741824);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1073741824 + "'", int5 == 1073741824);
    }

    @Test
    public void test737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test737");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell22 = cell0.mergeWith(cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test738");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(100, (int) (byte) 0);
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test739");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 97);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board5.getCell((int) (byte) 100, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 10) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test740");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell69 = cell33.mergeWith(cell62);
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
        org.junit.Assert.assertNotNull(cell33);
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
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "." + "'", str51, ".");
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertNotNull(cell55);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "." + "'", str57, ".");
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "." + "'", str58, ".");
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertNotNull(cell60);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "." + "'", str61, ".");
        org.junit.Assert.assertNotNull(cell62);
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "." + "'", str63, ".");
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + int67 + "' != '" + 0 + "'", int67 == 0);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
    }

    @Test
    public void test741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test741");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = cell0.mergeWith(cell12);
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
        org.junit.Assert.assertNotNull(cell12);
    }

    @Test
    public void test742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test742");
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
        boolean boolean28 = board2.moveRight();
        boolean boolean29 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board30 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 4 + "'", int16 == 4);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
    }

    @Test
    public void test743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test743");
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
        boolean boolean17 = board16.moveUp();
        boolean boolean18 = board16.isFull();
        boolean boolean19 = board16.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test744");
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
        int int33 = cell28.getValue();
        cn.edu.gtiit.game2048.Cell cell34 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str35 = cell34.toString();
        cn.edu.gtiit.game2048.Cell cell36 = cell34.clone();
        cn.edu.gtiit.game2048.Cell cell37 = cell34.clone();
        cn.edu.gtiit.game2048.Cell cell38 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str39 = cell38.toString();
        cn.edu.gtiit.game2048.Cell cell40 = cell38.clone();
        java.lang.String str41 = cell38.toString();
        boolean boolean42 = cell34.canMergeWith(cell38);
        boolean boolean44 = cell34.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell45 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str46 = cell45.toString();
        cn.edu.gtiit.game2048.Cell cell47 = cell45.clone();
        int int48 = cell47.getValue();
        cn.edu.gtiit.game2048.Cell cell49 = cell47.clone();
        boolean boolean50 = cell34.canMergeWith(cell49);
        cn.edu.gtiit.game2048.Cell cell51 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str52 = cell51.toString();
        java.lang.String str53 = cell51.toString();
        boolean boolean55 = cell51.equals((java.lang.Object) (byte) 1);
        boolean boolean56 = cell34.canMergeWith(cell51);
        boolean boolean57 = cell28.canMergeWith(cell51);
        java.lang.String str58 = cell51.toString();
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
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + 0 + "'", int48 == 0);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "." + "'", str52, ".");
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "." + "'", str58, ".");
    }

    @Test
    public void test745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test745");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.hasEmptyCells();
        boolean boolean7 = board3.hasEmptyCells();
        int int8 = board3.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test746");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        int int6 = board3.getSize();
        boolean boolean7 = board3.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test747");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.isWinningBoard();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test748");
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
        boolean boolean64 = cell55.isEmpty();
        boolean boolean65 = cell55.isEmpty();
        cn.edu.gtiit.game2048.Cell cell66 = cell55.clone();
        boolean boolean67 = cell66.isEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertNotNull(cell66);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + true + "'", boolean67 == true);
    }

    @Test
    public void test749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test749");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        boolean boolean11 = board2.isFull();
        boolean boolean12 = board2.addRandomTile();
        int int13 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
    }

    @Test
    public void test750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test750");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(10, 1073741824);
        int int3 = position2.row();
        java.lang.String str4 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(10, 1073741824)" + "'", str4, "(10, 1073741824)");
    }

    @Test
    public void test751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test751");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isLosingBoard();
        int int7 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
    }

    @Test
    public void test752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test752");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = cell3.mergeWith(cell8);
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
    }

    @Test
    public void test753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test753");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        boolean boolean3 = board2.isLosingBoard();
        boolean boolean4 = board2.isLosingBoard();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test754");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.hasEmptyCells();
        int int7 = board2.getSize();
        int int8 = board2.getMaxValue();
        boolean boolean9 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test755");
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
        int int16 = board2.getScore();
        boolean boolean17 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 52 + "'", int14 == 52);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test756");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, 0);
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell3.clone();
        cn.edu.gtiit.game2048.Cell cell6 = cell3.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = position2.equals((java.lang.Object) cell6);
        boolean boolean9 = cell6.isEmpty();
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test757");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell0.clone();
        int int6 = cell5.getValue();
        java.lang.String str7 = cell5.toString();
        java.lang.Class<?> wildcardClass8 = cell5.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test758");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(52, (int) (short) -1);
    }

    @Test
    public void test759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test759");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test760");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, 10);
    }

    @Test
    public void test761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test761");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test762");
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
        cn.edu.gtiit.game2048.Cell cell12 = cell5.clone();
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
        org.junit.Assert.assertNotNull(cell12);
    }

    @Test
    public void test763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test763");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.hasEmptyCells();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test764");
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
        java.lang.String str12 = cell5.toString();
        cn.edu.gtiit.game2048.Board.Position position15 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (int) (short) 10);
        int int16 = position15.col();
        int int17 = position15.row();
        int int18 = position15.row();
        int int19 = position15.row();
        boolean boolean20 = cell5.equals((java.lang.Object) position15);
        int int21 = position15.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 10 + "'", int16 == 10);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 97 + "'", int17 == 97);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 97 + "'", int18 == 97);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 97 + "'", int19 == 97);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 10 + "'", int21 == 10);
    }

    @Test
    public void test765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test765");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (-1L));
        int int3 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
    }

    @Test
    public void test766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test766");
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
        boolean boolean33 = cell14.equals((java.lang.Object) "(0, 1)");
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
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test767");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1073741824, (int) (short) -1, cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, -1) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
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
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 10 + "'", int39 == 10);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 0 + "'", int40 == 0);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 10 + "'", int42 == 10);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
    }

    @Test
    public void test768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test768");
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
        boolean boolean14 = cell12.isEmpty();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        boolean boolean18 = cell15.isEmpty();
        java.lang.String str19 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell20 = cell15.clone();
        cn.edu.gtiit.game2048.Cell cell21 = cell20.clone();
        cn.edu.gtiit.game2048.Cell cell22 = cell21.clone();
        boolean boolean23 = cell12.canMergeWith(cell21);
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test769");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isLosingBoard();
        int int9 = board2.getScore();
        boolean boolean10 = board2.isFull();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board2.getCell(1073741824, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, 2) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test770");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board6.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test771");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveRight();
        boolean boolean4 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test772");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 52");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test773");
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
        int int33 = cell28.getValue();
        cn.edu.gtiit.game2048.Cell cell34 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str35 = cell34.toString();
        cn.edu.gtiit.game2048.Cell cell36 = cell34.clone();
        cn.edu.gtiit.game2048.Cell cell37 = cell34.clone();
        cn.edu.gtiit.game2048.Cell cell38 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str39 = cell38.toString();
        cn.edu.gtiit.game2048.Cell cell40 = cell38.clone();
        java.lang.String str41 = cell38.toString();
        boolean boolean42 = cell34.canMergeWith(cell38);
        boolean boolean44 = cell34.equals((java.lang.Object) 1);
        cn.edu.gtiit.game2048.Cell cell45 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str46 = cell45.toString();
        cn.edu.gtiit.game2048.Cell cell47 = cell45.clone();
        int int48 = cell47.getValue();
        cn.edu.gtiit.game2048.Cell cell49 = cell47.clone();
        boolean boolean50 = cell34.canMergeWith(cell49);
        cn.edu.gtiit.game2048.Cell cell51 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str52 = cell51.toString();
        java.lang.String str53 = cell51.toString();
        boolean boolean55 = cell51.equals((java.lang.Object) (byte) 1);
        boolean boolean56 = cell34.canMergeWith(cell51);
        boolean boolean57 = cell28.canMergeWith(cell51);
        java.lang.Class<?> wildcardClass58 = cell28.getClass();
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
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + 0 + "'", int48 == 0);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "." + "'", str52, ".");
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertNotNull(wildcardClass58);
    }

    @Test
    public void test774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test774");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board5.addRandomTile();
        boolean boolean7 = board5.moveRight();
        boolean boolean8 = board5.moveLeft();
        boolean boolean9 = board5.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test775");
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
        cn.edu.gtiit.game2048.Cell cell17 = cell0.clone();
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
    }

    @Test
    public void test776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test776");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test777");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isLosingBoard();
        boolean boolean6 = board3.isLosingBoard();
        boolean boolean7 = board3.moveUp();
        boolean boolean8 = board3.moveRight();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board3);
        boolean boolean10 = board3.isWinningBoard();
        boolean boolean11 = board3.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test778");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 35");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test779");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) '4');
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.isFull();
        int int5 = board2.getSize();
        boolean boolean6 = board2.hasEmptyCells();
        boolean boolean7 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test780");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.addRandomTile();
        boolean boolean11 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test781");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.moveLeft();
        boolean boolean8 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test782");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.hasEmptyCells();
        int int8 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test783");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 100);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test784");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 1, 10);
        int int3 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test785");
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
        boolean boolean19 = board18.isFull();
        boolean boolean20 = board18.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test786");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board9.getSize();
        boolean boolean12 = board9.addRandomTile();
        boolean boolean13 = board9.moveLeft();
        boolean boolean14 = board9.moveUp();
        boolean boolean15 = board9.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test787");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) 97);
        java.lang.String str3 = board2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |     2|\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n" + "'", str3, "Score: 0\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |     2|\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n");
    }

    @Test
    public void test788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test788");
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
        boolean boolean21 = board12.moveLeft();
        boolean boolean22 = board12.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 4 + "'", int20 == 4);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test789");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell2.canMergeWith(cell6);
        boolean boolean9 = cell2.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test790");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        int int5 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test791");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.hasEmptyCells();
        int int6 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
    }

    @Test
    public void test792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test792");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        java.lang.String str4 = cell2.toString();
        boolean boolean6 = cell2.equals((java.lang.Object) 10L);
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        java.lang.String str9 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell10 = cell7.clone();
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell13 = cell11.clone();
        boolean boolean14 = cell11.isEmpty();
        java.lang.Object obj15 = null;
        boolean boolean16 = cell11.equals(obj15);
        cn.edu.gtiit.game2048.Cell cell17 = cell11.clone();
        boolean boolean18 = cell10.canMergeWith(cell17);
        boolean boolean19 = cell2.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Cell cell20 = cell2.clone();
        cn.edu.gtiit.game2048.Cell cell21 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Cell cell23 = cell21.clone();
        cn.edu.gtiit.game2048.Cell cell24 = cell23.clone();
        cn.edu.gtiit.game2048.Cell cell25 = cell24.clone();
        boolean boolean26 = cell2.canMergeWith(cell24);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test793");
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
        int int33 = cell27.getValue();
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
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
    }

    @Test
    public void test794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test794");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test795");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board3.moveUp();
        boolean boolean5 = board3.isWinningBoard();
        boolean boolean6 = board3.moveLeft();
        boolean boolean7 = board3.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board3);
        boolean boolean9 = board3.moveRight();
        boolean boolean10 = board3.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test796");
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
        boolean boolean17 = board16.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test797");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        int int5 = position2.col();
        java.lang.String str6 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(0, 10)" + "'", str6, "(0, 10)");
    }

    @Test
    public void test798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test798");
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) 0, (int) (byte) -1, cell44);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, -1) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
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
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
    }

    @Test
    public void test799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test799");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(10, 1073741824);
        int int3 = position2.col();
        int int4 = position2.row();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cell5.clone();
        boolean boolean8 = cell7.isEmpty();
        java.lang.String str9 = cell7.toString();
        boolean boolean10 = position2.equals((java.lang.Object) cell7);
        java.lang.String str11 = cell7.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1073741824 + "'", int3 == 1073741824);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
    }

    @Test
    public void test800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test800");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (short) -1);
        int int3 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test801");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test802");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, 100L);
    }

    @Test
    public void test803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test803");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        boolean boolean4 = cell0.isEmpty();
        boolean boolean5 = cell0.isEmpty();
        cn.edu.gtiit.game2048.Cell cell6 = cell0.clone();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(cell6);
    }

    @Test
    public void test804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test804");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell57 = cell9.mergeWith(cell51);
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
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 10 + "'", int18 == 10);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + 0 + "'", int48 == 0);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "." + "'", str52, ".");
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
    }

    @Test
    public void test805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test805");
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
        cn.edu.gtiit.game2048.Cell cell16 = cell7.clone();
        int int17 = cell7.getValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test806");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, 1073741824);
        int int9 = position8.row();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = board2.equals((java.lang.Object) int9);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
    }

    @Test
    public void test807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test807");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell76 = cell14.mergeWith(cell67);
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "(0, 10)" + "'", str21, "(0, 10)");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 10 + "'", int42 == 10);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "." + "'", str52, ".");
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertNotNull(cell54);
        org.junit.Assert.assertNotNull(cell55);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertNotNull(cell57);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "." + "'", str58, ".");
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertNotNull(cell60);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "." + "'", str61, ".");
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "." + "'", str62, ".");
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "." + "'", str63, ".");
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertNotNull(cell65);
        org.junit.Assert.assertEquals("'" + str66 + "' != '" + "." + "'", str66, ".");
        org.junit.Assert.assertNotNull(cell67);
        org.junit.Assert.assertEquals("'" + str68 + "' != '" + "." + "'", str68, ".");
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "." + "'", str74, ".");
        org.junit.Assert.assertEquals("'" + str75 + "' != '" + "." + "'", str75, ".");
    }

    @Test
    public void test808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test808");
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
        cn.edu.gtiit.game2048.Cell cell16 = cell7.clone();
        int int17 = cell16.getValue();
        cn.edu.gtiit.game2048.Board.Position position20 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean22 = position20.equals((java.lang.Object) (byte) 1);
        java.lang.String str23 = position20.toString();
        int int24 = position20.col();
        boolean boolean26 = position20.equals((java.lang.Object) (byte) 100);
        java.lang.String str27 = position20.toString();
        boolean boolean29 = position20.equals((java.lang.Object) 0L);
        int int30 = position20.row();
        java.lang.String str31 = position20.toString();
        boolean boolean32 = cell16.equals((java.lang.Object) str31);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "(0, 10)" + "'", str23, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 10 + "'", int24 == 10);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "(0, 10)" + "'", str27, "(0, 10)");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "(0, 10)" + "'", str31, "(0, 10)");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test809");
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
        cn.edu.gtiit.game2048.Cell cell39 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean40 = cell35.canMergeWith(cell39);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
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
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
    }

    @Test
    public void test810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test810");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, 0L);
        boolean boolean3 = board2.isLosingBoard();
        boolean boolean4 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test811");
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
        java.lang.String str39 = cell35.toString();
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
    }

    @Test
    public void test812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test812");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        boolean boolean6 = board4.moveRight();
        boolean boolean7 = board4.isLosingBoard();
        boolean boolean8 = board4.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test813");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board7);
        boolean boolean9 = board8.moveUp();
        boolean boolean10 = board2.equals((java.lang.Object) board8);
        int int11 = board2.getSize();
        boolean boolean12 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test814");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, (int) (short) 0);
        int int3 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test815");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int3 = position2.row();
        int int4 = position2.row();
        java.lang.String str5 = position2.toString();
        java.lang.String str6 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(35, 97)" + "'", str5, "(35, 97)");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 97)" + "'", str6, "(35, 97)");
    }

    @Test
    public void test816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test816");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) 97);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test817");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cell3.clone();
        java.lang.String str5 = cell3.toString();
        java.lang.String str6 = cell3.toString();
        boolean boolean7 = cell3.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test818");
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
        int int33 = cell28.getValue();
        boolean boolean34 = cell28.isEmpty();
        cn.edu.gtiit.game2048.Cell cell35 = cell28.clone();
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
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(cell35);
    }

    @Test
    public void test819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test819");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cell3.clone();
        java.lang.String str5 = cell3.toString();
        int int6 = cell3.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test820");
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
        int int14 = board2.getMaxValue();
        int int15 = board2.getSize();
        boolean boolean16 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test821");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test822");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.isFull();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board4);
        boolean boolean7 = board4.addRandomTile();
        boolean boolean8 = board4.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test823");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(52, (int) '#');
    }

    @Test
    public void test824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test824");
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
        cn.edu.gtiit.game2048.Cell cell41 = cell34.clone();
        int int42 = cell34.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
    }

    @Test
    public void test825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test825");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        int int6 = board4.getMaxValue();
        int int7 = board4.getMaxValue();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board4);
        int int9 = board4.getSize();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell12 = board4.getCell((int) (short) -1, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
    }

    @Test
    public void test826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test826");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        boolean boolean4 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test827");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell2.canMergeWith(cell6);
        cn.edu.gtiit.game2048.Cell cell9 = cell2.clone();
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
    }

    @Test
    public void test828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test828");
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
        boolean boolean12 = board2.isFull();
        boolean boolean13 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test829");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        int int9 = board8.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
    }

    @Test
    public void test830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test830");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        int int7 = board2.getSize();
        boolean boolean8 = board2.moveLeft();
        int int9 = board2.getMaxValue();
        boolean boolean10 = board2.moveRight();
        boolean boolean11 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test831");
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
        boolean boolean14 = board9.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test832");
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
        boolean boolean14 = board9.moveRight();
        int int15 = board9.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 4 + "'", int15 == 4);
    }

    @Test
    public void test833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test833");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        int int5 = position2.col();
        int int6 = position2.col();
        int int7 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test834");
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
        boolean boolean17 = board3.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test835");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 52);
        boolean boolean3 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test836");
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
        boolean boolean32 = board12.moveDown();
        boolean boolean33 = board12.moveRight();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 4 + "'", int26 == 4);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 52 + "'", int27 == 52);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
    }

    @Test
    public void test837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test837");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test838");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        int int6 = board4.getMaxValue();
        int int7 = board4.getMaxValue();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board4);
        int int9 = board4.getSize();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board4);
        int int11 = board4.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
    }

    @Test
    public void test839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test839");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test840");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test841");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        boolean boolean6 = board4.moveDown();
        boolean boolean7 = board4.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test842");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveUp();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test843");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        int int6 = board4.getMaxValue();
        boolean boolean7 = board4.moveDown();
        boolean boolean8 = board4.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test844");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) ' ', 1);
    }

    @Test
    public void test845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test845");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, (int) (short) 0);
        int int3 = position2.row();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        boolean boolean7 = cell4.isEmpty();
        java.lang.String str8 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell4.clone();
        boolean boolean10 = position2.equals((java.lang.Object) cell4);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test846");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) 2048);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test847");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.hasEmptyCells();
        int int6 = board2.getSize();
        boolean boolean7 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test848");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        boolean boolean8 = position2.equals((java.lang.Object) 0);
        int int9 = position2.col();
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        int int13 = position12.col();
        int int14 = position12.row();
        boolean boolean15 = position2.equals((java.lang.Object) int14);
        int int16 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 10 + "'", int16 == 10);
    }

    @Test
    public void test849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test849");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        int int8 = board7.getSize();
        int int9 = board7.getScore();
        boolean boolean10 = board7.moveDown();
        int int11 = board7.getScore();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test850");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        java.lang.String str7 = cell4.toString();
        boolean boolean8 = cell0.canMergeWith(cell4);
        int int9 = cell4.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test851");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        boolean boolean6 = board4.moveRight();
        boolean boolean7 = board4.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test852");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, (int) (short) 1);
    }

    @Test
    public void test853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test853");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean10 = board2.equals((java.lang.Object) board9);
        int int11 = board2.getMaxValue();
        boolean boolean12 = board2.moveLeft();
        boolean boolean13 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test854");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
        boolean boolean8 = position2.equals((java.lang.Object) (byte) 100);
        int int9 = position2.col();
        java.lang.String str10 = position2.toString();
        cn.edu.gtiit.game2048.Board.Position position13 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int14 = position13.col();
        java.lang.String str15 = position13.toString();
        java.lang.String str16 = position13.toString();
        boolean boolean17 = position2.equals((java.lang.Object) str16);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(0, 10)" + "'", str10, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 97 + "'", int14 == 97);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "(35, 97)" + "'", str15, "(35, 97)");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "(35, 97)" + "'", str16, "(35, 97)");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test855");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test856");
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
        java.lang.Object obj17 = null;
        boolean boolean18 = position7.equals(obj17);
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test857");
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
        boolean boolean12 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test858");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, 0L);
        boolean boolean3 = board2.isLosingBoard();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '4', (-1L));
        int int9 = board8.getSize();
        boolean boolean10 = board8.hasEmptyCells();
        boolean boolean11 = board8.moveLeft();
        boolean boolean12 = board2.equals((java.lang.Object) board8);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test859");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test860");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getMaxValue();
        int int5 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test861");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (long) 97);
        boolean boolean3 = board2.moveUp();
        int int4 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 32 + "'", int4 == 32);
    }

    @Test
    public void test862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test862");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveDown();
        boolean boolean6 = board4.moveLeft();
        boolean boolean7 = board4.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test863");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell2.clone();
        java.lang.String str4 = cell2.toString();
        boolean boolean6 = cell2.equals((java.lang.Object) 10L);
        int int7 = cell2.getValue();
        java.lang.String str8 = cell2.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
    }

    @Test
    public void test864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test864");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test865");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell2 = cell1.clone();
        cn.edu.gtiit.game2048.Cell cell3 = cell1.clone();
        boolean boolean4 = cell1.isEmpty();
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test866");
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
        int int10 = cell0.getValue();
        java.lang.String str11 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
    }

    @Test
    public void test867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test867");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board11);
        boolean boolean13 = board11.moveRight();
        boolean boolean14 = board11.moveDown();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board17);
        boolean boolean19 = board11.equals((java.lang.Object) board18);
        boolean boolean20 = board11.isFull();
        boolean boolean21 = board11.isFull();
        boolean boolean22 = board2.equals((java.lang.Object) board11);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test868");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        int int3 = position2.row();
        int int4 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52 + "'", int4 == 52);
    }

    @Test
    public void test869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test869");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board5.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test870");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(35, 2048);
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        int int6 = position5.col();
        boolean boolean7 = position2.equals((java.lang.Object) int6);
        int int8 = position2.col();
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 97 + "'", int6 == 97);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2048 + "'", int8 == 2048);
    }

    @Test
    public void test871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test871");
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
        java.lang.String str51 = cell44.toString();
        boolean boolean52 = cell44.isEmpty();
        boolean boolean53 = cell35.canMergeWith(cell44);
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
        int int87 = cell82.getValue();
        boolean boolean88 = cell44.canMergeWith(cell82);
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
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 10 + "'", int42 == 10);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "." + "'", str51, ".");
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + 10 + "'", int57 == 10);
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertNotNull(cell59);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertNotNull(cell61);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "." + "'", str62, ".");
        org.junit.Assert.assertNotNull(cell63);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertNotNull(cell66);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "." + "'", str67, ".");
        org.junit.Assert.assertNotNull(cell68);
        org.junit.Assert.assertNotNull(cell69);
        org.junit.Assert.assertNotNull(cell70);
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "." + "'", str71, ".");
        org.junit.Assert.assertNotNull(cell72);
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "." + "'", str73, ".");
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + true + "'", boolean74 == true);
        org.junit.Assert.assertNotNull(cell75);
        org.junit.Assert.assertEquals("'" + str76 + "' != '" + "." + "'", str76, ".");
        org.junit.Assert.assertEquals("'" + str77 + "' != '" + "." + "'", str77, ".");
        org.junit.Assert.assertEquals("'" + str78 + "' != '" + "." + "'", str78, ".");
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertNotNull(cell80);
        org.junit.Assert.assertEquals("'" + str81 + "' != '" + "." + "'", str81, ".");
        org.junit.Assert.assertNotNull(cell82);
        org.junit.Assert.assertEquals("'" + str83 + "' != '" + "." + "'", str83, ".");
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + false + "'", boolean84 == false);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + false + "'", boolean85 == false);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + false + "'", boolean86 == false);
        org.junit.Assert.assertTrue("'" + int87 + "' != '" + 0 + "'", int87 == 0);
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + false + "'", boolean88 == false);
    }

    @Test
    public void test872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test872");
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
        boolean boolean19 = board18.moveUp();
        int int20 = board18.getScore();
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test873");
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
        boolean boolean28 = board19.moveUp();
        boolean boolean29 = board19.moveLeft();
        boolean boolean30 = board19.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 4 + "'", int16 == 4);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test874");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(3, (long) (byte) 10);
    }

    @Test
    public void test875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test875");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board5.moveRight();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test876");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        java.lang.String str5 = position2.toString();
        int int6 = position2.col();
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
        cn.edu.gtiit.game2048.Cell cell18 = cell7.clone();
        boolean boolean19 = position2.equals((java.lang.Object) cell18);
        boolean boolean20 = cell18.isEmpty();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 10)" + "'", str3, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 10)" + "'", str5, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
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
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test877");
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell20 = cell2.mergeWith(cell15);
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
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test878");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveUp();
        int int9 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
    }

    @Test
    public void test879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test879");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell2 = cell0.clone();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell5 = cell0.clone();
        cn.edu.gtiit.game2048.Cell cell6 = cell5.clone();
        cn.edu.gtiit.game2048.Cell cell7 = cell6.clone();
        cn.edu.gtiit.game2048.Cell cell8 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell9 = cell8.clone();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell12 = cell10.clone();
        java.lang.String str13 = cell10.toString();
        java.lang.String str14 = cell10.toString();
        int int15 = cell10.getValue();
        boolean boolean16 = cell9.canMergeWith(cell10);
        boolean boolean17 = cell7.canMergeWith(cell9);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test880");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean33 = board2.equals((java.lang.Object) boolean31);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "(0, 10)" + "'", str18, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 10 + "'", int19 == 10);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 10 + "'", int22 == 10);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "(0, 10)" + "'", str28, "(0, 10)");
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 10 + "'", int29 == 10);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test881");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 1);
        int int3 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test882");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell4 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cell4.clone();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cell7.clone();
        boolean boolean10 = cell9.isEmpty();
        boolean boolean11 = cell4.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell12 = cell9.clone();
        boolean boolean14 = cell9.equals((java.lang.Object) ' ');
        boolean boolean15 = cell0.canMergeWith(cell9);
        int int16 = cell0.getValue();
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
        cn.edu.gtiit.game2048.Cell cell27 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Cell cell29 = cell27.clone();
        cn.edu.gtiit.game2048.Cell cell30 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str31 = cell30.toString();
        cn.edu.gtiit.game2048.Cell cell32 = cell30.clone();
        boolean boolean33 = cell32.isEmpty();
        boolean boolean34 = cell27.canMergeWith(cell32);
        boolean boolean35 = cell19.canMergeWith(cell32);
        boolean boolean36 = cell0.canMergeWith(cell32);
        boolean boolean37 = cell32.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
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
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
    }

    @Test
    public void test883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test883");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) 'a');
        boolean boolean4 = position2.equals((java.lang.Object) (short) 0);
        boolean boolean6 = position2.equals((java.lang.Object) 10.0f);
        int int7 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
    }

    @Test
    public void test884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test884");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        cn.edu.gtiit.game2048.Cell cell4 = cell0.clone();
        boolean boolean5 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test885");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 10);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 1);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 0);
        boolean boolean8 = position2.equals((java.lang.Object) 0);
        int int9 = position2.col();
        java.lang.String str10 = position2.toString();
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        java.lang.String str13 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell14 = cell11.clone();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell17 = cell15.clone();
        boolean boolean18 = cell15.isEmpty();
        java.lang.Object obj19 = null;
        boolean boolean20 = cell15.equals(obj19);
        cn.edu.gtiit.game2048.Cell cell21 = cell15.clone();
        boolean boolean22 = cell14.canMergeWith(cell21);
        boolean boolean23 = position2.equals((java.lang.Object) cell21);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(0, 10)" + "'", str10, "(0, 10)");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test886");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 0, (long) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test887");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) -1, (int) (byte) 1);
    }

    @Test
    public void test888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test888");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test889");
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
        cn.edu.gtiit.game2048.Cell cell10 = cell2.clone();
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
    }

    @Test
    public void test890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test890");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) (short) -1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board5.addRandomTile();
        int int7 = board5.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test891");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (int) (short) 10);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        int int5 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(97, 10)" + "'", str4, "(97, 10)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97 + "'", int5 == 97);
    }
}

