package lotto.domain;

import lotto.domain.winning.BonusNumber;

import java.text.DecimalFormat;
import java.util.Arrays;

public enum LottoRank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    NONE(0, false, 0);

    private static final String NUMBER_FORMAT_PATTERN = "###,###";
    private static final String MATCH_COUNT_SUFFIX = "개 일치";
    private static final String BONUS_MATCH_SUFFIX = ", 보너스 볼 일치";
    private static final String RESULT_FORMAT = "%s (%s원)";

    private final int matchCount;
    private final boolean bonusMatch;
    private final int money;

    LottoRank(int matchCount, boolean bonusMatch, int money) {
        this.matchCount = matchCount;
        this.bonusMatch = bonusMatch;
        this.money = money;
    }

    public static LottoRank getRank(int matchCount, boolean bonusMatch) {
        return Arrays.stream(LottoRank.values())
                .filter(rank -> rank.matchCount == matchCount && rank.bonusMatch == bonusMatch)
                .findFirst()
                .orElse(NONE);
    }

    public int getMatchCount() {
        return matchCount;
    }

    public boolean isBonusMatch() {
        return bonusMatch;
    }

    public int getMoney() {
        return money;
    }

    @Override
    public String toString() {
        DecimalFormat prizeFormatter = new DecimalFormat(NUMBER_FORMAT_PATTERN);
        String base = matchCount + MATCH_COUNT_SUFFIX;

        if (bonusMatch) {
            base += BONUS_MATCH_SUFFIX;
        }

        return String.format(RESULT_FORMAT, base, prizeFormatter.format(money));
    }

}
