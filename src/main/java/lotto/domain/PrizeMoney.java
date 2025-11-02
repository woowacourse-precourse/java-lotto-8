package lotto.domain;

import java.text.DecimalFormat;
import java.util.Objects;

public class PrizeMoney {
    private static final DecimalFormat MONEY_FORMAT = new DecimalFormat("#,###");

    private final long amount;

    public PrizeMoney(long amount) {
        this.amount = amount;
    }

    public PrizeMoney add(PrizeMoney other) {
        return new PrizeMoney(this.amount + other.amount);
    }

    public PrizeMoney multiply(int count) {
        return new PrizeMoney(this.amount * count);
    }

    public String toFormattedString() {
        return MONEY_FORMAT.format(amount);
    }

    long getAmountForCalculation() {
        return amount;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof PrizeMoney comparedPrizeMoney)) return false;
        return this.amount == comparedPrizeMoney.amount;
    }



    @Override
    public int hashCode() {
        return Objects.hash(amount);
    }

}