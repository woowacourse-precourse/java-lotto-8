package lotto.view;

import static lotto.common.constants.ViewMessage.MESSAGE_OUTPUT_PROFIT;
import static lotto.common.constants.ViewMessage.MESSAGE_OUTPUT_PURCHASED_COUNT;
import static lotto.common.constants.ViewMessage.MESSAGE_OUTPUT_STATISTICS_3;
import static lotto.common.constants.ViewMessage.MESSAGE_OUTPUT_STATISTICS_4;
import static lotto.common.constants.ViewMessage.MESSAGE_OUTPUT_STATISTICS_5;
import static lotto.common.constants.ViewMessage.MESSAGE_OUTPUT_STATISTICS_5_BONUS;
import static lotto.common.constants.ViewMessage.MESSAGE_OUTPUT_STATISTICS_6;
import static lotto.common.constants.ViewMessage.MESSAGE_OUTPUT_STATISTICS_HEADER;
import static lotto.common.constants.ViewMessage.MESSAGE_OUTPUT_STATISTICS_SEPARATOR;
import static lotto.domain.Rank.THREE;
import static lotto.domain.Rank.FOUR;
import static lotto.domain.Rank.FIVE;
import static lotto.domain.Rank.FIVE_BONUS;
import static lotto.domain.Rank.SIX;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.Result;

public class OutputView {

    public void outputPurchasedLottos(List<Lotto> lottos) {
        System.out.println();
        System.out.printf(MESSAGE_OUTPUT_PURCHASED_COUNT + "\n", lottos.size());
        for (Lotto lotto : lottos) {
            System.out.println(orderLottos(lotto.getNumbers()));
        }
        System.out.println();
    }

    private String orderLottos(List<Integer> numbers) {
        List<Integer> sorted = numbers.stream().sorted().toList();
        return sorted.toString();
    }

    public void outputStatisticsHeader() {
        System.out.println();
        System.out.println(MESSAGE_OUTPUT_STATISTICS_HEADER);
        System.out.println(MESSAGE_OUTPUT_STATISTICS_SEPARATOR);
    }

    public void outputStatistics(Result result) {
        Map<Rank, Integer> counts = result.counts();
        System.out.printf(MESSAGE_OUTPUT_STATISTICS_3 + "\n", counts.getOrDefault(THREE, 0));
        System.out.printf(MESSAGE_OUTPUT_STATISTICS_4 + "\n", counts.getOrDefault(FOUR, 0));
        System.out.printf(MESSAGE_OUTPUT_STATISTICS_5 + "\n", counts.getOrDefault(FIVE, 0));
        System.out.printf(MESSAGE_OUTPUT_STATISTICS_5_BONUS + "\n", counts.getOrDefault(FIVE_BONUS, 0));
        System.out.printf(MESSAGE_OUTPUT_STATISTICS_6 + "\n", counts.getOrDefault(SIX, 0));
    }

    public void outputProfit(String profit) {
        System.out.printf(MESSAGE_OUTPUT_PROFIT + "\n", profit);
    }

    public void outputError(String message) {
        System.out.println(message);
    }
}
