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

import java.util.List;

public class OutputView {

    public void outputPurchasedLottos(List<List<Integer>> lottos) {
        System.out.println();
        System.out.printf(MESSAGE_OUTPUT_PURCHASED_COUNT + "\n", lottos.size());
        for (List<Integer> lotto : lottos) {
            System.out.println(orderLottos(lotto));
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

    public void outputStatistics(int three, int four, int five, int fiveBonus, int six) {
        System.out.printf(MESSAGE_OUTPUT_STATISTICS_3 + "\n", three);
        System.out.printf(MESSAGE_OUTPUT_STATISTICS_4 + "\n", four);
        System.out.printf(MESSAGE_OUTPUT_STATISTICS_5 + "\n", five);
        System.out.printf(MESSAGE_OUTPUT_STATISTICS_5_BONUS + "\n", fiveBonus);
        System.out.printf(MESSAGE_OUTPUT_STATISTICS_6 + "\n", six);
    }

    public void outputProfit(String profit) {
        System.out.printf(MESSAGE_OUTPUT_PROFIT + "\n", profit);
    }

    public void outputError(String message) {
        System.out.println(message);
    }
}