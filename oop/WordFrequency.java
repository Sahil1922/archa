import java.io.*;
import java.util.*;

public class WordFrequency {

    public static void main(String[] args) {

        // Step 1: Check command line argument
        if (args.length != 1) {
            System.out.println("Usage: java WordFrequency <filename>");
            return;
        }

        String fileName = args[0];

        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));

            // Map to store word frequencies
            HashMap<String, Integer> map = new HashMap<>();

            String line;

            // Step 2: Read file line by line
            while ((line = br.readLine()) != null) {

                // Remove punctuation and convert to lowercase
                line = line.replaceAll("[^a-zA-Z ]", "").toLowerCase();

                // Step 3: Split into words (tokens)
                String[] words = line.split("\\s+");

                // Step 4: Count frequency
                for (String word : words) {
                    if (word.length() == 0) continue;

                    if (map.containsKey(word)) {
                        map.put(word, map.get(word) + 1);
                    } else {
                        map.put(word, 1);
                    }
                }
            }

            br.close();

            // Step 5: Display result
            System.out.println("Word\tFrequency");

            for (String word : map.keySet()) {
                System.out.println(word + "\t" + map.get(word));
            }

        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }
}