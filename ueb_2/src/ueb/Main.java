package ueb;


import static ueb.Data.getCountOfOrders;


public class Main {
    private static void showPacking(int[][] products) {

        int packedProductCount = Analyze.putIntoTheBox(products);
        System.out.print(Analyze.showBox());

        double packedWeight = Analyze.getWeightOfBox() / 1000.0;
        System.out.printf("%d Produkte untergebracht, Packgewicht: %.2fkg. \n",packedProductCount, packedWeight);
    }

    public static void main(String[] args) {
        System.out.println("Hello World");

        int[] dimensions = Data.getBoxDimensions();

    System.out.printf("Gefüllt wird eine Box mit der Länge %d und der Breite %d.\n" +
            "Zulässiges Gesamtgewicht ist %.2f Kg.", dimensions[Data.LEN],
            dimensions[Data.WID] ,dimensions[Data.WT] / 1000.0);

                        // die Anzahl der Bestellungen >>i sit ein 3d order
    for (int i = 0; i < Data.getCountOfOrders(); i++) {

        int[][] originalProducts = Data.getOrder(i); // Здесь мы получаем глубокую копию одного заказа из трёхмерного массива ORDERS и сохраняем её в двумерном массиве originalProducts. Внутри находятся товары и их характеристики.

        System.out.printf("Bestellung %d mit unveränderten Produkten:\n", i + 1);
        showPacking(originalProducts);

        int[][] arrangedProducts = Data.getOrder(i);
        Analyze.arrangeEveryProduct(arrangedProducts);

        System.out.printf("Bestellung %d mit arrangierten Produkten:\n", i + 1);
        showPacking(arrangedProducts);

        int [][] sortedProducts = Data.getOrder(i);
        Analyze.sortProductsByArea(sortedProducts);

        System.out.printf("Bestellung %d mit nach Fläche sortierten Produkten:\n", i + 1);
        showPacking(sortedProducts);
    }



    }
}