package ueb;

public class Analyze {

static final int EMPTY = -1;
static final String EMPTY_SIGN = "-";
static final int BOX_LENGTH = Data.getBoxDimensions()[Data.LEN];
static final int BOX_WIDTH = Data.getBoxDimensions()[Data.WID];

private static int remainingWeight = Data.getBoxDimensions()[Data.WT];
private static int [][]box = new int [BOX_LENGTH][BOX_WIDTH];


public static String showBox() {
    String result = "";

    for (int i = 0; i < box[0].length; i++) {
        for (int j = 0; j < box.length; j++) {
            if (box[j][i] == EMPTY) {
                result = result + " " + EMPTY_SIGN;
            }else {
                result = result + " " + box[j][i]; // Ты правильно понял: мы располагаем индексы в соответствии с размерностями массива, а не с последовательностью циклов. Это позволяет не выходить за границы массива и обращаться к правильным клеткам.
            }
        }
        result = result + "\n";
    }
    return result;
}


static void emptyBox() {

    remainingWeight = Data.getBoxDimensions()[Data.WT];

    for (int i = 0; i < box[0].length; i ++) {
        for (int j = 0; j < box.length; j++) {
            box[j][i] = EMPTY;
        }
    }
}



static boolean productFitsAt(int x, int y, int[] product) {
    boolean result = false;
// Сначала проверяем, помещается ли товар по размерам. // Из размеров коробки вычитаем начальные координаты x и y. // Оставшееся место должно быть больше или равно размерам товара.
    if (x >= 0 && y >= 0 &&box.length - x >= product[Data.LEN] && box[0].length - y >= product[Data.WID]) {
         result = true;

        // Начинаем с y и прибавляем ширину товара, // чтобы получить конечную границу по вертикали.
        for (int i = y; i < (y + product[Data.WID]); i++) {
            // Аналогично по горизонтали: если x = 4 и длина = 3 // проверяем клетки 4, 5, 6 и останавливаемся на 7.
            for (int j = x; j < (x + product[Data.LEN]); j++) {
                // Если хотя бы одна клетка занята, товар не помещается.
                if (box[j][i] != EMPTY) {
                    result = false;
                }
            }
        }
    }
    return result;
}


    static int[] getFreePositionToFit(int[] product) {

        int[] coordinates = null; // задача метода — найти одну подходящую начальную позицию для одного товара, а не все свободные позиции коробки.

        for (int i = 0; i < box.length && coordinates == null; i++) { // ohne && coordinates В результате метод вернёт последнюю подходящую позицию вместо первой, как требует задание. Как только мы нашли позицию, coordinates больше не равен null. und dann stop
            for (int j = 0; j < box[0].length && coordinates == null; j++) {
                if ( productFitsAt(i,j,product) ) {
                    coordinates = new int [] {i,j};
                }
            }
        }
        return coordinates;
    }


    static boolean putProductIntoBox(int[] product) {

        boolean result = false;

        // Сохраняем найденные координаты, чтобы не искать место повторно.
        int[] coordinates = getFreePositionToFit(product);

        // Проверяем, найдено ли свободное место и хватает ли допустимого веса.
        if (coordinates != null && product[Data.WT] <= remainingWeight) {

            // Начинаем с найденной координаты y и прибавляем ширину товара. // Например, если y = 2, а ширина = 3, то граница будет 2 + 3 = 5. // Цикл пройдёт через клетки 2, 3, 4 и остановится на 5.
            for (int i = coordinates[1]; i < coordinates[1] + product[Data.WID]; i++) {

                // Аналогично по горизонтали: если x = 4, а длина = 4, // то граница будет 4 + 4 = 8. // Цикл заполнит клетки 4, 5, 6, 7 и остановится на 8.
                for (int j = coordinates[0]; j < coordinates[0] + product[Data.LEN]; j++) {

                    // j и i определяют, куда записываем число // а ID товара определяет, какое число записываем // Например, все клетки товара с ID 7 заполняются числом 7.
                    box[j][i] = product[Data.ID];
                }
            }
            remainingWeight -= product[Data.WT];

            result = true;
        }

        return result;
    }


    public static int putIntoTheBox(int[][] products) {
        emptyBox();
        int count = 0;

        for (int i = 0; i < products.length; i++) {
            if (putProductIntoBox(products[i]) ) {
                count ++;
            }
        }
    return count;
    }


    public static void arrangeEveryProduct(int[][] products) {

        for (int i = 0; i < products.length; i++ ) {
           if (products[i][Data.LEN] < products[i][Data.WID]) {
               int temp = products[i][Data.LEN];
               products[i][Data.LEN] = products[i][Data.WID];
               products[i][Data.WID] = temp;
           }
        }
    }


    public static void sortProductsByArea(int[][] products) {
        for (int i = 0; i < products.length - 1; i++) {
            for (int j = 0; j < products.length - 1 - i; j++) {
                if ( (products[j][Data.LEN] * products[j][Data.WID]) < (products[j + 1][Data.LEN] * products[j + 1][Data.WID]) ) {
                    int[] temp = products[j];
                    products[j] =  products[j + 1];
                    products[j + 1] = temp;
                }
            }
        }
    }

public static int getWeightOfBox() {
    return Data.getBoxDimensions()[Data.WT] - remainingWeight;
}






















}



