package lotto.service.resultcalculator;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.dto.LottoResult;

public class LottoResultCalculatorImpl implements LottoResultCalculator {

    private static final int PRICE_PER_LOTTO = 1000;

    @Override
    public LottoResult calculate(List<Lotto> purchasedLottos, List<Integer> winningNumbers, int bonusNumber) {
        Map<LottoRank, Integer> rankingCounts = initializeCounts();

        for (Lotto purchasedLotto : purchasedLottos) {
            LottoRank rank = determineRank(purchasedLotto, winningNumbers, bonusNumber);
            rankingCounts.put(rank, rankingCounts.get(rank) + 1);
        }

        double rateOfReturn = calculateProfitPercentage(purchasedLottos, rankingCounts);

        return new LottoResult(rankingCounts, rateOfReturn);
    }

    private Map<LottoRank, Integer> initializeCounts() {
        Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            counts.put(rank, 0);
        }
        return counts;
    }

    private LottoRank determineRank(Lotto purchasedLotto, List<Integer> winningNumbers, int bonusNumber) {
        int matchCount = (int) purchasedLotto.getNumbers().stream()
                .filter(winningNumbers::contains)
                .count();
        boolean matchBonus = purchasedLotto.contains(bonusNumber);

        return LottoRank.findByMatches(matchCount, matchBonus);
    }

    private double calculateProfitPercentage(List<Lotto> purchasedLottos, Map<LottoRank, Integer> rankingCounts) {
        int totalPurchaseAmount = purchasedLottos.size() * PRICE_PER_LOTTO;
        double totalPrize = calculateTotalPrize(rankingCounts);
        return calculateRatioProfitOfSpentMoney(totalPrize, totalPurchaseAmount);
    }

    private double calculateTotalPrize(Map<LottoRank, Integer> rankingCounts) {
        double totalPrize = 0;

        for (Map.Entry<LottoRank, Integer> entry : rankingCounts.entrySet()) {
            LottoRank rank = entry.getKey();
            int count = entry.getValue();

            totalPrize += (double) rank.getPrize() * count;
        }
        return totalPrize;
    }

    private double calculateRatioProfitOfSpentMoney(double totalPrize, int totalPurchaseAmount) {
        if (totalPurchaseAmount == 0) {
            return 0.0;
        }

        double rateOfReturn = (totalPrize / totalPurchaseAmount) * 100.0;
        long roundedValue = Math.round(rateOfReturn * 10);

        return roundedValue / 10.0;
    }
}