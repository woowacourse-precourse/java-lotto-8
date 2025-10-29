package lotto;

public enum LottoConfig {
    DEFAULT(1000, 1, 45);

    private final int price;
    private final int rangeStart;
    private final int rangeEnd;

    LottoConfig(int price, int rangeStart, int rangeEnd) {
        this.price = price;
        this.rangeStart = rangeStart;
        this.rangeEnd = rangeEnd;
    }

    public int getPrice() {
        return price;
    }
    public int getRangeStart() {
        return rangeStart;
    }
    public int getRangeEnd() {
        return rangeEnd;
    }
}
