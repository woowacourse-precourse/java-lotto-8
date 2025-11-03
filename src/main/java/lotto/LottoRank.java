package lotto;

public enum LottoRank {
    NONE(0, 0),
    FIRST(6, 2_000_000_000),
    SECOND(5, 30_000_000),
    THIRD(5, 1_500_000),
    FOURTH(4, 50_000),
    FIFTH(3,5_000);

    private final int matchCount;
    private final long prize;

    LottoRank(int matchCount, long prize){
        this.matchCount = matchCount;
        this.prize = prize;
    }

    public int getMatchCount() {
        return matchCount;
    }
    public long getPrize() {
        return prize;
    }
}
