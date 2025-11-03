package lotto.constants;

public enum LottoRank {
    FIRST(6, false,2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000);

    private final int matchCount;
    private final boolean bonus;
    private final int prizeAmount;

    LottoRank(int matchCount, boolean bonus, int prizeAmount) {
        this.matchCount = matchCount;
        this.bonus = bonus;
        this.prizeAmount = prizeAmount;
    }

    public int prizeAmount() {
        return prizeAmount;
    }

    public static LottoRank findRank(int matchCount, boolean bonus) {
        for (LottoRank lottoRank : values()) {
            if (isMatchRank(lottoRank, matchCount, bonus)) {
                return lottoRank;
            }
        }
        return null;
    }

    private static boolean isMatchRank(LottoRank lottoRank, int matchCount, boolean bonus) {
        if (lottoRank.bonus) {
            return bonus && lottoRank.matchCount == matchCount;
        }
        return lottoRank.matchCount == matchCount;
    }

    @Override
    public String toString() {
        if (bonus) {
            return String.format("%d개 일치, 보너스 볼 일치 (%,d원)", matchCount, prizeAmount);
        }
        return String.format("%d개 일치 (%,d원)", matchCount, prizeAmount);
    }
}
