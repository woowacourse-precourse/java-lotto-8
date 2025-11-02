package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoRank;

import java.util.List;
import java.util.Map;

public class Output {
    private static final String PURCHASE_LOTTO = "%d개를 구매하셨습니다.%n";
    private static final String WINNING_COUNT = "d%개%n";
    private static final String REVENUE="총 수익률은 %.2f%% 입니다.";
    private static final String STATISTICS = "당첨 통계";
    private static final String PRINT_SEPARATOR = "-";

    public static void printLotto(List<Lotto> lottos, int quantity) {
        System.out.printf(PURCHASE_LOTTO, quantity);
        lottos.forEach(lotto -> {
            System.out.println(lottos);
        });
    }

    public static void printResult(Map<LottoRank,Integer> resultPouch, double revenue) {
        System.out.println(STATISTICS);
        System.out.println(PRINT_SEPARATOR.repeat(3));
        printStatistics(resultPouch);
        printRevenue(revenue);
    }

    private static void printStatistics(Map<LottoRank,Integer> rankPouch) {
        rankPouch.forEach((key, value) -> {
            String rankMsg = key.getMessage();
            System.out.printf(rankMsg + WINNING_COUNT, value);
        });
    }

    private static void printRevenue(double revenue) {
        System.out.printf(REVENUE, revenue);
    }


}
