//A car manufacturing company models a Car class that internally contains an Engine as a static nested class, since the engine specification does not depend on a specific car object. Write a Java program to implement this. 
class Car {

    static class Engine {

        void display() {
            System.out.println("Engine Specification: CC engine");
            System.out.println("Engine Type: Petrol");
            System.out.println("Capacity: 1500 cc");
        }
    }
}

class Main {
    public static void main(String[] args) {

        Car.Engine e = new Car.Engine();

        e.display();
    }
}