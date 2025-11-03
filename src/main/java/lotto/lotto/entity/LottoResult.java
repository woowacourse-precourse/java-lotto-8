package lotto.lotto.entity;

public enum LottoResult {

    FIRST(6, Money.of(2000_000_000L)),
    SECOND(5, Money.of(30_000_000L)),
    THIRD(5, Money.of(1_500_000)),
    FOURTH(4, Money.of(50_000)),
    FIFTH(3, Money.of(5_000)),
    LOSE(0, Money.zero());

    private final int correctCount;
    private final Money prize;

    LottoResult(int correctCount, Money prize) {
        this.correctCount = correctCount;
        this.prize = prize;
    }

    public int getCorrectCount() {
        return correctCount;
    }

    public Money getPrize() {
        return this.prize;
    }

    public String getDescription(int correctCount) {
        if (this == LOSE) {
            return "";
        }

        String prizeFormat = String.format(" (%,d원)", this.prize.longValue());
        String countFormat = String.format("%d개 일치", correctCount);

        if (this == SECOND) {
            return countFormat + ", 보너스 볼 일치" + prizeFormat;
        }

        return countFormat + prizeFormat;
    }

}