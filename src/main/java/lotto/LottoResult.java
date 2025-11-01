package lotto;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LottoResult {

    private final Map<Rank, Integer> results; // 각 등수별 당첨 횟수 저장
    private final long totalInvestedAmount;

    public LottoResult(List<Lotto> purchasedLottos, NumDataLotto numDataLotto, long totalInvestedAmount) {
        this.totalInvestedAmount = totalInvestedAmount;
        this.results = calculateResults(purchasedLottos, numDataLotto);
    }

    /**
     * 모든 구매 로또를 검사하여 등수별 당첨 횟수를 집계.
     */
    private Map<Rank, Integer> calculateResults(List<Lotto> purchasedLottos, NumDataLotto numDataLotto) {
        Map<Rank, Integer> matchCounts = new EnumMap<>(Rank.class);

        // EnumMap 초기화
        Arrays.stream(Rank.values()).forEach(rank -> matchCounts.put(rank, 0));

        // 구매 로또를 순회하며 등수 판별 및 횟수 증가
        for (Lotto lotto : purchasedLottos) {
            Rank rank = numDataLotto.match(lotto);
            if (rank != Rank.NONE) {
                matchCounts.put(rank, matchCounts.get(rank) + 1);
            }
        }
        return matchCounts;
    }

    /**
     * 총 당첨 금액을 계산.
     */
    public long calculateTotalPrize() {
        long totalPrize = 0;
        for (Map.Entry<Rank, Integer> entry : results.entrySet()) {
            totalPrize += entry.getKey().getPrizeMoney() * entry.getValue();
        }
        return totalPrize;
    }

    /**
     * 수익률을 계산 (소수점 둘째 자리에서 반올림)
     */
    public double calculateProfitRate() {
        long totalPrize = calculateTotalPrize();

        // 수익률 = (총 당첨 금액 / 총 투자 금액) * 100
        double rate = (double) totalPrize * 100 / totalInvestedAmount;

        // 소수점 둘째 자리에서 반올림
        return Math.round(rate * 10) / 10.0;
    }

    public Map<Rank, Integer> getResults() {
        return results;
    }
}