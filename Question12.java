//A company wants employee salaries to only be increased (never decreased) through a public method, with the actual salary variable kept private. Write a Java program for a class Employee implementing this validation logic. 
class Employee {

    private double salary;

    Employee(double salary) {
        this.salary = salary;
    }

    public void increaseSalary(double amount) {

        if (amount > 0) {
            salary = salary + amount;
            System.out.println("Salary increased");
        } else {
            System.out.println("Salary cannot be decreased");
        }
    }

    public void displaySalary() {
        System.out.println("Salary = Rs. " + salary);
    }
}

class Main {
    public static void main(String[] args) {

        Employee e = new Employee(30000);

        e.displaySalary();

        e.increaseSalary(5000);
        e.displaySalary();

        e.increaseSalary(-2000);
        e.displaySalary();
    }
}