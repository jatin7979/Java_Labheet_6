19. Catching Superclass & Subclass Exceptions

import java.io.*;

public class SuperclassCatchDemo {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("nonexistent.txt"); // IOException
            int[] arr = new int[3];
            System.out.println(arr[5]); // ArrayIndexOutOfBoundsException
        } 
        catch (IOException e) { // subclass exception first
            System.out.println("Caught IOException: " + e.getMessage());
        } 
        catch (Exception e) { // superclass Exception last
            System.out.println("Caught Exception: " + e);
        }
    }
}
