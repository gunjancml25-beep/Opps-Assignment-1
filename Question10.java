// An employee management system across two packages, hr and admin, needs to demonstrate that a public field is accessible everywhere, a protected field is accessible in a subclass in another package, and a private field is accessible only within its own class. Write a Java program demonstrating all three cases. 
package hr;

public class Employee {

    public int publicField = 10;
    protected int protectedField = 20;
    private int privateField = 30;

    public void displayInsideClass() {
        System.out.println("Public = " + publicField);
        System.out.println("Protected = " + protectedField);
        System.out.println("Private = " + privateField);
    }
}