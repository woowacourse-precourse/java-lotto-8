package lotto.model;

import java.util.Arrays;

public enum LottoRank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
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

    public String getMessage() {
        final String originalMessage = "%d개 일치 (%s원) - ";
        final String secondMessage = "%d개 일치, 보너스 볼 일치 (%s원) - ";

        String prizeFormatted = String.format("%,d", prize);

        if (matchBonus) {
            return String.format(secondMessage, matchCount, prizeFormatted);
        }
        return String.format(originalMessage, matchCount, prizeFormatted);
    }

}


