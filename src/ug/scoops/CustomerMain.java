package ug.scoops;

public class CustomerMain {
    public static void main(String[] args) {
        try {
            Customer bad = new Customer("", "0700000000");
        } catch (IllegalArgumentException e) {
            System.out.println("Could not create customer: " + e.getMessage());
        }
        System.out.println("Program still running");
    }
}
