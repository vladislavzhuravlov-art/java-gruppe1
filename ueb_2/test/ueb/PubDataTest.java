package ueb;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Mit Aufgabe 2 herausgegebene Tests.
 * Das Bestehen dieser Tests ist eine Mindestanforderung.
 *
 * @author klk
 */
public class PubDataTest {

    @Test
    public void testGetBoxDimensions() {
        assertArrayEquals(new int[]{10, 5, 1000}, Data.getBoxDimensions());
    }

    @Test
    public void testGetBoxDimensions_deepCopy() {
        int[] dim = Data.getBoxDimensions();            // Kopie holen
        int orgValue = dim[0];                          // Originalwert merken
        dim[0] = 999;                                   // Wert in der Kopie ändern
        int nowInConstant = Data.getBoxDimensions()[0]; // was steht jetzt als Wert in der Konstante?
        dim[0] = orgValue;                              // für folgende Tests wieder herstellen, falls keine tiefe Kopie gemacht wurde
        assertEquals(orgValue, nowInConstant);
    }

    @Test
    public void testGetCountOfOrders() {
        assertEquals(5, Data.getCountOfOrders());
    }

    @Test
    public void testGetOrder0() {
        assertTrue(Arrays.deepEquals(new int[][]
                {  { 1,  1,   25, 1},
                   { 2,  3,  150, 2},
                   {10,  1,  250, 3},
                   { 3,  5,  375, 4},
                   { 3,  2,  150, 5}
                }, Data.getOrder(0)));
    }

    @Test
    public void testGetOrder1() {
        assertTrue(Arrays.deepEquals(new int[][]
                {  { 2,  2,   40, 0},
                   { 2,  2,   40, 1},
                   { 8,  1,   80, 2},
                   { 2,  5,  100, 3},
                   { 6,  2,  100, 4},
                   { 2,  1,  200, 5},
                   { 1,  2,  200, 6}
                }, Data.getOrder(1)));
    }

    @Test
    public void testGetOrder2() {
        assertTrue(Arrays.deepEquals(new int[][]
                {   { 2,  1,  500, 0},
                    { 1,  1,  600, 1},
                    { 5, 10,  200, 2},
                    {10,  5,  500, 3}
                }, Data.getOrder(2)));
    }

    @Test
    public void testGetOrder3() {
        assertTrue(Arrays.deepEquals(new int[][]
               {  { 2,  3,  150, 2}, //indices not in order
                  { 1,  1,   25, 1},
                  { 3,  5,  375, 4},
                  {10,  1,  250, 3},
                  { 3,  2,  150, 5}
               }, Data.getOrder(3)));
    }

    @Test
    public void testGetOrder4() {
        assertTrue(Arrays.deepEquals(new int[][]
               {
                  { 2,  3,  200, 0} //only one product, good for basic tests
               }, Data.getOrder(4)));
    }

    @Test
    public void testGetOrder_InvalidIndexNegative() {
        assertThrows(IllegalArgumentException.class, () -> Data.getOrder(-331));
    }

    @Test
    public void testGetOrder_InvalidIndexTooBig() {
        assertThrows(IllegalArgumentException.class, () -> Data.getOrder(Data.getCountOfOrders()));
    }

    @Test
    public void testGetOrder_deepCopyFirstElement() {
        // wenn tiefe Kopie gemacht wurde, wird Originalwert beibehalten
        int[][] copy = Data.getOrder(0);            // Kopie holen
        int orgValue = copy[0][0];                      // Originalwert merken
        copy[0][0]   = 999;	                            // Wert in der Kopie ändern
        int nowInConstant = Data.getOrder(0)[0][0]; // was steht jetzt als Wert in der Konstante?
        copy[0][0]   = orgValue;                        // für folgende Tests wieder herstellen, falls keine tiefe Kopie gemacht wurde
        assertEquals(orgValue, nowInConstant);
    }

    @Test
    public void testGetOrder_deepCopyLastElement() {
        // wenn tiefe Kopie gemacht wurde, wird Originalwert beibehalten
        int[][] copy = Data.getOrder(1);            // Kopie holen
        int orgValue = copy[6][0];                      // Originalwert merken
        copy[6][0]   = 999;	                            // Wert in der Kopie ändern
        int nowInConstant = Data.getOrder(1)[6][0]; // was steht jetzt als Wert in der Konstante?
        copy[6][0]   = orgValue;                        // für folgende Tests wieder herstellen, falls keine tiefe Kopie gemacht wurde
        assertEquals(orgValue, nowInConstant);
    }
}