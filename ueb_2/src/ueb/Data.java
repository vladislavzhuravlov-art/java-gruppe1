package ueb;

/**
 * enthält die zu analysierenden Daten:
 * private Konstanten:
 * - die Maße einer Box mit Länge, Breite und Maximalgewicht
 * - eine Liste von Bestellungen,
 *   jede Bestellung enthält eine Liste von Produkten,
 *   jedes Produkt enthält eine Liste von Maßen
 *
 * öffentliche Konstanten bestimmen die Reihenfolge der Maße in einer Produktangabe
 *
 * öffentliche Getter
 * - die Maße einer Box
 * - die Anzahl der Bestellungen
 * - die Produktliste einer Bestellung
 *
 * @author Gerit
 */
public class Data {

    /** bestimmt den Index der entsprechenden Information im Array eines Produkts */
    // Они определяют, где в массиве товара находится конкретная информация Вместо product[0] ты должен писать product[LEN]. Это прямое требование преподавателя.
    public static final int LEN = 0;
    public static final int WID = 1;
    public static final int WT  = 2;
    public static final int ID  = 3;

    /** Maße einer Box Länge[cm], Breite[cm], Maximalgewicht[g] */
    private static final int[] BOX_DIMENSIONS = {10, 5, 1000};

    /**
     * Array aus Bestellungen, jede Bestellung enthält ein Array von Produkten,
     * jedes Produkt besteht aus einem Array seiner Maßangaben
     * Länge[cm], Breite[cm], Gewicht[g], ID
     */
    private static final int[][][] ORDERS = {
        {/* {Länge, Breite, Gewicht, ID */
            { 1,  1,   25, 1}, // Beispiel der Aufgabenvorstellung
            { 2,  3,  150, 2},
            {10,  1,  250, 3},
            { 3,  5,  375, 4},
            { 3,  2,  150, 5}
        },
        {   { 2,  2,   40, 0},
            { 2,  2,   40, 1},
            { 8,  1,   80, 2}, // nicht in P3
            { 2,  5,  100, 3},
            { 6,  2,  100, 4},
            { 2,  1,  200, 5},
            { 1,  2,  200, 6}
        },
        {   { 2,  1,  500, 0}, // passt als Einziges in P1, P2
            { 1,  1,  600, 1}, // passt nirgends (zu schwer, wenn 0 bereits enthalten)
            { 5, 10,  200, 2}, // passt nie
            {10,  5,  500, 3}  // passt in P3, dann alleine
        },
        {   { 2,  3,  150, 2}, // Indizes unsortiert
            { 1,  1,   25, 1},
            { 3,  5,  375, 4},
            {10,  1,  250, 3},
            { 3,  2,  150, 5}
        },
        {
            { 2,  3,  200, 0}  // nur ein Product, gut für einfache Tests
        }
    };

    /**
     * Liefert die Maße einer Box.
     *
     * @return die Maße einer Box
     */
    public static int[] getBoxDimensions() {
        int [] boxDimensionsKopie = new int [BOX_DIMENSIONS.length];

        for (int i = 0; i < BOX_DIMENSIONS.length; i++) {
             boxDimensionsKopie[i] = BOX_DIMENSIONS[i];
        }
        return boxDimensionsKopie;
    }

    /**
     * Liefert die Anzahl der Bestellungen.
     *
     * @return die Anzahl der Bestellungen
     */
    public static int getCountOfOrders() {
        return ORDERS.length;
    }

    /**
     * Liefert eine tiefe(!) Kopie der Produktliste einer Bestellung.
     * Ist der Index nicht gültig, wird eine IllegalArgumentException ausgelöst.
     *
     * @param idx Index der Bestellung
     * @return eine Kopie der Produktliste einer Bestellung;
     * @throws IllegalArgumentException wenn der Index ungültig ist
     */
    // который должен создавать глубокую копию (tiefe Kopie) выбранного заказа.
    // zb: idx = 2, то есть мы работаем исключительно с третьим заказом.
    public static int[][] getOrder(int idx) {


        if (idx < 0 || idx > ORDERS.length - 1) {
            throw new IllegalArgumentException();
        }

        int [][]OrderKopie = ORDERS[idx].clone();
            for (int i = 0; i < ORDERS[idx].length; i++)  { // hier gehen wir alle waren(i) einer bestelung(ORDERS[idx].length)
                OrderKopie[i] = ORDERS[idx][i].clone(); // mit clone werden alle zeihlen koppirt eines reihe kopiert
            }

        return OrderKopie;
    }

    // 3d ORDERS[idx] ist unsere bestelung sie hat -> 2d mehrere wahren, mehrere waren sie haben -> 1d mehrere eingescheften haben
    public static int[][] getOrderZwaiSchleifen(int idx) {

        if (idx < 0 || idx > ORDERS.length - 1) {
            throw new IllegalArgumentException();
        }

        int [][] OrdnerKopie = new int [ORDERS[idx].length][]; // ORDERS[idx] ist eine Bestellung, [] soll zukunftig eine Ware sein.

        for (int i = 0; i < ORDERS[idx].length; i++) {
            OrdnerKopie[i] = new int [ORDERS[idx][i].length]; // Эта строка создаёт новый одномерный массив внутри нашего двумерного массива. Да, ты правильно понял! Только мы пока не заполняем массив, а создаём его.

            for (int j = 0; j < ORDERS[idx][i].length; j++) { // Потому что второй цикл j должен перебрать все характеристики одного товара, а не все товары заказа
                OrdnerKopie[i][j] = ORDERS[idx][i][j]; // Да! По сути, это обычное присваивание int = int. Просто числа находятся в массивах разной размерности, поэтому путь к ним разный.  Можно ли написать проще?  Да, можно заранее выбрать заказ:  int[][] bestellung = ORDERS[idx];
                // По сути, это то же самое, что int a = 0; int b = 150; a = b;
                // Только в массивах нам сначала нужно найти нужное число с помощью индексов.
            }
        }
        return OrdnerKopie;
    }

}
