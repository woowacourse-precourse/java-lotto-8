package lotto.domain;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.function.BiPredicate;

public enum LottoRank {
    FIFTH_PRIZE(3, false, 5000, (matchCount, hasBonus) -> matchCount == 3),
    FOURTH_PRIZE(4, false, 50000, (matchCount, hasBonus) -> matchCount == 4),
    THIRD_PRIZE(5, false, 1500000, (matchCount, hasBonus) -> matchCount == 5 && !hasBonus),
    SECOND_PRIZE(5, true, 30000000, (matchCount, hasBonus) -> matchCount == 5 && hasBonus),
    FIRST_PRIZE(6, false, 2000000000, (matchCount, hasBonus) -> matchCount == 6),
    NO_PRIZE(0, false, 0, (matchCount, hasBonus) -> false);

    final boolean hasBonusNumber;
    final int matchNumberCount;
    final long prize;
    final BiPredicate<Integer, Boolean> checkRank;

    LottoRank(int matchNumberCount, boolean hasBonusNumber, long prize,
              BiPredicate<Integer, Boolean> checkRank) {
        this.matchNumberCount = matchNumberCount;
        this.hasBonusNumber = hasBonusNumber;
        this.prize = prize;
        this.checkRank = checkRank;
    }

    public static LottoRank matchRank(int matchCount, boolean hasBonus) {
        return Arrays.stream(values())
                .filter(rank -> rank.checkRank.test(matchCount, hasBonus))
                .findFirst()
                .orElse(NO_PRIZE);
    }

    public long getPrize() {
        return prize;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(matchNumberCount).append("개 일치");
        if (matchNumberCount == 5 && hasBonusNumber) {
            builder.append(", 보너스 볼 일치");
        }
        DecimalFormat decimalFormat = new DecimalFormat("###,###");
        String formattedPrize = decimalFormat.format(prize);
        builder.append(" (").append(formattedPrize).append("원) - ");
        return builder.toString();
    }
}
