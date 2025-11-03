package lotto.domain;

import java.util.EnumMap;

public class LottoWinningCounts {

    private final EnumMap<LottoPrize, Integer> countsByPrize = new EnumMap<>(LottoPrize.class);

    public LottoWinningCounts() {
        for (LottoPrize prize : LottoPrize.values()) {
            countsByPrize.put(prize, 0);
        }
    }

    public void countUp(LottoPrize lottoPrize) {
        countsByPrize.merge(lottoPrize, 1, Integer::sum);
    }

    public long totalReward() {
        return countsByPrize.keySet().stream()
                .mapToLong(lottoPrize -> lottoPrize.calculateReward(countsByPrize.get(lottoPrize)))
                .sum();
    }

    public LottoPrizeResult result(LottoPrize lottoPrize) {
        return new LottoPrizeResult(
                lottoPrize.getRequiredMatchCount(),
                lottoPrize.isNeedBonus(),
                lottoPrize.getReward(),
                countsByPrize.get(lottoPrize)
        );
    }
}
