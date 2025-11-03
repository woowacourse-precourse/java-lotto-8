package lotto.domain;

import java.util.Arrays;
import java.util.function.BiPredicate;

public enum LottoRank {
    // 1등: 6개 일치
    FIRST(6, 2_000_000_000L, (match, bonus) -> match == 6),

    // 2등: 5개 + 보너스 일치
    SECOND(5, 30_000_000L, (match, bonus) -> match == 5 && bonus),

    // 3등: 5개 일치 (보너스 미일치)
    THIRD(5, 1_500_000L, (match, bonus) -> match == 5 && !bonus),

    // 4등: 4개 일치
    FOURTH(4, 50_000L, (match, bonus) -> match == 4),

    // 5등: 3개 일치
    FIFTH(3, 5_000L, (match, bonus) -> match == 3),

    // 꽝: 3개 미만
    MISS(0, 0L, (match, bonus) -> match < 3);

    private final int matchCount;
    private final long prizeMoney;

    private final BiPredicate<Integer, Boolean> condition;

    LottoRank(int matchCount, long prizeMoney, BiPredicate<Integer, Boolean> condition) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
        this.condition = condition;
    }


    public static LottoRank valueOf(int matchCount, boolean hasBonus) {
        return Arrays.stream(values())
                .filter(rank -> rank.condition.test(matchCount, hasBonus))
                .findFirst()
                .orElse(MISS);
    }

    public int getMatchCount() {
        return matchCount;
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }
}