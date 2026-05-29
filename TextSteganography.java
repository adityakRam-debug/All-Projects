import java.io.*;
import java.util.*;

public class TextSteganography {

    static String file = "cover.txt";
    static String encoded = "encoded.txt";

    // Encode message
    static void encode(String secret) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            BufferedWriter bw = new BufferedWriter(new FileWriter(encoded));

            String line;

            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
            }

            bw.write("###" + secret); // hidden message
            br.close();
            bw.close();

            System.out.println("\nMessage Hidden Successfully!");
        } catch (Exception e) {
            System.out.println("Encoding Error");
        }
    }

    // Decode message
    static void decode() {
        try {
            BufferedReader br =
                    new BufferedReader(new FileReader(encoded));

            String line, secret = "";

            while ((line = br.readLine()) != null) {
                if (line.startsWith("###"))
                    secret = line.substring(3);
            }

            br.close();

            System.out.println("\nHidden Message: " + secret);

        } catch (Exception e) {
            System.out.println("Decoding Error");
        }
    }

    // Display visible content
    static void showCover() {
        try {
            BufferedReader br =
                    new BufferedReader(new FileReader(encoded));

            String line;

            System.out.println("\nVisible File Content:");

            while ((line = br.readLine()) != null) {
                if (!line.startsWith("###"))
                    System.out.println(line);
            }

            br.close();

        } catch (Exception e) {
            System.out.println("File Error");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            BufferedWriter bw =
                    new BufferedWriter(new FileWriter(file));

            bw.write("This is a sample cover text file.");
            bw.newLine();
            bw.write("Visible content remains unchanged.");
            bw.close();

        } catch (Exception e) {}

        System.out.print("Enter Secret Message: ");
        String secret = sc.nextLine();

        encode(secret);

        showCover();

        decode();

        sc.close();
    }
}