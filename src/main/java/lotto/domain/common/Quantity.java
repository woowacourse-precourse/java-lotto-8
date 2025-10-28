package lotto.domain.common;

import java.math.BigDecimal;
import java.util.Objects;

public class Quantity {
    private final BigDecimal quantity;

    private Quantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public static Quantity from(BigDecimal quantity) {
        return new Quantity(quantity);
    }
    public static Quantity zero() {
        return new Quantity(BigDecimal.ZERO);
    }

    public BigDecimal value() {
        return quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Quantity quantity1)) return false;
        return Objects.equals(quantity, quantity1.quantity);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(quantity);
    }
}
