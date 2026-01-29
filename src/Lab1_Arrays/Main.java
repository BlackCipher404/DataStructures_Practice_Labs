package Lab1_Arrays;

public class Main {
    public static void main(String[] args) {
        Arrayss arr = new Arrayss();

        int[] numbers = {9, 1, 2, 3, 4, 5, 6, 7, 8};
        java.util.Arrays.sort(numbers);
        arr.Travesal(numbers);

        int result = arr.binarySearch(numbers, 9);

        if (result != -1)
            System.out.println("Value found at index:" + result);
        else
            System.out.println("Value not found");
    }
}