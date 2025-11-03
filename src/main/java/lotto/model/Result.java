package lotto.model;

import java.util.EnumMap;
import java.util.Map;

public class Result {
    private final Map<Rank, Integer> counts = new EnumMap<>(Rank.class);

    public Result() {
        // 모든 Rank를 0으로 초기화 (NONE 포함)
        for (Rank r : Rank.values()) {
            counts.put(r, 0);
        }
    }

    /** 당첨 결과 1건 추가 */
    public void add(Rank rank) {
        counts.put(rank, counts.get(rank) + 1);
    }

    /** 출력용: 등수별 개수 조회 */
    public int countOf(Rank rank) {
        return counts.get(rank);
    }

    /** 총 상금 */
    public long totalPrize() {
        long total = 0L;
        for (Map.Entry<Rank, Integer> e : counts.entrySet()) {
            total += e.getKey().prize() * e.getValue();
        }
        return total;
    }

    /** 수익률(%) */
    public double roiPercent(long spent) {
        if (spent <= 0) return 0.0;
        return (totalPrize() * 100.0) / spent;
    }
}
