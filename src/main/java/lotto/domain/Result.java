package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Result {
    private final Map<Rank, Integer> rankCountMap = new EnumMap<>(Rank.class);

    // 생성자 — 등수 리스트를 받아서 등수별 개수 집계
    public Result(List<Rank> ranks) {
        initializeRankCountMap();
        for (Rank rank : ranks) {
            rankCountMap.put(rank, rankCountMap.get(rank) + 1);
        }
    }

    // 등수별 초기값(0) 설정
    private void initializeRankCountMap() {
        for (Rank rank : Rank.values()) {
            rankCountMap.put(rank, 0);
        }
    }

    // 특정 등수의 개수 반환
    public int getCount(Rank rank) {
        return rankCountMap.get(rank);
    }

    // 등수별 전체 Map 반환 (OutputView 등에서 사용)
    public Map<Rank, Integer> getRankCountMap() {
        return rankCountMap;
    }

    // 총 당첨금 계산 (수익률 계산용)
    public long getTotalPrize() {
        long total = 0;
        for (Rank rank : rankCountMap.keySet()) {
            total += (long) rank.getPrize() * rankCountMap.get(rank);
        }
        return total;
    }
}
