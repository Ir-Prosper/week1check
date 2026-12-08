package ug.scoops;
import java.math.BigDecimal;

public abstract class Serving {
    private final String name;
    protected Serving(String name) {
        this.name = name;
    }
    public String name() {
        return name;
    }
    public abstract BigDecimal price();
}