package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.validation.ErrorMessage;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class OutputView {

    public void outputPurchasedLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + IOMessage.OUTPUT_PURCHASED_LOTTO_COUNT.getMessage());

        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void outputWinningStatistics(Map<Rank, Integer> rankCounts, double profitRate) {
        System.out.println("\n" + IOMessage.OUTPUT_WINNING_STATISTIC_HEADER.getMessage());

        List<Rank> ranks = Arrays.stream(Rank.values())
                .filter(rank -> rank != Rank.MISS)
                .toList();
        for (Rank rank : ranks) {
            int count = rankCounts.getOrDefault(rank, 0);
            System.out.printf(IOMessage.OUTPUT_WINNING_STATISTIC_FORMAT.getMessage(),
                    rank.getDisplayName(),
                    String.format("%,d", rank.getPrize()),
                    count);
        }

        System.out.printf(IOMessage.OUTPUT_PROFIT_RATE.getMessage(), profitRate);
    }

    public void outputError(String errorMessage) {
        System.out.println(ErrorMessage.ERROR_PREFIX.getMessage() + errorMessage);
    }
}
