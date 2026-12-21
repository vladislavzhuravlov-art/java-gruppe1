package ueb;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static ueb.Data.LEN;
import static ueb.Data.WID;

/**
 * Mit Aufgabe 2 herausgegebene Tests.
 * Das Bestehen dieser Tests ist eine Mindestanforderung.
 *
 * @author klk
 */
public class PubAnalyzeTest {

    //<editor-fold desc="showBox">
    // Dieser Test muss als Erstes bestehen, damit die getestete Methode für weitere Tests genutzt werden kann.
    @Test
    public void test0ShowBox_AfterPuttingOneProductIntoBox() {
        //eine Bestellung mit einem einzigen Produkt wird in die Box gelegt
        int[][] order = new int[][]{{2, 3, 100, 1}};
        int unused = Analyze.putIntoTheBox(order);
        String expected = """
                 1 1 - - - - - - - -
                 1 1 - - - - - - - -
                 1 1 - - - - - - - -
                 - - - - - - - - - -
                 - - - - - - - - - -
                """;
        assertEquals(expected, Analyze.showBox());
    }
    //</editor-fold>

    //<editor-fold desc="productFitsAt">
    @Test
    public void testProductFitsAt_FillsComplete() {
        Analyze.emptyBox();
        int[] box = Data.getBoxDimensions();
        int[] product = new int[]{box[LEN], box[WID], 1000, 0};
        assertTrue(Analyze.productFitsAt(0, 0, product));
    }

    @Test
    public void testProductFitsAt_TooBig() {
        Analyze.emptyBox();
        int[] box = Data.getBoxDimensions();

        int[] product = new int[]{box[LEN] + 1, box[WID], 1000, 0};
        assertFalse(Analyze.productFitsAt(0, 0, product));

        product = new int[]{box[LEN], box[WID] + 1, 1000, 0};
        assertFalse(Analyze.productFitsAt(0, 0, product));

        product = new int[]{box[LEN], box[WID] , 1001, 0};
        assertTrue(Analyze.productFitsAt(0, 0, product)); //Gewicht irrelevant
    }

    @Test
    public void testProductFitsAt_BottomRight() {
        Analyze.emptyBox();
        int[] box = Data.getBoxDimensions();
        int[] product = new int[]{1, 1, 1000, 0};
        assertTrue(Analyze.productFitsAt(box[LEN]-1, box[WID]-1, product));
    }

    @Test
    public void testProductFitsAt_Not() {
        Analyze.emptyBox();
        int[] box = Data.getBoxDimensions();
        int[] product = new int[]{2, 2, 1000, 0};
        assertFalse(Analyze.productFitsAt(box[LEN]-1, box[WID]-1, product));
    }
    //</editor-fold>

    //<editor-fold desc="getFreePositionToFit">
    // nur mit leerer Box testbar, da die ein Attribut der Klasse ist
    @Test
    public void testGetFreePositionToFit_FillsComplete() {
        Analyze.emptyBox();
        int[] box = Data.getBoxDimensions();
        int[] product = new int[]{box[LEN], box[WID], 1000, 0};
        assertArrayEquals(new int[]{0, 0}, Analyze.getFreePositionToFit(product));
    }

    @Test
    public void testGetFreePositionToFit_SmallThing() {
        Analyze.emptyBox();
        int[] product = new int[]{1, 1, 1, 0};
        assertArrayEquals(new int[]{0, 0}, Analyze.getFreePositionToFit(product));
    }

    @Test
    public void testGetFreePositionToFit_TooBig() {
        Analyze.emptyBox();
        int[] box = Data.getBoxDimensions();
        int[] product = new int[]{box[LEN] + 1, box[WID] + 1, 1000, 0};
        assertNull(Analyze.getFreePositionToFit(product));
    }
    //</editor-fold>

    //<editor-fold desc="putProductIntoBox">
    @Test
    public void testPutProductIntoBox_fits_showBox() {
        Analyze.emptyBox();
        boolean fits = Analyze.putProductIntoBox(new int[]{10, 1, 100, 1});
        String expected = """
                 1 1 1 1 1 1 1 1 1 1
                 - - - - - - - - - -
                 - - - - - - - - - -
                 - - - - - - - - - -
                 - - - - - - - - - -
                """;
        assertTrue(fits);
        assertEquals(expected, Analyze.showBox(),
                     "\nexpected:\n"+ expected +
                             "\nbut got:\n" + Analyze.showBox());
    }

    @Test
    public void testPutProductIntoBox_tooBig_showBox() {
        Analyze.emptyBox();
        boolean fits = Analyze.putProductIntoBox(new int[]{11, 1, 100, 1});
        String expected = """
                 - - - - - - - - - -
                 - - - - - - - - - -
                 - - - - - - - - - -
                 - - - - - - - - - -
                 - - - - - - - - - -
                """;
        assertFalse(fits);
        assertEquals(expected, Analyze.showBox(),
                     "\nexpected:\n"+ expected +
                             "\nbut got:\n" + Analyze.showBox());
    }
    //</editor-fold>

