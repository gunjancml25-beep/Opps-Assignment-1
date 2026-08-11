//An ATM machine needs to display whether a customer entered a valid 4-digit PIN. Write a Java program using loops and conditional constructs to validate the PIN (must be exactly 4 digits, numeric only). 
import java.util.Scanner;

class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        if (pin.length() == 4 && pin.matches("[0-9]+")) {
            System.out.println("Valid PIN");
        } else {
            System.out.println("Invalid PIN");
        }
    }
}