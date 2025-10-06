14. Manually Throwing an Exception

public class ThrowDemo {
    static void checkNumber(int num) {
        if (num < 0) {
            throw new IllegalArgumentException("Number cannot be negative!");
        } else {
            System.out.println("Number is valid: " + num);
        }
    }

    public static void main(String[] args) {
        try {
            checkNumber(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
    }
}
