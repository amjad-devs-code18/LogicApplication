package in.amjad;

import java.io.*;
import java.util.Scanner;

public class FileProcessor {

    public static void main(String[] args) {
        String inputFile = "input.txt";
        String outputFile = "output.txt";

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        // Read input file and process content
        try (Scanner scanner = new Scanner(new File(inputFile))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                lineCount++;

                String[] words = line.trim().split("\\s+"); // Split by whitespace
                wordCount += words.length;

                charCount += line.length();
            }
        } catch (FileNotFoundException e) {
            System.out.println("❌ Input file not found: " + inputFile);
            return;
        }

        // Write processed data to output file
        try (PrintWriter writer = new PrintWriter(outputFile)) {
            writer.println("📄 File Analysis Report:");
            writer.println("Total Lines: " + lineCount);
            writer.println("Total Words: " + wordCount);
            writer.println("Total Characters: " + charCount);
            System.out.println("✅ Output written to: " + outputFile);
        } catch (IOException e) {
            System.out.println("❌ Error writing to output file: " + outputFile);
        }
    }
}
