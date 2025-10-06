2. Access vehicles package from another package test

package test;

import vehicles.Car; // import Car class from vehicles package

public class TestVehicles {
    public static void main(String[] args) {
        Car c = new Car("Toyota", 150, 20, "XYZ123");
        c.display();
        // c.speed; // protected → not accessible here since not subclass
        // c.mileage; // default → not accessible outside package
    }
}
