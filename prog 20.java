20. Checked vs Unchecked Exceptions

import java.io.*;

public class CheckedUncheckedDemo {

    // Checked Exception (must be declared or handled)
    static void checkedExample() throws IOException {
        throw new IOException("This is a checked exception");
    }

    // Unchecked Exception (RuntimeException, no declaration needed)
    static void uncheckedExample() {
        throw new ArithmeticException("This is an unchecked exception");
    }

    public static void main(String[] args) {
        // Handling checked exception
        try {
            checkedExample();
        } catch (IOException e) {
            System.out.println("Caught checked exception: " + e.getMessage());
        }

        // Handling unchecked exception
        try {
            uncheckedExample();
        } catch (ArithmeticException e) {
            System.out.println("Caught unchecked exception: " + e.getMessage());
        }
    }
}
