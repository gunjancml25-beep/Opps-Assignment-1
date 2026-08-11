//A ride-sharing app assigns the same driver object to two different trip bookings. Write a Java program to demonstrate that changing the driver's status (available/busy) through one booking reference reflects in the other.
class Driver {
    String name;
    String status;

    Driver(String name, String status) {
        this.name = name;
        this.status = status;
    }
}

class Booking {
    Driver driver;

    Booking(Driver driver) {
        this.driver = driver;
    }

    void display() {
        System.out.println("Driver: " + driver.name);
        System.out.println("Status: " + driver.status);
    }
}

class RideSharing {
    public static void main(String[] args) {

        Driver d = new Driver("Rahul", "Available");

        Booking b1 = new Booking(d);
        Booking b2 = new Booking(d);

        System.out.println("Before changing status:");
        b1.display();
        b2.display();

        d.status = "Busy";

        System.out.println("\nAfter changing status:");
        b1.display();
        b2.display();
    }
}