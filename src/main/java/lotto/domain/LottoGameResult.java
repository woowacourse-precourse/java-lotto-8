package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class LottoGameResult {

    private final EnumMap<LottoPrize, Integer> counts = new EnumMap<>(LottoPrize.class);

    public LottoGameResult() {
        for (LottoPrize prize : LottoPrize.values()) {
            counts.put(prize, 0);
        }
    }

    public static LottoGameResult of(Lottos lottos, WinningLotto winningLotto) {
        LottoGameResult result = new LottoGameResult();

        for (Lotto lotto : lottos.toList()) {
            int match = winningLotto.matchCount(lotto);
            boolean bonus = winningLotto.hasBonus(lotto);

            LottoPrize prize = LottoPrize.of(match, bonus);
            result.counts.put(prize, result.counts.get(prize) + 1);
        }

        return result;
    }

    public long totalPrize() {
        return counts.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().amount() * entry.getValue())
                .sum();
    }

    public double profitRate(long purchaseAmount) {
        double rawRate = ((double) totalPrize() / purchaseAmount) * 100;
        return Math.round(rawRate * 10) / 10.0;
    }

    public Map<LottoPrize, Integer> counts() {
        return Map.copyOf(counts);
    }
}
