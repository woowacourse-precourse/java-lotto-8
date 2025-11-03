package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

/**
 * 로또 당첨 통계 및 수익률을 나타낸다
 */
public class LottoWinningStatistics {

    private final Map<Rank, Integer> statistics;

    /**
     * package-private으로 당첨 통계를 사용하는 생성자
     *
     * @param statistics 등수별 당첨 개수 EnumMap
     */
    LottoWinningStatistics(Map<Rank, Integer> statistics) {
        this.statistics = statistics;
    }

    /**
     * 당첨 통계를 반환한다.
     *
     * @return 등수별 당첨 개수 맵
     */
    public Map<Rank, Integer> getStatistics() {
        return new EnumMap<>(statistics);
    }

    /**
     * 수익률을 계산한다.
     *
     * @param purchaseAmount 구입 금액
     * @return 수익률 (백분율)
     */
    public double calculateProfitRate(int purchaseAmount) {
        int totalPrize = calculateTotalPrize();
        return (double) totalPrize / purchaseAmount * 100;
    }

    /**
     * 총 당첨 금액을 계산한다.
     *
     * @return 총 당첨 금액
     */
    private int calculateTotalPrize() {
        return statistics.entrySet().stream()
                         .mapToInt(entry -> entry.getKey().getPrize() * entry.getValue())
                         .sum();
    }
}
