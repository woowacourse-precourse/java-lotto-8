package lotto.Enum;

public enum LOTTO_WIN {
    THREE_NUMS(5000),
    FOUR_NUMS(50000),
    FIVE_NUMS(1500000),
    FIVE_NUMS_BONUS(30000000),
    SIX_NUMS(2000000000);


    private final int value;

    LOTTO_WIN(int value){
        this.value = value;
    }

    public int getValue(){
        return value;
    }
}
