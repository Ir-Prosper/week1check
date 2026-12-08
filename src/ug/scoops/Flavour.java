package ug.scoops;

import java.math.BigDecimal;

public class Flavour {
    private String name;
    private BigDecimal price;

    public Flavour(String name, BigDecimal price) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public static void main(String[] args) {
        Flavour vanilla = new Flavour("Vanilla", new BigDecimal("2000"));
        System.out.println(vanilla.getName() + " costs " + vanilla.getPrice());
    }
}