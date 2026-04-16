public class GenericSort {

    // Generic method to sort comparable objects (using Bubble Sort)
    public static <T extends Comparable<T>> void sort(T[] arr) {

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                // Compare using compareTo()
                if (arr[j].compareTo(arr[j + 1]) > 0) {

                    // Swap
                    T temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Method to display array
    public static <T> void display(T[] arr) {
        for (T val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {

        // Integer array
        Integer[] intArr = {5, 2, 9, 1, 3};

        // String array
        String[] strArr = {"Java", "C", "Python", "Go"};

        System.out.println("Before Sorting (Integer):");
        display(intArr);

        sort(intArr);

        System.out.println("After Sorting (Integer):");
        display(intArr);

        System.out.println("\nBefore Sorting (String):");
        display(strArr);

        sort(strArr);

        System.out.println("After Sorting (String):");
        display(strArr);
    }
}