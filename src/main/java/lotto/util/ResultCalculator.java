package lotto.util;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.Rank;
import lotto.model.WinningLotto;

public class ResultCalculator {
    private static final double PERCENT = 100.0;
    private static final double ROUNDING_FACTOR = 10.0;

    private ResultCalculator() {
    }

    public static Map<Rank, Integer> calculate(List<Lotto> tickets, WinningLotto winningLotto) {
        Map<Rank, Integer> result = initializeResult();
        countWinnings(tickets, winningLotto, result);
        return result;
    }

    private static Map<Rank, Integer> initializeResult() {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);

        for (Rank rank : Rank.values()) {
            result.put(rank, 0);
        }

        return result;
    }

    private static void countWinnings(List<Lotto> tickets, WinningLotto winningLotto, Map<Rank, Integer> result) {

        tickets.forEach(lotto -> updateResult(lotto, winningLotto, result));
    }

    private static void updateResult(Lotto lotto, WinningLotto winningLotto, Map<Rank, Integer> result) {
        Rank rank = winningLotto.match(lotto);
        if (rank.isWinning()) {
            result.put(rank, result.get(rank) + 1);
        }
    }

    public static double calculateProfitRate(Map<Rank, Integer> result, int purchaseAmount) {
        long totalPrize = calculateTotalPrize(result);
        return Math.round((double) totalPrize / purchaseAmount * PERCENT * ROUNDING_FACTOR) / ROUNDING_FACTOR;
    }

    private static long calculateTotalPrize(Map<Rank, Integer> result) {
        return result.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();
    }
}
