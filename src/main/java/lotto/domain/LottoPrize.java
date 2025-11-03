package lotto.domain;

public enum LottoPrize {

    SIX_MATCH(2_000_000_000, "6개 일치 (2,000,000,000원)"),
    FIVE_BONUS_MATCH(30_000_000, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    FIVE_MATCH(1_500_000, "5개 일치 (1,500,000원)"),
    FOUR_MATCH(50_000, "4개 일치 (50,000원)"),
    THREE_MATCH(5_000, "3개 일치 (5,000원)");

    private final int amount;
    private final String message;

    LottoPrize(int amount, String message) {
        this.amount = amount;
        this.message = message;
    }

    public int getAmount() {
        return amount;
    }

    public String getMessage() {
        return message;
    }
}