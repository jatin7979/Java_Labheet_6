7. Demonstrate Static Imports

import static java.lang.Math.*; // static import all Math methods

public class StaticImportDemo {
    public static void main(String[] args) {
        double a = 9;
        System.out.println("Square root: " + sqrt(a));   // no Math.sqrt prefix
        System.out.println("Power: " + pow(a, 2));       // no Math.pow prefix
        System.out.println("Absolute: " + abs(-10));
    }
}
