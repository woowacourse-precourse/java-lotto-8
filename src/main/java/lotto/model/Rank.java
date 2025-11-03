package lotto.model;

import java.util.List;

public enum Rank {
    FIFTH(3, false, 5_000, "3개 일치 (5,000원) - %d개"),
    FOURTH(4, false, 50_000, "4개 일치 (50,000원) - %d개"),
    THIRD(5, false, 1_500_000, "5개 일치 (1,500,000원) - %d개"),
    SECOND(5, true, 30_000_000, "5개 일치, 보너스 볼 일치 (30,000,000원) - %d개"),
    FIRST(6, false, 2_000_000_000, "6개 일치 (2,000,000,000원) - %d개"),
    NONE(0, false, 0, "");

    private static final List<Rank> WINNING_RANKS = List.of(FIFTH, FOURTH, THIRD, SECOND, FIRST);

    private final int matchCount;
    private final boolean matchBonus;
    private final long prize;
    private final String messageFormat;

    Rank(int matchCount, boolean matchBonus, long prize, String messageFormat) {
        this.matchCount = matchCount;
        this.matchBonus = matchBonus;
        this.prize = prize;
        this.messageFormat = messageFormat;
    }

    public static Rank determineRank(int matchCount, boolean bonusMatched) {
        if (matchCount == FIRST.matchCount) {
            return FIRST;
        }
        if (matchCount == SECOND.matchCount && bonusMatched) {
            return SECOND;
        }
        if (matchCount == THIRD.matchCount) {
            return THIRD;
        }
        if (matchCount == FOURTH.matchCount) {
            return FOURTH;
        }
        if (matchCount == FIFTH.matchCount) {
            return FIFTH;
        }
        return NONE;
    }

    public static List<Rank> winningRanks() {
        return WINNING_RANKS;
    }

    public boolean isWinning() {
        return this != NONE;
    }

    public long getPrize() {
        return prize;
    }

    public String getMessageFormat() {
        return messageFormat;
    }
}
