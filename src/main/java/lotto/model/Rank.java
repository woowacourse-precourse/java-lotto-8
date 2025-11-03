package lotto.model;

import java.util.function.BiFunction;

public enum Rank {
    FIRST(6, false, 2_000_000_000, (count, bonus) -> count == 6),
    SECOND(5, true, 30_000_000, (count, bonus) -> count == 5 && bonus),
    THIRD(5, false, 1_500_000, (count, bonus) -> count == 5),
    FOURTH(4, false, 50_000, (count, bonus) -> count == 4),
    FIFTH(3, false, 5_000, (count, bonus) -> count == 3),
    NONE(0, false, 0, (count, bonus) -> count <= 2);

    private final int matchingCount;
    private final boolean isMatchingBonusNumber;
    private final long prizeMoney;
    private final BiFunction<Integer, Boolean, Boolean> matchCondition;

    Rank(int matchingCount, boolean isMatchingBonusNumber, long prizeMoney, BiFunction<Integer, Boolean, Boolean> matchCondition) {
        this.matchingCount = matchingCount;
        this.isMatchingBonusNumber = isMatchingBonusNumber;
        this.prizeMoney = prizeMoney;
        this.matchCondition = matchCondition;
    }

    public boolean matches(final int matchingCount, final boolean bonusNumber) {
        return matchCondition.apply(matchingCount, bonusNumber);
    }

    public double getPrizeMoney() {
        return prizeMoney;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%d개 일치", matchingCount));
        if (isMatchingBonusNumber) {
            sb.append(", 보너스 볼 일치");
        }
        sb.append(String.format(" (%,d원)", prizeMoney));
        return sb.toString();
    }
}
