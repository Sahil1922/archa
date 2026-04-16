import java.io.*;
import java.util.*;

public class RemoveDuplicateEmails {

    public static void main(String[] args) {

        // Step 1: Check command line argument
        if (args.length != 1) {
            System.out.println("Usage: java RemoveDuplicateEmails <filename>");
            return;
        }

        String fileName = args[0];

        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));

            // HashMap to remove duplicates
            HashMap<String, Boolean> map = new HashMap<>();

            String line;

            // Step 2: Read file line by line
            while ((line = br.readLine()) != null) {

                // Trim spaces
                line = line.trim();

                if (line.length() == 0) continue;

                // Insert into map (duplicates automatically ignored)
                map.put(line, true);
            }

            br.close();

            // Step 3: Display unique email ids
            System.out.println("Unique Email IDs:");

            for (String email : map.keySet()) {
                System.out.println(email);
            }

        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }
}