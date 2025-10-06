18. Rethrowing a Caught Exception

public class RethrowDemo {

    static void process() throws Exception {
        try {
            int a = 10, b = 0;
            int c = a / b;
            System.out.println(c);
        } catch (ArithmeticException e) {
            System.out.println("Logging: Division by zero");
            throw e; // rethrowing exception
        }
    }

    public static void main(String[] args) {
        try {
            process();
        } catch (ArithmeticException e) {
            System.out.println("Caught in main: " + e);
        }
    }
}
