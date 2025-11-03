package lotto.Service;

import java.util.List;

import lotto.Lotto;
import lotto.Enum.Rank;

public class Caculate {
    private Caculate() {}

    

    public static int[] winningStatistics(List<Lotto> lottoList, List<Integer> winningNumbers, int bonusNumber) {
        int[] counts = new int[5]; // [3, 4, 5, 5+bonus, 6]

        for (Lotto lotto : lottoList) {
            int match = (int) lotto.getNumbers().stream().filter(winningNumbers::contains).count();
            boolean bonusMatch = lotto.getNumbers().contains(bonusNumber);
            Rank rank = Rank.of(match, bonusMatch);
            if (rank.isWinning()) {
                counts[rank.getStatsIndex()]++;
            }
        }

        return counts;
    }

    public static float ProfitRate(int purchaseAmount, int[] winningStatistics) {
        int winningAmount = 0;
        winningAmount += winningStatistics[Rank.FIFTH.getStatsIndex()] * Rank.FIFTH.getPrize();
        winningAmount += winningStatistics[Rank.FOURTH.getStatsIndex()] * Rank.FOURTH.getPrize();
        winningAmount += winningStatistics[Rank.THIRD.getStatsIndex()] * Rank.THIRD.getPrize();
        winningAmount += winningStatistics[Rank.SECOND.getStatsIndex()] * Rank.SECOND.getPrize();
        winningAmount += winningStatistics[Rank.FIRST.getStatsIndex()] * Rank.FIRST.getPrize();
        return (float) winningAmount / (purchaseAmount * 1000) * 100;
    }
}
