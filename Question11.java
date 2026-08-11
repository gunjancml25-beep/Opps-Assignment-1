//. A login system stores a user's password as a private variable and provides a public method checkPassword() that returns true/false without ever exposing the actual password value. Write a Java program to implement this using encapsulation. 
class Login {

    private String password;

    Login(String password) {
        this.password = password;
    }

    public boolean checkPassword(String input) {

        if (password.equals(input)) {
            return true;
        } else {
            return false;
        }
    }
}

class Main {
    public static void main(String[] args) {

        Login l = new Login("abc123");

        System.out.println(l.checkPassword("abc123"));
        System.out.println(l.checkPassword("hello"));
    }
}