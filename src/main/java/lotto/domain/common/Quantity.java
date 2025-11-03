package lotto.domain.common;

import java.util.Objects;

public class Quantity {
    private final Long quantity;

    private Quantity(Long quantity) {
        this.quantity = quantity;
    }

    public static Quantity from(long quantity) {
        return new Quantity(quantity);
    }

    public static Quantity zero() {
        return new Quantity(0L);
    }

    public static Quantity one() {
        return new Quantity(1L);
    }

    public Quantity add(Quantity other) {
        return new Quantity(this.quantity + other.quantity);
    }

    public long value() {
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
