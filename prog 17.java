17. Using throws Keyword

import java.io.*;

public class ThrowsDemo {

    // Method declares that it may throw IOException
    static void readFile(String fileName) throws IOException {
        FileReader fr = new FileReader(fileName);
        System.out.println("File opened successfully.");
        fr.close();
    }

    public static void main(String[] args) {
        try {
            readFile("test.txt"); // caller handles the exception
        } catch (IOException e) {
            System.out.println("Caught IOException: " + e.getMessage());
        }
    }
}
