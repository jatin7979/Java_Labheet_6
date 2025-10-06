1. Create package vehicles with classes Car and Bike

package vehicles;

public class Car {  // public class accessible outside package
    public String brand;
    protected int speed;
    int mileage;  // default/package-private
    private String secretCode;

    public Car(String brand, int speed, int mileage, String code) {
        this.brand = brand;
        this.speed = speed;
        this.mileage = mileage;
        this.secretCode = code;
    }

    public void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Mileage: " + mileage);
    }

    private void showSecret() {
        System.out.println("Secret Code: " + secretCode);
    }
}
