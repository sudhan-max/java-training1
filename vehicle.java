class Vehicle {
    void start() {
        System.out.println("Starting...");
    }
}


class Car extends Vehicle {
    void drive() {
        System.out.println("Driving...");
    }
}

class Boat extends Vehicle {
    void sail() {
        System.out.println("Sailing...");
    }
}
class Main {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
        c.drive();
        Boat b = new Boat();
        b.start();
        b.sail();
    }
}

