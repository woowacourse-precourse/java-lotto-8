package lotto.enums;

public enum WinningRecordStandard {
    THREE(3, 5_000),
    FOUR(4, 50_000),
    FIVE(5, 1_500_000),
    FIVE_WITH_BONUS(5, 30_000_000),
    SIX(6, 2_000_000_000);

    private final long matchNum;
    private final long prize;

    WinningRecordStandard(int matchNum, long prize) {
        this.matchNum = matchNum;
        this.prize = prize;
    }

    public long getMatchNum() {
        return matchNum;
    }

    public long getPrize() {
        return prize;
    }
}
