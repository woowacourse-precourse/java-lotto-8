package lotto.domain;

import java.util.LinkedHashMap;
import java.util.Map;

public class LottoResultCalculator {

    public static final int THREE_MATCH = 5_000;
    public static final int FOUR_MATCH = 50_000;
    public static final int FIVE_MATCH = 1_500_000;
    public static final int FIVE_BONUS_MATCH = 30_000_000;
    public static final int SIX_MATCH = 2_000_000_000;

    public LottoResult calculate(Lottos lottos, WinningNumbers winningNumbers, BonusNumber bonusNumber) {

        Map<Integer, Integer> winningResult = calculateWinning(lottos, winningNumbers, bonusNumber);
        Double winningRate = calculateWinningRate(winningResult, lottos.getSize());
        return LottoResult.from(winningResult, winningRate);
    }

    private Map<Integer, Integer> calculateWinning(Lottos lottos, WinningNumbers winningNumbers,
                                                   BonusNumber bonusNumber) {

        Map<Integer, Integer> results = initResults();

        for (Lotto lotto : lottos.getValues()) {

            long matchCount = lotto.getNumbers().stream()
                    .filter(winningNumbers::contains)
                    .count();

            boolean bonusMatch = lotto.contains(bonusNumber.getValue());
            updateResult(results, matchCount, bonusMatch);
        }

        return results;
    }

    private Map<Integer, Integer> initResults() {

        Map<Integer, Integer> results = new LinkedHashMap<>();
        results.put(THREE_MATCH, 0);
        results.put(FOUR_MATCH, 0);
        results.put(FIVE_MATCH, 0);
        results.put(FIVE_BONUS_MATCH, 0);
        results.put(SIX_MATCH, 0);
        return results;
    }

    private void updateResult(Map<Integer, Integer> results, long matchCount, boolean bonusMatch) {

        if (matchCount == 3) {
            results.put(THREE_MATCH, results.get(THREE_MATCH) + 1);
            return;
        }

        if (matchCount == 4) {
            results.put(FOUR_MATCH, results.get(FOUR_MATCH) + 1);
            return;
        }

        if (matchCount == 5) {

            if (bonusMatch) {
                results.put(FIVE_BONUS_MATCH, results.get(FIVE_BONUS_MATCH) + 1);
                return;
            }

            results.put(FIVE_MATCH, results.get(FIVE_MATCH) + 1);
            return;
        }

        if (matchCount == 6) {
            results.put(SIX_MATCH, results.get(SIX_MATCH) + 1);
        }
    }

    private Double calculateWinningRate(Map<Integer, Integer> results, int lottoCount) {

        int purchasePrice = lottoCount * PurchasePrice.getPriceUnit();
        int winningPrice = results.entrySet()
                .stream()
                .map(entry -> entry.getKey() * entry.getValue())
                .reduce(0, Integer::sum);

        return Double.parseDouble(String.format("%.1f", (double) winningPrice / purchasePrice * 100));
    }
}
