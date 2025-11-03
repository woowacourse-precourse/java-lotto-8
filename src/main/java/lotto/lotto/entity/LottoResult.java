package lotto.lotto.entity;

public enum LottoResult {

    FIRST(6, 2_000_000_000),
    SECOND(5, 30_000_000),
    THIRD(5, 1_500_000),
    FOURTH(4, 50_000),
    FIFTH(3, 5_000),
    LOSE(0, 0);

    private final int correctCount;
    private final int prize;

    LottoResult(int correctCount, int prize) {
        this.correctCount = correctCount;
        this.prize = prize;
    }

    public int getCorrectCount() {
        return correctCount;
    }

    public String getDescription(int correctCount) {
        if (this == LOSE) {
            return "";
        }

        String prizeFormat = String.format(" (%,d원)", this.prize);
        String countFormat = String.format("%d개 일치", correctCount);

        if (this == SECOND) {
            return countFormat + ", 보너스 볼 일치" + prizeFormat;
        }

        return countFormat + prizeFormat;
    }

}