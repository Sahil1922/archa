import java.io.*;
import java.util.*;

public class RandomAccessArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Step 1: Read array size
            System.out.print("Enter number of elements: ");
            int n = sc.nextInt();

            if (n <= 0) {
                System.out.println("Invalid size!");
                return;
            }

            int[] arr = new int[n];

            // Step 2: Read array elements
            System.out.println("Enter array elements:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Step 3: Write to Random Access File (byte stream)
            RandomAccessFile file = new RandomAccessFile("array.dat", "rw");

            // Write number of elements first
            file.writeInt(n);

            // Write array elements
            for (int i = 0; i < n; i++) {
                file.writeInt(arr[i]);
            }

            System.out.println("Array written to file successfully!");

            // Step 4: Update element at specific index
            System.out.print("Enter index to update: ");
            int index = sc.nextInt();

            if (index < 0 || index >= n) {
                System.out.println("Invalid index!");
                file.close();
                return;
            }

            System.out.print("Enter new value: ");
            int newValue = sc.nextInt();

            // Calculate position:
            // First int (n) → 4 bytes
            // Each element → 4 bytes
            long position = 4 + (index * 4);

            // Move pointer to exact position
            file.seek(position);

            // Update value
            file.writeInt(newValue);

            System.out.println("Element updated successfully!");

            // Step 5: Display updated array
            file.seek(0);
            int size = file.readInt();

            System.out.println("Updated array:");
            for (int i = 0; i < size; i++) {
                System.out.print(file.readInt() + " ");
            }

            file.close();

        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }
}