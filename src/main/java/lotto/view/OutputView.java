package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.constants.Message;
import lotto.domain.Lotto;
import lotto.domain.Rank;

public class OutputView {

    public void printPurchaseCount(int count) {
        System.out.println(Message.PRINT_PURCHASE_COUNT.format(count));
    }

    public void printUserLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printStatistics(Map<Rank, Integer> statistics) {
        System.out.println(Message.STATISTICS_HEADER.getMessage());

        System.out.print(Rank.FIFTH.getStatisticsMessage(statistics.get(Rank.FIFTH)));
        System.out.print(Rank.FOURTH.getStatisticsMessage(statistics.get(Rank.FOURTH)));
        System.out.print(Rank.THIRD.getStatisticsMessage(statistics.get(Rank.THIRD)));
        System.out.print(Rank.SECOND.getStatisticsMessage(statistics.get(Rank.SECOND)));
        System.out.print(Rank.FIRST.getStatisticsMessage(statistics.get(Rank.FIRST)));
    }

    public void printProfitRate(double profitRate) {
        System.out.printf(Message.PROFIT_RATE.format(profitRate));
    }

    public void printError(String message) {
        System.out.println(message);
    }
}
