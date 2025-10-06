4. Protected member access across packages via inheritance

package vehicles;

public class Vehicle {
    protected int speed = 100;

    protected void showSpeed() {
        System.out.println("Vehicle speed: " + speed);
    }
}
package test;

import vehicles.Vehicle;

class Car extends Vehicle {  // subclass in another package
    void display() {
        System.out.println("Accessing protected speed: " + speed);
        showSpeed();
    }

    public static void main(String[] args) {
        Car c = new Car();
        c.display();
    }
}
