12. Multiple Catch Blocks

public class MultipleCatchDemo {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        String str = null;

        try {
            System.out.println(arr[5]); // ArrayIndexOutOfBoundsException
            System.out.println(str.length()); // NullPointerException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of bounds!");
        } catch (NullPointerException e) {
            System.out.println("String is null!");
        }
        System.out.println("Program continues...");
    }
}
