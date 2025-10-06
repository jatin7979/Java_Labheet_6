16. Finally Block Example

public class FinallyDemo {
    public static void main(String[] args) {
        try {
            int a = 10, b = 0;
            int result = a / b; // Exception occurs
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Catch: Division by zero");
        } finally {
            System.out.println("Finally block executes always");
        }

        System.out.println("Program continues...");
    }
}
