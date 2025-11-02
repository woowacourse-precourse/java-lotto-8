package lotto.domain;

import java.util.Arrays;
import lotto.view.OutputMessage;

public enum LottoRank {
    FIRST(6, false, 2_000_000_000L),
    SECOND(5, true, 30_000_000L),
    THIRD(5, false, 1_500_000L),
    FOURTH(4, false, 50_000L),
    FIFTH(3, false, 5_000L),
    NONE(0, false, 0L);

    private final MatchCount matchCount;
    private final boolean bonusMatch;
    private final PrizeMoney prizeMoney;

    LottoRank(int matchCount, boolean bonusMatch, long prize) {
        this.matchCount = new MatchCount(matchCount);
        this.bonusMatch = bonusMatch;
        this.prizeMoney = new PrizeMoney(prize);
    }

    public static LottoRank determineRank(MatchCount matchCount, boolean bonusMatch) {
        return Arrays.stream(values())
                .filter(rank -> rank.matchesCondition(matchCount, bonusMatch))
                .findFirst()
                .orElse(NONE);
    }

    public static LottoRank of(int matchCount, boolean bonusMatch) {
        return determineRank(new MatchCount(matchCount), bonusMatch);
    }

    private boolean matchesCondition(MatchCount matchCount, boolean bonusMatch) {
        return this.matchCount.isSameAs(matchCount)
                && this.bonusMatch == bonusMatch;
    }

    public boolean isWinning() {
        return this != NONE;
    }

    public PrizeMoney calculatePrize(int count) {
        return prizeMoney.multiply(count);
    }

    public PrizeMoney getPrizeMoney() {
        return prizeMoney;
    }

    public String getFormattedPrizeMoney() {
        return prizeMoney.toFormattedString();
    }

        public int getMatchCountForDisplay() {
            return matchCount.getCountForDisplay();
        }

}
