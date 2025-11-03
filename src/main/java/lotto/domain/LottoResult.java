package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {
    private static final int PERCENTAGE = 100; // 이것도 분리해야할까?

    private final Map<Rank, Integer> result;
    private final int purchaseAmount;

    public LottoResult(Lottos lottos, WinningLotto winningLotto, int purchaseAmount) {
        this.result = calculateResult(lottos, winningLotto);
        this.purchaseAmount = purchaseAmount;
    }

    private Map<Rank, Integer> calculateResult(Lottos lottos, WinningLotto winningLotto) {
        Map<Rank, Integer> rankCount = initializeRankCount();

        for (Lotto lotto : lottos.getLottos()) {
            Rank rank = winningLotto.match(lotto);
            rankCount.put(rank, rankCount.get(rank) + 1);
        }

        return rankCount;
    }

    private Map<Rank, Integer> initializeRankCount() {
        Map<Rank, Integer> rankCount = new EnumMap<>(Rank.class);

        for (Rank rank : Rank.values()) {
            rankCount.put(rank, 0);
        }

        return rankCount;
    }

    public int getCount(Rank rank) {
        return result.get(rank);
    }

    public double getProfitRate() {
        int totalPrize = calculateTotalPrize();
        return Math.round((double) totalPrize / purchaseAmount * PERCENTAGE * 10) / 10.0;
    }

    private int calculateTotalPrize() {
        int totalPrize = 0;

        for (Rank rank : Rank.values()) {
            totalPrize += rank.getPrize() * result.get(rank);
        }

        return totalPrize;
    }
}