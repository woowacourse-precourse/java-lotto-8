package lotto.model;

import static lotto.global.Constants.LOTTO_PRICE;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoStatistics {

    private final List<Lotto> lottos;
    private final PrizeNumbers prizeNumbers;
    private final Map<LottoRank, Integer> statistics;

    public LottoStatistics(List<Lotto> lottos, PrizeNumbers prizeNumbers) {
        this.lottos = lottos;
        this.prizeNumbers = prizeNumbers;
        this.statistics = new HashMap<>();
    }

    public void calculate() {
        for (Lotto lotto : lottos) {
            int matchedNumbersCount = prizeNumbers.matchedNumbersCount(lotto);
            boolean hasBonusNumber = prizeNumbers.hasBonusNumber(lotto);
            LottoRank lottoRank = LottoRank.of(matchedNumbersCount, hasBonusNumber);

            statistics.merge(lottoRank, 1, Integer::sum);
        }
    }

    public Map<LottoRank, Integer> getStatistics() {
        return statistics;
    }

    public double getTotalProfitRate() {
        long totalReturn = getTotalPrizes();
        long totalInvestment = (long) lottos.size() * LOTTO_PRICE;

        return ((double) totalReturn / totalInvestment) * 100;
    }

    private long getTotalPrizes() {
        long total = 0;
        for (var pair : statistics.entrySet()) {
            LottoRank lottoRank = pair.getKey();
            int count = pair.getValue();

            total += (long) lottoRank.getPrize() * count;
        }

        return total;
    }
}
