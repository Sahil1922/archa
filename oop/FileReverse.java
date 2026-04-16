import java.io.*;

public class FileReverse {

    public static void main(String[] args) {

        // Step 1: Check command line arguments
        if (args.length != 2) {
            System.out.println("Usage: java FileReverse <inputfile> <outputfile>");
            return;
        }

        String inputFile = args[0];
        String outputFile = args[1];

        BufferedReader reader = null;
        BufferedWriter writer = null;

        try {
            // Step 2: Open files
            reader = new BufferedReader(new FileReader(inputFile));
            writer = new BufferedWriter(new FileWriter(outputFile));

            String line;

            // Step 3: Read file line by line
            while ((line = reader.readLine()) != null) {

                // Step 4: Split line into words (String method)
                String[] words = line.split(" ");

                // Step 5: Reverse words
                String reversedLine = "";

                for (int i = words.length - 1; i >= 0; i--) {
                    reversedLine += words[i];

                    if (i != 0) {
                        reversedLine += " ";
                    }
                }

                // Step 6: Write to output file
                writer.write(reversedLine);
                writer.newLine();
            }

            System.out.println("File processed successfully!");

        } catch (IOException e) {
            System.out.println("Error occurred: " + e);
        } finally {
            // Step 7: Close resources
            try {
                if (reader != null)
                    reader.close();
                if (writer != null)
                    writer.close();
            } catch (IOException e) {
                System.out.println("Error closing file: " + e);
            }
        }
    }
}