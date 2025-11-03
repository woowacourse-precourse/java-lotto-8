package lotto.enums;

public enum WinningRank {
    FIRST(2_000_000_000, 6, false, "6개 일치"),
    SECOND(30_000_000, 5, true, "5개 일치, 보너스 볼 일치"),
    THIRD(1_500_000, 5, false, "5개 일치"),
    FOURTH(50_000, 4, false, "4개 일치"),
    FIFTH(5_000, 3, false, "3개 일치"),
    NONE(0, 0, false, "");

    private final int prize;
    private final int correctCount;
    private final boolean mustCorrectBonusNumber;
    private final String description;

    WinningRank(int prize, int correctCount, boolean mustCorrectBonusNumber, String description) {
        this.prize = prize;
        this.correctCount = correctCount;
        this.mustCorrectBonusNumber = mustCorrectBonusNumber;
        this.description = description;
    }

    public static WinningRank findBy(int correctCount, boolean correctBonusNumber) {
        return java.util.Arrays.stream(values())
                .filter(match -> match.correctCount == correctCount)
                .filter(match -> !match.mustCorrectBonusNumber || correctBonusNumber)
                .findFirst()
                .orElse(NONE);
    }

    public int getPrize() {
        return prize;
    }

    public String getPrizeFormat() {
        return String.format("%,d원", prize);
    }

    public String getDescription() {
        return description;
    }
}
