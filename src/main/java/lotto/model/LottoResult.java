package lotto.model;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * [기능 목록 3-4]
 * 여러 로또 결과 통계 계산 및 수익률 출력
 */
public class LottoResult {

    private final Map<Rank, Integer> resultMap = new EnumMap<>(Rank.class);
    private final int totalSpent;

    public LottoResult(List<Lotto> lottos, WinningLotto winningLotto, int totalSpent) {
        this.totalSpent = totalSpent;
        calculateResults(lottos, winningLotto);
    }

    private void calculateResults(List<Lotto> lottos, WinningLotto winningLotto) {
        for (Rank rank : Rank.values()) {
            resultMap.put(rank, 0);
        }

        for (Lotto lotto : lottos) {
            Rank rank = winningLotto.getRank(lotto);
            resultMap.put(rank, resultMap.get(rank) + 1);
        }
    }

    public Map<Rank, Integer> getResultMap() {
        return resultMap;
    }

    // [기능 3-4] 총 수익률 계산
    public double getProfitRate() {
        long totalPrize = resultMap.entrySet().stream()
                .mapToLong(e -> (long) e.getKey().getPrize() * e.getValue())
                .sum();

        return ((double) totalPrize / totalSpent) * 100;
    }
}
