//A company initializes its tax rate only once when the program starts, regardless of how many Employee objects are created. Write a Java program using a static block to set this common tax rate. 
class Employee {
    static double taxRate;

    static {
        taxRate = 10.0;
        System.out.println("Tax rate initialized");
    }

    void display() {
        System.out.println("Tax Rate = " + taxRate + "%");
    }
}

class Company {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        e1.display();
        e2.display();
        e3.display();
    }
}