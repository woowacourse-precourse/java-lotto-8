package lotto.model;

import lotto.constant.Constant;

import java.util.Arrays;

public enum LottoRank {
    FIFTH(3, false, 5_000),
    FOURTH(4, false, 50_000),
    THIRD(5, false, 1_500_000),
    SECOND(5, true, 30_000_000),
    FIRST(6, false, 2_000_000_000),
    NONE(0, false, 0);

    private final int matchCount;
    private final boolean matchBonus;
    private final int prize;

    LottoRank(int matchCount, boolean matchBonus, int prize) {
        this.matchCount = matchCount;
        this.matchBonus = matchBonus;
        this.prize = prize;
    }

    public static LottoRank getRank(int matchCount, boolean matchBonus) {
        if (matchCount == SECOND.getMatchCount() && matchBonus) {
            return SECOND;
        }

        return Arrays.stream(values())
                     .filter(rank -> rank.getMatchCount() == matchCount)
                     .findFirst()
                     .orElse(NONE);
    }

    public int getMatchCount() {
        return matchCount;
    }

    public int getPrize() {
        return prize;
    }

    public String getMessage() {
        String prizeFormatted = String.format(Constant.RANK_PRIZE_FORMAT, prize);

        if (matchBonus) {
            return String.format(Constant.RANK_SECOND_MESSAGE, matchCount, prizeFormatted);
        }
        return String.format(Constant.RANK_ORIGINAL_MESSAGE, matchCount, prizeFormatted);
    }

}


