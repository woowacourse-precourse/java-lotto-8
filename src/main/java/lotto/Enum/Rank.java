package lotto.Enum;

public enum Rank {
    FIRST(6, false, 2_000_000_000, "6개 일치 (2,000,000,000원) - %d개", 4),
    SECOND(5, true, 30_000_000, "5개 일치, 보너스 볼 일치 (30,000,000원) - %d개", 3),
    THIRD(5, false, 1_500_000, "5개 일치 (1,500,000원) - %d개", 2),
    FOURTH(4, false, 50_000, "4개 일치 (50,000원) - %d개", 1),
    FIFTH(3, false, 5_000, "3개 일치 (5,000원) - %d개", 0),
    NONE(0, false, 0, "", -1);

    private final int matchCount;
    private final boolean requiresBonus;
    private final int prize;
    private final String labelFormat;
    private final int statsIndex;

    Rank(int matchCount, boolean requiresBonus, int prize, String labelFormat, int statsIndex) {
        this.matchCount = matchCount;
        this.requiresBonus = requiresBonus;
        this.prize = prize;
        this.labelFormat = labelFormat;
        this.statsIndex = statsIndex;
    }

    public int getPrize() {
        return prize;
    }

    public String getLabelFormat() {
        return labelFormat;
    }

    public int getStatsIndex() {
        return statsIndex;
    }

    public boolean isWinning() {
        return this != NONE;
    }

    public static Rank of(int match, boolean bonusMatch) {
        if (match == 6) {
            return FIRST;
        }
        if (match == 5) {
            if (bonusMatch) {
                return SECOND;
            }
            return THIRD;
        }
        if (match == 4) {
            return FOURTH;
        }
        if (match == 3) {
            return FIFTH;
        }
        return NONE;
    }
}


