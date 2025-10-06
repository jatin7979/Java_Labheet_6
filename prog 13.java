13. Nested Try-Catch

public class NestedTryCatchDemo {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;

            try {
                int result = a / b; // Inner try: ArithmeticException
                System.out.println("Result: " + result);
            } catch (ArithmeticException e) {
                System.out.println("Inner catch: Division by zero");
            }

            int[] arr = new int[2];
            System.out.println(arr[5]); // Outer try: ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: Array index error");
        }

        System.out.println("Program continues...");
    }
}
