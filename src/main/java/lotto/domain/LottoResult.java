package lotto.domain;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> statistics;

    public LottoResult(List<Lotto> userLottoList, AnswerLotto answerLotto) {
        this.statistics = new EnumMap<>(Rank.class);
        Arrays.stream(Rank.values()).forEach(rank -> statistics.put(rank, 0));
        calculateStatistics(userLottoList, answerLotto);
    }

    private void calculateStatistics(List<Lotto> userLottoList, AnswerLotto answerLotto) {
        userLottoList.stream()
                .map(answerLotto::calculateRank)
                .forEach(rank -> statistics.put(rank, statistics.getOrDefault(rank, 0) + 1));
    }

    public Map<Rank, Integer> getStatistics() {
        return statistics;
    }

    public double calculateProfitRate(int purchaseAmount) {
        long totalPrize = getTotalPrize();

        if (purchaseAmount == 0) {
            return 0.0;
        }

        return (double) totalPrize / purchaseAmount * 100.0;
    }

    private long getTotalPrize() {
        return statistics.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
    }
}
