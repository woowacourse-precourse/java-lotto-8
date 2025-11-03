package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public class OutputView {

    public static void outputPurchasedLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + IOMessage.OUTPUT_PURCHASED_LOTTO_COUNT.getMessage());

        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public static void outputWinningStatistics(Map<Rank, Integer> rankCounts, double profitRate) {
        System.out.println(IOMessage.OUTPUT_WINNING_STATISTIC_HEADER);

        List<Rank> ranks = List.of(Rank.values());
        for (Rank rank : ranks) {
            int count = rankCounts.getOrDefault(rank, 0);
            System.out.printf(IOMessage.OUTPUT_WINNING_STATISTIC_FORMAT.getMessage(),
                    rank.getDisplayName(),
                    String.format("%,d", rank.getPrize()),
                    count);
        }

        System.out.printf(IOMessage.OUTPUT_RATE_OF_RETURN.getMessage(),
                String.format("%.1f", profitRate * 100));
    }

    public void outputError(String errorMessage) {
        System.out.println("[ERROR] " + errorMessage);
    }
}
