package lotto.Enum;

public enum LOTTO {
    LOTTO_PRICE(1000),
    LOTTO_AMOUNT(6),
    MIN_LOTTO_NUM(1),
    MAX_LOTTO_NUM(45);

    private final int value;

    LOTTO(int value){
        this.value = value;
    }

    public int getValue(){
        return value;
    }
}
