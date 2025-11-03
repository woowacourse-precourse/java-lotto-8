package lotto.service;

import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.PurchaseAmount;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> statistics;
    private final int totalPrize;

    public LottoResult(List<Lotto> lottos, WinningNumbers winningNumbers, BonusNumber bonusNumber) {
        this.statistics = calculateStatistics(lottos, winningNumbers, bonusNumber);
        this.totalPrize = calculateTotalPrize();
    }

    private Map<Rank, Integer> calculateStatistics(List<Lotto> lottos, WinningNumbers winningNumbers, BonusNumber bonusNumber) {
        Map<Rank, Integer> result = initializeStatistics();
        
        for (Lotto lotto : lottos) {
            Rank rank = determineRank(lotto, winningNumbers, bonusNumber);
            result.put(rank, result.get(rank) + 1);
        }
        
        return result;
    }

    private Map<Rank, Integer> initializeStatistics() {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            result.put(rank, 0);
        }
        return result;
    }

    private Rank determineRank(Lotto lotto, WinningNumbers winningNumbers, BonusNumber bonusNumber) {
        int matchCount = lotto.countMatches(winningNumbers.getLotto());
        boolean matchBonus = lotto.contains(bonusNumber.getNumber());
        return Rank.valueOf(matchCount, matchBonus);
    }

    private int calculateTotalPrize() {
        return statistics.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getPrize() * entry.getValue())
                .sum();
    }

    public Map<Rank, Integer> getStatistics() {
        return statistics;
    }

    public int getTotalPrize() {
        return totalPrize;
    }

    public double calculateProfitRate(PurchaseAmount amount) {
        double rate = (double) totalPrize / amount.getAmount() * 100;
        return Math.round(rate * 10) / 10.0;
    }
}

