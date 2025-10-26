package OOPS;

class Vehicle {
    int mileage;
    int speed;
    int fuelType;

    public void setVehicleDetails(int mileage, int speed, int fuelType) {
        this.mileage = mileage;
        this.speed = speed;
        this.fuelType = fuelType;
    }

    public void showVehicleDetails() {
        System.out.println( mileage );
        System.out.println( speed);
        System.out.println (fuelType == 1 ? "Petrol" : "Diesel");
    }
}

class Car extends Vehicle {
    String name;
    String color;
    int seating;

    public void setCarDetails(String name, String color, int seating) {
        this.name = name;
        this.color = color;
        this.seating = seating;
    }

    public void showCarDetails() {
        System.out.println( name);
        System.out.println(color);
        System.out.println( seating);
    }
}

class Audi extends Car {
    void display() {
        System.out.println("I am driving an Audi Car");
    }
}

public class MaltiLevelInheritanc {
    public static void main(String[] args) {
        Audi a = new Audi();
        a.setVehicleDetails(15, 220, 1);
        a.setCarDetails("Audi A6", "Black", 5);
        a.display();
        a.showVehicleDetails();
        a.showCarDetails();
    }
}