    //<editor-fold desc="putIntoTheBox">
    @Test
    public void testPutIntoTheBox_order0_count() {
        int[][] order = Data.getOrder(0);
        assertEquals(4, Analyze.putIntoTheBox(order));
    }

    @Test
    public void testPutIntoTheBox_order0_showBox() {
        int[][] order = Data.getOrder(0);
        int unused = Analyze.putIntoTheBox(order);
        String expected = """
                 1 - 5 5 5 - - - - -
                 2 2 5 5 5 - - - - -
                 2 2 - - - - - - - -
                 2 2 - - - - - - - -
                 3 3 3 3 3 3 3 3 3 3
                """;
        assertEquals(expected, Analyze.showBox(),
                     "\nexpected:\n"+ expected +
                             "\nbut got:\n" + Analyze.showBox());
    }

    @Test
    public void testPutIntoTheBox_order0_weight() {
        int[][] order = Data.getOrder(0);
        int unused = Analyze.putIntoTheBox(order);
        assertEquals(575, Analyze.getWeightOfBox());
    }


    @Test
    public void testPutIntoTheBox_order1_count() {
        int[][] order = Data.getOrder(1);
        assertEquals(7, Analyze.putIntoTheBox(order));
    }

    @Test
    public void testPutIntoTheBox_order2_count() {
        int[][] order = Data.getOrder(2);
        assertEquals(1, Analyze.putIntoTheBox(order));
    }

    @Test
    public void testPutIntoTheBox_order3_count() {
        int[][] order = Data.getOrder(3);
        assertEquals(4, Analyze.putIntoTheBox(order));
    }

    @Test
    public void testPutIntoTheBox_order4_count() {
        int[][] order = Data.getOrder(4);
        assertEquals(1, Analyze.putIntoTheBox(order));
    }
    //</editor-fold>

    //<editor-fold desc="arrangeEveryProduct">

    @Test
    public void testArrangeEveryProduct_order0() {
        int[][] order = Data.getOrder(0);
        Analyze.arrangeEveryProduct(order);
        int[] exp0 = new int[]{ 1,  1,   25, 1};
        int[] exp1 = new int[]{ 3,  2,  150, 2};
        int[] exp2 = new int[]{10,  1,  250, 3};
        int[] exp3 = new int[]{ 5,  3,  375, 4};
        int[] exp4 = new int[]{ 3,  2,  150, 5};
        assertArrayEquals(exp0, order[0], "expected: " + Arrays.toString(exp0) + " but got: " + Arrays.toString(order[0]));
        assertArrayEquals(exp1, order[1], "expected: " + Arrays.toString(exp1) + " but got: " + Arrays.toString(order[1]));
        assertArrayEquals(exp2, order[2], "expected: " + Arrays.toString(exp2) + " but got: " + Arrays.toString(order[2]));
        assertArrayEquals(exp3, order[3], "expected: " + Arrays.toString(exp3) + " but got: " + Arrays.toString(order[3]));
        assertArrayEquals(exp4, order[4], "expected: " + Arrays.toString(exp4) + " but got: " + Arrays.toString(order[4]));
    }

    @Test
    public void testArrangeEveryProduct_order1() {
        int[][] order = Data.getOrder(1);
        Analyze.arrangeEveryProduct(order);
        int[] exp0 = new int[] { 2,  2,   40, 0};
        int[] exp1 = new int[] { 2,  2,   40, 1};
        int[] exp2 = new int[] { 8,  1,   80, 2};
        int[] exp3 = new int[] { 5,  2,  100, 3};
        int[] exp4 = new int[] { 6,  2,  100, 4};
        int[] exp5 = new int[] { 2,  1,  200, 5};
        int[] exp6 = new int[] { 2,  1,  200, 6};
        assertArrayEquals(exp0, order[0], "expected: " + Arrays.toString(exp0) + " but got: " + Arrays.toString(order[0]));
        assertArrayEquals(exp1, order[1], "expected: " + Arrays.toString(exp1) + " but got: " + Arrays.toString(order[1]));
        assertArrayEquals(exp2, order[2], "expected: " + Arrays.toString(exp2) + " but got: " + Arrays.toString(order[2]));
        assertArrayEquals(exp3, order[3], "expected: " + Arrays.toString(exp3) + " but got: " + Arrays.toString(order[3]));
        assertArrayEquals(exp4, order[4], "expected: " + Arrays.toString(exp4) + " but got: " + Arrays.toString(order[4]));
        assertArrayEquals(exp5, order[5], "expected: " + Arrays.toString(exp5) + " but got: " + Arrays.toString(order[5]));
        assertArrayEquals(exp6, order[6], "expected: " + Arrays.toString(exp6) + " but got: " + Arrays.toString(order[6]));
    }

