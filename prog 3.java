3. Demonstrate package-private (default) access

package vehicles;

class DefaultDemo1 {
    int value = 100; // package-private

    void showValue() {
        System.out.println("Value = " + value);
    }
}


package vehicles;

class DefaultDemo2 {
    public static void main(String[] args) {
        DefaultDemo1 obj = new DefaultDemo1();
        System.out.println("Accessing package-private value: " + obj.value);
        obj.showValue();
    }
}
