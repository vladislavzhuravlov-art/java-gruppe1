package ueb;


import static ueb.Data.getCountOfOrders;

private static void showPacking(int[][] products) {

    int packedProductCount = Analyze.putIntoTheBox(products);
    System.out.print(Analyze.showBox());

    double packedWeight = Analyze.getWeightOfBox() / 1000.0;
    System.out.printf("%d Produkte untergebracht, Packgewicht: %.2fkg. \n",packedProductCount, packedWeight);
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World");

        int [] testKopie = Data.getBoxDimensions();

        for (int i = 0; i < testKopie.length; i++) {
            System.out.println(testKopie[i]);
        }

        System.out.println(Data.getCountOfOrders());
        System.out.println(Analyze.EMPTY_SIGN + "\n");

        Analyze.emptyBox();
        System.out.println(Analyze.showBox());

        int[] dimensions = Data.getBoxDimensions();

    System.out.printf("Gefüllt wird eine Box mit der Länge %d und der Breite %d.\n" +
            "Zulässiges Gesamtgewicht ist %.2f Kg.", dimensions[Data.LEN],
            dimensions[Data.WID] ,dimensions[Data.WT] / 1000.0);


    for (int i = 0; i < Data.getCountOfOrders(); i++) {
        int[][] originalProducts = Data.getOrder(i);
    }



    }
}