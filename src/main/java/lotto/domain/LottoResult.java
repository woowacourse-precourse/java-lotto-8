package lotto.domain;

import java.util.Collections;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> rankCounts;

    public LottoResult(Map<Rank, Integer> rankCounts) {
        this.rankCounts = rankCounts;
    }

    /**
     * 등수별 당첨 횟수 맵을 반환합니다.
     *
     * @return (불변) 등수별 당첨 횟수 맵
     */
    public Map<Rank, Integer> getRankCounts() {
        return Collections.unmodifiableMap(rankCounts);
    }

    /**
     * 총 당첨금을 계산합니다.
     *
     * @return 총 당첨금
     */
    public long calculateTotalPrize() {
        return rankCounts.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
    }
}