import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[] numbers = new int[]{1, 2, 3};
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        double[] weights = new double[]{1.57, 7.654, 9.986};
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(weights[i]);
        }

        int[] prices = {160, 200, 500, 1000};
        for (int i = 0; i < prices.length; i++) {
            System.out.println(prices[i]);
        }


        int[] numbersOne = new int[]{1, 2, 3};
        for (int i = 0; i < numbersOne.length; i++) {
            System.out.print(numbersOne[i]);

            if (i < numbersOne.length - 1) {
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


        int[] numbersTwo = new int[]{3, 2, 1};
        for (int i = 0; i < numbersTwo.length; i++) {
            System.out.print(numbersTwo[i]);

            if (i < numbersTwo.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();


        double[] weightsTwo = new double[]{9.986, 7.654, 1.57};
        for (int i = 0; i < weightsTwo.length; i++) {
            System.out.print(weightsTwo[i]);

            if (i < weightsTwo.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();


        int[] pricesTwo = {1000, 500, 200, 100};
        for (int i = 0; i < pricesTwo.length; i++) {
            System.out.print(pricesTwo[i]);

            if (i < pricesTwo.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();


        int[] numberThree = new int[]{1, 2, 3};
        for (int i = 0; i < numberThree.length; i++) {

            if (numberThree[i] % 2 != 0) {
                numberThree[i] += 1;
            }
        }

        System.out.println(Arrays.toString(numberThree));

    }
}






























































