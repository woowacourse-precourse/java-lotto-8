package lotto.domain;

import java.util.Arrays;

public enum LottoReward {
    NONE(0, 0),
    FIFTH(3, 5_000),
    FOURTH(4, 50_000),
    THIRD(5, 1_500_000),
    SECOND(5, 30_000_000),
    FIRST(6, 2_000_000_000);

    private final int matchCount;
    private final int prizeMoney;

    LottoReward(int matchCount, int prizeMoney) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public int getPrizeMoney() {
        return prizeMoney;
    }

    public static LottoReward of(int matchCount, boolean hasBonusNumber) {
        LottoReward lottoReward = findByMatchCount(matchCount);
        if (lottoReward.matchCount == SECOND.getMatchCount() && hasBonusNumber) {
            return SECOND;
        }
        return lottoReward;
    }

    private static LottoReward findByMatchCount(int matchCount) {
        return Arrays.stream(values())
                .filter(reward -> reward.matchCount == matchCount)
                .findFirst()
                .orElse(NONE);
    }
}
