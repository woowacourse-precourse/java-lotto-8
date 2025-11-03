package lotto.domain;

public enum LottoPrize {

    FIRST(2_000_000_000),
    SECOND(30_000_000),
    THIRD(1_500_000),
    FOURTH(50_000),
    FIFTH(5_000),
    NONE(0);

    private final int price;

    LottoPrize( int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public String getFormattedPrice() {
        return String.format("%,d", price);
    }

}
