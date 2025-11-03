package lotto.domain.service;

import lotto.domain.model.Lotto;
import lotto.domain.model.Rank;
import lotto.domain.model.WinningLotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class ResultCalculator {

    private ResultCalculator() {}

    public static Map<Rank, Integer> calculate(List<Lotto> tickets, WinningLotto winningLotto) {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        for (Lotto ticket : tickets) {
            Rank rank = winningLotto.match(ticket);
            result.put(rank, result.getOrDefault(rank, 0) + 1);
        }
        return result;
    }

    public static double calculateProfitRate(Map<Rank, Integer> results, int purchaseAmount) {
        long totalPrize = results.entrySet().stream()
                .mapToLong(e -> (long) e.getKey().getPrize() * e.getValue())
                .sum();
        return Math.round(((double) totalPrize / purchaseAmount) * 1000) / 10.0;
    }
}
