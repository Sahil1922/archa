import java.util.*;

// Radix Sort using List Collection
public class RadixSortList {

    // Function to get maximum number
    public static int getMax(List<Integer> list) {
        int max = list.get(0);
        for (int num : list) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    // Radix Sort function
    public static void radixSort(List<Integer> list) {

        int max = getMax(list);

        // Perform counting sort for every digit
        for (int exp = 1; max / exp > 0; exp *= 10) {

            // Create 10 buckets (0–9)
            List<List<Integer>> buckets = new ArrayList<>();

            for (int i = 0; i < 10; i++) {
                buckets.add(new ArrayList<>());
            }

            // Place elements into buckets
            for (int num : list) {
                int digit = (num / exp) % 10;
                buckets.get(digit).add(num);
            }

            // Collect back into list
            list.clear();

            for (int i = 0; i < 10; i++) {
                list.addAll(buckets.get(i));
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input");
            return;
        }

        List<Integer> list = new ArrayList<>();

        System.out.println("Enter positive integers:");
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();

            if (val < 0) {
                System.out.println("Invalid input");
                return;
            }

            list.add(val);
        }

        System.out.println("Before Sorting:");
        System.out.println(list);

        radixSort(list);

        System.out.println("After Sorting:");
        System.out.println(list);
    }
}