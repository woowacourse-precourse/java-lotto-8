package lotto.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Result {
    private final Map<Rank, Integer> counts = new EnumMap<>(Rank.class);

    private Result() {
        for (Rank r : Rank.values()) {
            counts.put(r, 0);
        }
    }

    public static Result from(List<Lotto> tickets, WinningNumbers winning) {
        Result r = new Result();
        for (Lotto ticket : tickets) {
            int matches = ticket.countMatches(winning.mainNumbers());
            boolean bonusMatch = (matches == 5) && ticket.contains(winning.bonus());
            Rank rank = Rank.of(matches, bonusMatch);
            r.add(rank);
        }
        return r;
    }

    private void add(Rank rank) {
        counts.put(rank, counts.get(rank) + 1);
    }

    public int countOf(Rank rank) {
        return counts.get(rank);
    }

    public long totalPrize() {
        long sum = 0;
        for (Rank r : Rank.values()) {
            sum += (long) r.prize * counts.get(r);
        }
        return sum;
    }

    public BigDecimal yield(int purchaseAmount) {
        if (purchaseAmount <= 0) {
            return BigDecimal.ZERO;
        }
        BigDecimal total = BigDecimal.valueOf(totalPrize());
        BigDecimal amount = BigDecimal.valueOf(purchaseAmount);
        return total.divide(amount, 3, RoundingMode.HALF_UP);
    }
}
