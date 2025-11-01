package lotto.model;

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
}
