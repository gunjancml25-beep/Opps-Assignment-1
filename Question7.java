//A payroll system needs a method to calculate bonus for an individual employee (instance-specific) and another method to calculate the company-wide tax slab (same for all employees). Write a Java program for a class Employee demonstrating instance and static methods for this. 
class Employee {

    String name;
    double salary;

    static double taxRate = 10;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Instance method
    void calculateBonus() {
        double bonus = salary * 0.10;
        System.out.println(name + "'s Bonus = Rs. " + bonus);
    }

    // Static method
    static void calculateTax(double salary) {
        double tax = salary * taxRate / 100;
        System.out.println("Tax = Rs. " + tax);
    }
}

class Payroll {
    public static void main(String[] args) {

        Employee e1 = new Employee("Amit", 30000);
        Employee e2 = new Employee("Riya", 40000);

        e1.calculateBonus();
        e2.calculateBonus();

        Employee.calculateTax(30000);
        Employee.calculateTax(40000);
    }
}