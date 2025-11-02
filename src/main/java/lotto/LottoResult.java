package lotto;

import java.util.HashMap;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> resultMap;

    public LottoResult() {
        this.resultMap = new HashMap<>();
        initializeResultMap();
    }

    private void initializeResultMap() {
        for (Rank rank : Rank.values()) {
            if (rank.isWinning()) {
                resultMap.put(rank, 0);
            }
        }
    }

    // 당첨 등수 추가
    public void addRank(Rank rank) {
        if (rank.isWinning()) {
            resultMap.put(rank, resultMap.get(rank) + 1);
        }
    }

    // 총 당첨 금액 계산
    public int calculateTotalPrizeMoney() {
        int total = 0;
        for (Map.Entry<Rank, Integer> entry : resultMap.entrySet()) {
            total += entry.getKey().getPrizeMoney() * entry.getValue();
        }
        return total;
    }

    // 수익률 계산 (소수점 둘째 자리에서 반올림)
    public double calculateProfitRate(int investment) {
        double rate = (double) calculateTotalPrizeMoney() / investment * 100;
        return Math.round(rate * 10) / 10.0;
    }

    public Map<Rank, Integer> getResultMap() {
        return Map.copyOf(resultMap);
    }
}
