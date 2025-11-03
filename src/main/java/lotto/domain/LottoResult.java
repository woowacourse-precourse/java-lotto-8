package lotto.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private final List<Integer> winNum;
    private final int bonusNum;

    public LottoResult(List<Integer> winNum, int bonusNum){
        this.winNum = winNum;
        this.bonusNum = bonusNum;
    }

    public Map<LottoRank, Integer> calculateStatistic(List<Lotto> tickets){
        Map<LottoRank, Integer> result = new HashMap<>();
        for (Lotto ticket : tickets) {
            int matchCount = countMatches(ticket);
            boolean bonusMatch = ticket.getNum().contains(bonusNum);
            LottoRank rank = LottoRank.valueOf(matchCount, bonusMatch);
            result.put(rank, result.getOrDefault(rank, 0) + 1);
        }

        return result;
    }

    private int countMatches(Lotto lotto) {
        return (int) lotto.getNum().stream()
                .filter(winNum::contains)
                .count();
    }

    public double calculateProfit(Map<LottoRank, Integer> statistic) {
        long totalPrize = statistic.entrySet().stream()
                .mapToLong(e -> (long) e.getKey().getPrize() * e.getValue())
                .sum();
        return totalPrize;
    }

}
