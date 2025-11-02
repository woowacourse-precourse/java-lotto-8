package lotto.service.resultcalculator;

public enum LottoRank {
    FIRST(6, 2_000_000_000, false),    // 6개 일치
    SECOND(5, 30_000_000, true),       // 5개 일치 + 보너스 볼
    THIRD(5, 1_500_000, false),       // 5개 일치
    FOURTH(4, 50_000, false),         // 4개 일치
    FIFTH(3, 5_000, false),           // 3개 일치
    MISS(0, 0, false);               // 낙첨 (3개 미만)

    private final int matchCount;
    private final int prize;
    private final boolean matchBonus;

    LottoRank(int matchCount, int prize, boolean matchBonus) {
        this.matchCount = matchCount;
        this.prize = prize;
        this.matchBonus = matchBonus;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public int getPrize() {
        return prize;
    }

    public boolean isMatchBonus() {
        return matchBonus;
    }

    public static LottoRank findByMatches(int matchCount, boolean matchBonus) {
        if (matchCount == 6) {
            return FIRST;
        }

        if (matchCount == 5) {
            return findRankWhenMatchCountFive(matchBonus);
        }

        if (matchCount == 4) {
            return FOURTH;
        }

        if (matchCount == 3) {
            return FIFTH;
        }

        return MISS;
    }

    private static LottoRank findRankWhenMatchCountFive(boolean matchBonus) {
        if (matchBonus) {
            return SECOND;
        }

        return THIRD;
    }
}
