package ug.scoops;
import java.math.BigDecimal;
public class Cone extends Serving {
    public Cone() {
        super("Cone");
    }
    @Override
    public BigDecimal price() {
        return new BigDecimal("3000");
    }
}