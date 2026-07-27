import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3};

        double[] arr2 = {1.57, 7.654, 9.986};

        int[] arr3 = {9, 1, 3, 2, 5, 7, 0, 8};

        System.out.println("");
        int[] arrq1 = {1, 2, 3};
        // arr1.length - 1 — это индекс последнего элемента
        for (int index = 0; index <= arrq1.length - 1; index++) {
            System.out.print(arrq1[index]);
            if (index < arrq1.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("");

        // Массив 2
        double[] arrq2 = {1.57, 7.654, 9.986};
        for (int index = 0; index <= arr2.length - 1; index++) {
            System.out.print(arrq2[index]);
            if (index < arr2.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("");

        // Массив 3
        int[] arrq3 = {9, 1, 3, 2, 5, 7, 0, 8};
        for (int index = 0; index <= arr3.length - 1; index++) {
            System.out.print(arrq3[index]);
            if (index < arr3.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("");
        //ЗАДАЧА 3
        int[] array1 = {1, 2, 3};
        // array1.length - 1 — это индекс последнего элемента
        for (int index = array1.length - 1; index >= 0; index--) {
            System.out.print(array1[index]);
            if (index > 0) {
                System.out.print(", ");
            }
        }
        System.out.println("");

        // Массив 2
        double[] array2 = {1.57, 7.654, 9.986};
        for (int index = array2.length - 1; index >= 0; index--) {
            System.out.print(array2[index]);
            if (index > 0) {
                System.out.print(", ");
            }
        }
        System.out.println("");

        // Массив 3
        int[] array3 = {9, 1, 3, 2, 5, 7, 0, 8};
        for (int index = array3.length - 1; index >= 0; index--) {
            System.out.print(array3[index]);
            if (index > 0) {
                System.out.print(", ");
            }
        }
        System.out.println("");
        //ЗАДАЧА 4
        int[] arr = {1, 2, 3};
        for (int index = 0; index <= arr.length - 1; index++) {
            if (arr[index] % 2 != 0) {
                arr[index] = arr[index] + 1;
            }
        }
            System.out.println(Arrays.toString(arr));


    }
}
