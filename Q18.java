
// Q18
class Vehicle {
    String brand;
    public Vehicle(String brand) {
        this.brand = brand;
    }
    void move() {
        System.out.println(brand + " is moving.");
    }
}
class Car extends Vehicle {
    String fuelType;
    public Car(String brand, String fuelType) {
        super(brand);
        this.fuelType = fuelType;
    }
    void fuelType() {
        System.out.println(brand + " uses " + fuelType + ".");
    }
}
public class Q18 {
    public static void main(String[] args) {
        Vehicle genericVehicle = new Vehicle("Generic Vehicle");
        genericVehicle.move();
        Car tesla = new Car("Tesla", "Electric");
        tesla.move(); 
        tesla.fuelType(); 
    }
}

