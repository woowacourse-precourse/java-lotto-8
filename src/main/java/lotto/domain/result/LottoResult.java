package lotto.domain.result;

import lotto.config.constants.LottoConstants;
import lotto.domain.model.Lotto;
import lotto.domain.model.Lottos;
import lotto.domain.model.Rank;
import lotto.domain.model.WinningLotto;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {

    private final Map<Rank, Long> winningCounts;
    private final double profitRate;

    public LottoResult(Lottos lottos, WinningLotto winningLotto) {
        this.winningCounts = calculateWinningCounts(lottos, winningLotto);
        this.profitRate = calculateProfitRate(lottos);
    }

    private Map<Rank, Long> calculateWinningCounts(Lottos lottos, WinningLotto winningLotto) {
        Map<Rank, Long> counts = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            counts.put(rank, LottoConstants.ZERO_LONG);
        }

        for (Lotto userLotto : lottos.getLottos()) {
            Rank rank = winningLotto.determineRank(userLotto);
            counts.put(rank, counts.get(rank) + 1);
        }

        return counts;
    }

    private double calculateProfitRate(Lottos lottos) {
        long totalPrize = calculateTotalPrize();
        long totalPurchaseAmount = (long) lottos.getCount() * LottoConstants.LOTTO_PRICE;

        if (totalPurchaseAmount == LottoConstants.ZERO_INT) {
            return LottoConstants.ZERO_DOUBLE;
        }

        double rawRate = (double) totalPrize / totalPurchaseAmount * LottoConstants.PERCENTAGE_MULTIPLIER;
        return rawRate;
    }

    private long calculateTotalPrize() {
        long totalPrize = LottoConstants.ZERO_INT;
        for (Map.Entry<Rank, Long> entry : winningCounts.entrySet()) {
            Rank rank = entry.getKey();
            long count = entry.getValue();
            totalPrize += rank.getPrize() * count;
        }
        return totalPrize;
    }

    public Map<Rank, Long> getWinningCounts() {
        return winningCounts;
    }

    public double getProfitRate() {
        return profitRate;
    }
}