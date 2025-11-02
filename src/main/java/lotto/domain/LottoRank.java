package lotto.domain;

import java.util.Arrays;

public enum LottoRank {
    // (일치 갯수 , 보너스 필요 여부, 당첨금)
    FRIST(6, false, 2_000_000_000L),
    SECOND(5, true, 30_000_000L),
    THIRD(5, false, 1_500_000L),
    FOURTH(4, false, 50_000L),
    FIFTH(3, false, 5_000L),
    MISS(0, false, 0L);

    private final int matchCount;
    private final boolean needsBonus;
    private final long prizeMoney;

    LottoRank(int matchCount, boolean needsBonus, long prizeMoney) {
        this.matchCount = matchCount;
        this.needsBonus = needsBonus;
        this.prizeMoney = prizeMoney;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }

    public boolean getNeedsBonus() {
        return needsBonus;
    }

    public static LottoRank valueOf(int matchCount, boolean bonusMatch) {
        if (matchCount == SECOND.getMatchCount() && bonusMatch) {
            return SECOND;
        }
        for (LottoRank rank : LottoRank.values()) {
            if (rank.matchCount == matchCount && !rank.needsBonus) {
                return rank;
            }
        }
        return MISS;
    }
}
