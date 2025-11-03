package lotto.domain;

import lotto.common.LottoRank;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoResultCalculator {

    private final List<Integer> winningNumbers;
    private final int bonusNumber;

    public LottoResultCalculator(List<Integer> winningNumbers, int bonusNumber) {
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public Map<LottoRank, Integer> calculateStatistics(List<Lotto> lottos){
        Map<LottoRank, Integer> statistics = createDefaultEnumMap();
        for (Lotto lotto : lottos) {
            LottoRank lottoRank = lotto.calculateLottoRank(winningNumbers, bonusNumber);
            statistics.merge(lottoRank, 1, Integer::sum);
        }
        return statistics;
    }

    public double calculateProfitRate(Map<LottoRank, Integer> statistics, int purchaseAmount){
        int totalPrize = statistics.entrySet().stream()
                .filter(e->e.getKey().isWinning())
                .mapToInt(s-> s.getKey().getWinningAmount() * s.getValue())
                .sum();
        return (double)totalPrize / purchaseAmount * 100;
    }
    
    private Map<LottoRank, Integer> createDefaultEnumMap(){
        Map<LottoRank, Integer> statistics = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            statistics.put(rank, 0);
        }
        return statistics;
    }
}
