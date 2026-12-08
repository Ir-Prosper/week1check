package ug.scoops;

public record Customer(String name, String phone) {
    public Customer {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Customer name must not be blank");
        }
    }
}