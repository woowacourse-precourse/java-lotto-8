package lotto.domain;

public class PurchaseAmount {
    public static final int PRICE_PER_TICKET = 1000;
    private final int value;

    private PurchaseAmount(int value) {
        if (value % PRICE_PER_TICKET != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
        this.value = value;
    }

    public static PurchaseAmount of(int value) {
        return new PurchaseAmount(value);
    }

    public int value() { return value; }
    public int ticketCount() { return value / PRICE_PER_TICKET; }
}
