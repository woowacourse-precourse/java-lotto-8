package lotto;

public enum LottoRank {
    FIFTH(3),
    FOURTH(4),
    THIRD(5),
    SECOND(5),
    FIRST(6),
    NONE(0);

    private final int matchCount;

    LottoRank(int matchCount){
        this.matchCount = matchCount;
    }

    public int getMatchCount() {
        return matchCount;
    }

}
