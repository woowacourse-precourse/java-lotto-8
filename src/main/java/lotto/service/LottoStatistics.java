package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.Rank;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoStatistics
{
    public Map<Rank, Integer> calculateStatistics(
            List<Lotto> lottos,
            Lotto winningLotto,
            int bonusNumber)
    {
        Map<Rank, Integer> statistics = initializeStatistics();

        for (Lotto lotto : lottos)
        {
            int matchCount = lotto.countMatches(winningLotto);
            boolean hasBonus = lotto.contains(bonusNumber);
            Rank rank = Rank.of(matchCount, hasBonus);

            if (rank != Rank.NONE)
            {
                statistics.put(rank, statistics.get(rank) + 1);
            }
        }

        return statistics;
    }

    private Map<Rank, Integer> initializeStatistics()
    {
        Map<Rank, Integer> statistics = new HashMap<>();
        statistics.put(Rank.FIRST, 0);
        statistics.put(Rank.SECOND, 0);
        statistics.put(Rank.THIRD, 0);
        statistics.put(Rank.FOURTH, 0);
        statistics.put(Rank.FIFTH, 0);
        return statistics;
    }

    public int calculateTotalPrize(Map<Rank, Integer> statistics)
    {
        int totalPrize = 0;
        for (Map.Entry<Rank, Integer> entry : statistics.entrySet())
        {
            Rank rank = entry.getKey();
            int count = entry.getValue();
            totalPrize += rank.getPrize() * count;
        }
        return totalPrize;
    }


    public double calculateProfitRate(int purchaseAmount, int totalPrize)
    {
        double rate = (double) totalPrize / purchaseAmount * 100;
        return Math.round(rate * 10) / 10.0;
    }
}