    @Test
    public void testArrangeEveryProduct_order2() {
        int[][] order = Data.getOrder(2);
        Analyze.arrangeEveryProduct(order);
        int[] exp0 = new int[] { 2,  1,  500, 0};
        int[] exp1 = new int[] { 1,  1,  600, 1};
        int[] exp2 = new int[] {10,  5,  200, 2};
        int[] exp3 = new int[] {10,  5,  500, 3};
        assertArrayEquals(exp0, order[0], "expected: " + Arrays.toString(exp0) + " but got: " + Arrays.toString(order[0]));
        assertArrayEquals(exp1, order[1], "expected: " + Arrays.toString(exp1) + " but got: " + Arrays.toString(order[1]));
        assertArrayEquals(exp2, order[2], "expected: " + Arrays.toString(exp2) + " but got: " + Arrays.toString(order[2]));
        assertArrayEquals(exp3, order[3], "expected: " + Arrays.toString(exp3) + " but got: " + Arrays.toString(order[3]));
    }
    //</editor-fold>

    //<editor-fold desc="sortProductsByArea">
    @Test
    public void testSortProductsByArea_order0() {
        int[][] order = Data.getOrder(0);
        Analyze.sortProductsByArea(order);
        int[] exp0 = new int[]{ 3,  5,  375, 4};
        int[] exp1 = new int[]{10,  1,  250, 3};
        int[] exp2 = new int[]{ 2,  3,  150, 2};
        int[] exp3 = new int[]{ 3,  2,  150, 5};
        int[] exp4 = new int[]{ 1,  1,   25, 1};
        assertArrayEquals(exp0, order[0], "expected: " + Arrays.toString(exp0) + " but got: " + Arrays.toString(order[0]));
        assertArrayEquals(exp1, order[1], "expected: " + Arrays.toString(exp1) + " but got: " + Arrays.toString(order[1]));
        assertArrayEquals(exp2, order[2], "expected: " + Arrays.toString(exp2) + " but got: " + Arrays.toString(order[2]));
        assertArrayEquals(exp3, order[3], "expected: " + Arrays.toString(exp3) + " but got: " + Arrays.toString(order[3]));
        assertArrayEquals(exp4, order[4], "expected: " + Arrays.toString(exp4) + " but got: " + Arrays.toString(order[4]));
    }

    @Test
    public void testSortProductsByArea_order1() {
        int[][] order = Data.getOrder(1);
        Analyze.sortProductsByArea(order);
        int[] exp0 = new int[] { 6,  2,  100, 4}; // A = 12
        int[] exp1 = new int[] { 2,  5,  100, 3}; // A = 10
        int[] exp2 = new int[] { 8,  1,   80, 2}; // A = 8
        int[] exp3 = new int[] { 2,  2,   40, 0}; // A = 4
        int[] exp4 = new int[] { 2,  2,   40, 1}; // A = 4
        int[] exp5 = new int[] { 2,  1,  200, 5}; // A = 2
        int[] exp6 = new int[] { 1,  2,  200, 6}; // A = 2
        assertArrayEquals(exp0, order[0], "expected: " + Arrays.toString(exp0) + " but got: " + Arrays.toString(order[0]));
        assertArrayEquals(exp1, order[1], "expected: " + Arrays.toString(exp1) + " but got: " + Arrays.toString(order[1]));
        assertArrayEquals(exp2, order[2], "expected: " + Arrays.toString(exp2) + " but got: " + Arrays.toString(order[2]));
        assertArrayEquals(exp3, order[3], "expected: " + Arrays.toString(exp3) + " but got: " + Arrays.toString(order[3]));
        assertArrayEquals(exp4, order[4], "expected: " + Arrays.toString(exp4) + " but got: " + Arrays.toString(order[4]));
        assertArrayEquals(exp5, order[5], "expected: " + Arrays.toString(exp5) + " but got: " + Arrays.toString(order[5]));
        assertArrayEquals(exp6, order[6], "expected: " + Arrays.toString(exp6) + " but got: " + Arrays.toString(order[6]));
    }

    @Test
    public void testSortProductsByArea_order2() {
        int[][] order = Data.getOrder(2);
        Analyze.sortProductsByArea(order);
        int[] exp0 = new int[] { 5, 10,  200, 2}; // A = 50
        int[] exp1 = new int[] {10,  5,  500, 3}; // A = 50
        int[] exp2 = new int[] { 2,  1,  500, 0}; // A = 2
        int[] exp3 = new int[] { 1,  1,  600, 1}; // A = 1

        assertArrayEquals(exp0, order[0], "expected: " + Arrays.toString(exp0) + " but got: " + Arrays.toString(order[0]));
        assertArrayEquals(exp1, order[1], "expected: " + Arrays.toString(exp1) + " but got: " + Arrays.toString(order[1]));
        assertArrayEquals(exp2, order[2], "expected: " + Arrays.toString(exp2) + " but got: " + Arrays.toString(order[2]));
        assertArrayEquals(exp3, order[3], "expected: " + Arrays.toString(exp3) + " but got: " + Arrays.toString(order[3]));

    }
    //</editor-fold>

}