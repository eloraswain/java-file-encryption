package level2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileEncryptionDecryption {

    private static final int KEY = 4;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Encrypt the file");
        System.out.println("2. Decrypt the file");
        System.out.println("Choose an option:");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter input file name or path:");
        String filePath = sc.nextLine();

        System.out.println("Enter output file name or path:");
        String outputPath = sc.nextLine();


        try {
            if (choice == 1) {
                processFile(filePath, outputPath, true);
                System.out.println("File encrypted successfully");
            } else if (choice == 2) {
                processFile(filePath, outputPath, false);
                System.out.println("File decrypted successfully");
            } else {
                System.out.println("Invalid choice!");
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }

    private static void processFile(String inputFile, String outputFile, boolean encrypt)
            throws IOException {

        BufferedReader reader = new BufferedReader(new FileReader(inputFile));
        BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));

        int ch;
        while ((ch = reader.read()) != -1) {
            char processedChar;

            if (encrypt) {
                processedChar = (char) (ch + KEY);
            } else {
                processedChar = (char) (ch - KEY);
            }

            writer.write(processedChar);
        }

        reader.close();
        writer.close();
    }
}
