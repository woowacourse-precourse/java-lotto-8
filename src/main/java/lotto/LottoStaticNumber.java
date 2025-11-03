package lotto;

public enum LottoStaticNumber {
    LOTTO_SIZE(6),
    ADD_WINNING(1),
    ZERO(0),
    PRICE_PER_TICKET(1000),
    MAXIMUM_PRICE(Integer.MAX_VALUE),
    MINIMUM_NUMBER(1),
    MAXIMUM_NUMBER(45),
    PERCENTAGE(100),
    ROUND_SCALE(2);

    private final int number;

    LottoStaticNumber(int number) {
        this.number = number;
    }

    public int value(){
        return number;
    }
}
