package lotto.domain;

public enum Prize {
    FIRST(6, 2_000_000_000, false),
    SECOND(5, 30_000_000, true),
    THIRD(5, 1_500_000, false),
    FOURTH(4, 50_000, false),
    FIFTH(3, 5_000, false),
    MISS(0, 0, false);

    private final int matchCount;
    private final int prizeMoney;
    private final boolean bonusRequired;

    Prize(int matchCount, int prizeMoney, boolean bonusRequired) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
        this.bonusRequired = bonusRequired;
    }

    public int getPrizeMoney() {
        return prizeMoney;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public static Prize valueOf(int matchCount, boolean hasBonus) {
        if (matchCount == 6) {
            return FIRST;
        }
        if (matchCount == 5 && hasBonus) {
            return SECOND;
        }
        if (matchCount == 5) {
            return THIRD;
        }
        if (matchCount == 4) {
            return FOURTH;
        }
        if (matchCount == 3) {
            return FIFTH;
        }
        return MISS;
    }

    public String getDescription() {
        if (this == MISS) {
            return null;
        }
        if (this == SECOND) {
            return String.format("5개 일치, 보너스 볼 일치 (%,d원)", prizeMoney);
        }
        return String.format("%d개 일치 (%,d원)", matchCount, prizeMoney);
    }
}
