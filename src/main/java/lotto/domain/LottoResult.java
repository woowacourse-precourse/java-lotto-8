package lotto.domain;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public enum LottoResult {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    MISS(0, false, 0);

    private final int matchCount;
    private final boolean matchBonus;
    private final int prize;

    LottoResult(int matchCount, boolean matchBonus, int prize) {
        this.matchCount = matchCount;
        this.matchBonus = matchBonus;
        this.prize = prize;
    }

    public int getPrize() {
        return prize;
    }

    public static LottoResult findRank(int matchCount, boolean matchBonus) {
        if (matchCount < 3) {
            return MISS;
        }

        if (matchCount == 5) {
            if (matchBonus) return SECOND;
            return THIRD;
        }

        return Arrays.stream(LottoResult.values())
                .filter(rank -> rank.matchCount == matchCount && rank.matchBonus == matchBonus)
                .findFirst()
                .orElse(MISS);
    }

    public static List<LottoResult> getWinningRanks() {
        return Arrays.stream(LottoResult.values())
                .filter(rank -> rank.prize > 0)
                .sorted(Comparator.comparingInt(LottoResult::getPrize))
                .collect(Collectors.toList());
    }

    public int getMatchCount() {
        return matchCount;
    }
}
