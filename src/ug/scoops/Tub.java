package ug.scoops;

import java.math.BigDecimal;

public class Tub extends Serving {
    public Tub() {
        super("Tub");
    }

    @Override
    public BigDecimal price() {
        return new BigDecimal("7000");
    }
}