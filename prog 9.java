9. Nested Packages Example

package vehicles.luxury;

public class Car {
    public void show() {
        System.out.println("Luxury Car");
    }
}

import vehicles.luxury.Car;

public class TestNested {
    public static void main(String[] args) {
        Car c = new Car();
        c.show();
    }
}
