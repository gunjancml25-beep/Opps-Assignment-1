/*A banking application needs to transfer money between two Account objects by passing one account object as a parameter 
to a method in another account object. Write a Java program to implement this transfer, checking for sufficient balance. */


class Account {
    int balance;

    Account(int balance) {
        this.balance = balance;
    }

    void transfer(Account receiver, int amount) {
        if (balance >= amount) {
            balance = balance - amount;
            receiver.balance = receiver.balance + amount;

            System.out.println("Money transferred successfully");
        } else {
            System.out.println("Insufficient balance");
        }
    }

    void display() {
        System.out.println("Balance = Rs. " + balance);
    }
}

class Bank {
    public static void main(String[] args) {

        Account a1 = new Account(5000);
        Account a2 = new Account(2000);

        System.out.println("Before Transfer:");
        a1.display();
        a2.display();

        a1.transfer(a2, 1000);

        System.out.println("\nAfter Transfer:");
        a1.display();
        a2.display();
    }
}