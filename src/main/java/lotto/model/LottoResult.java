package lotto.model;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * 로또 게임의 당첨 통계 및 수익률 결과를 저장하고 관리하는 클래스입니다.
 * <p>
 * 이 클래스는 생성 시점에 당첨 순위 목록과 구입 금액을 받아, 각 순위별 당첨 개수, 총 당첨금, 그리고 최종 수익률을 계산하여 저장합니다.
 */
public class LottoResult {

    private final Map<LottoRank, Integer> rankCounts;
    private final long totalPrize;
    private final double profitRate;

    /**
     * 당첨 순위 목록과 구입 금액을 기반으로 {@code LottoResult} 객체를 생성합니다.
     * <p>
     * 생성자는 각 순위별 당첨 횟수를 계산하고, 이를 이용해 총 당첨금과 수익률을 결정합니다.
     *
     * @param ranks  구매한 로또들의 당첨 순위 목록.
     * @param amount 사용자가 지불한 구입 금액({@link Amount} 객체).
     */
    public LottoResult(List<LottoRank> ranks, Amount amount) {
        this.rankCounts = calculateRankCounts(ranks);

        this.totalPrize = calculateTotalPrize(rankCounts);

        this.profitRate = calculateProfitRate(amount.getAmount());
    }

    /**
     * 당첨 순위 목록을 인자로 받아 각 순위별 당첨 횟수를 계산하여 반환합니다.
     * <p>
     * 꽝은 결과에 포함하지 않습니다.
     *
     * @param ranks 당첨 순위 목록.
     * @return 각 {@link LottoRank}와 그 횟수를 담은 Enum맵.
     */
    private Map<LottoRank, Integer> calculateRankCounts(List<LottoRank> ranks) {
        Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            if (rank != LottoRank.LOSE) {
                counts.put(rank, 0);
            }
        }

        for (LottoRank rank : ranks) {
            counts.computeIfPresent(rank, (key, count) -> count + 1);
        }
        return counts;
    }

    /**
     * 각 순위별 당첨 횟수를 기반으로 총 당첨금을 계산하여 반환합니다.
     *
     * @param rankCounts 각 순위별 당첨 횟수가 담긴 맵.
     * @return 계산된 총 상금 금액.
     */
    private long calculateTotalPrize(Map<LottoRank, Integer> rankCounts) {
        return rankCounts.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
    }

    /**
     * 구입 금액 대비 총 당첨금의 수익률을 계산하여 반환합니다.
     * <p>
     * 수익률은 '총 당첨금 / 구입 금액' 입니다.
     *
     * @param purchaseAmount 사용자가 지불한 총 구입 금액.
     * @return 계산된 수익률.
     */
    private double calculateProfitRate(int purchaseAmount) {
        return (double) totalPrize / purchaseAmount;
    }

    public Map<LottoRank, Integer> getRankCounts() {
        return rankCounts;
    }

    public long getTotalPrize() {
        return totalPrize;
    }

    public double getProfitRate() {
        return profitRate;
    }
}