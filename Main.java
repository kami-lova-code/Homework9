import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[] arr = new int[]{1, 2, 3};
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        double[] weights = new double[]{1.57, 7.654, 9.986};
        for (int i = 0; i < weights.length; i++) {
            System.out.println(weights[i]);
        }

        int[] prices = {100, 200, 500, 1000};
        for (int i = 0; i < prices.length; i++) {
            System.out.println(prices[i]);
        }


        int[] arrOne = new int[]{1, 2, 3};
        for (int i = 0; i < arrOne.length; i++) {
            System.out.print(arrOne[i]);

            if (i < arrOne.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();


        double[] weightsOne = new double[]{1.57, 7.654, 9.986};
        for (int j = 0; j < weightsOne.length; j++) {
            System.out.print(weightsOne[j]);

            if (j < weightsOne.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();


        int[] pricesOne = {100, 200, 500, 1000};
        for (int i = 0; i < pricesOne.length; i++) {
            System.out.print(pricesOne[i]);

            if (i < pricesOne.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();


        int[] arrTwo = new int[]{1, 2, 3};
        for (int i = arrTwo.length - 1; i >= 0; i--) {
            System.out.print(arrTwo[i]);

            if (i > 0) {
                System.out.print(", ");
            }
        }

        System.out.println();


        double[] weightsTwo = new double[]{1.57, 7.654, 9.986};
        for (int i = weightsTwo.length - 1; i >= 0; i--) {
            System.out.print(weightsTwo[i]);

            if (i > 0) {
                System.out.print(", ");
            }
        }

        System.out.println();


        int[] pricesTwo = {100, 200, 500, 1000};
        for (int i = pricesTwo.length - 1; i >= 0; i--) {
            System.out.print(pricesTwo[i]);

            if (i > 0) {
                System.out.print(", ");
            }
        }

        System.out.println();


        int[] arrThree = {1, 2, 3};

            for (int i = 0; i < arrThree.length; i++) {
                if (arrThree[i] % 2 != 0) {
                    arrThree[i] += 1;
                }
            }

        System.out.println(Arrays.toString(arrThree));

        }
    }































































