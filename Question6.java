// An e-commerce cart system calculates the total bill using a method calculateTotal() that should work whether the customer buys a single item, multiple items of the same type, or applies a discount. Write a Java program demonstrating method overloading for this scenario.
class Cart {

    void calculateTotal(double price) {
        System.out.println("Total = Rs. " + price);
    }

    void calculateTotal(double price, int quantity) {
        double total = price * quantity;
        System.out.println("Total = Rs. " + total);
    }

    void calculateTotal(double price, int quantity, double discount) {
        double total = price * quantity;
        double finalAmount = total - (total * discount / 100);

        System.out.println("Total after discount = Rs. " + finalAmount);
    }
}

class Ecommerce {
    public static void main(String[] args) {

        Cart c = new Cart();

        c.calculateTotal(500);
        c.calculateTotal(500, 3);
        c.calculateTotal(500, 3, 10);
    }
} 