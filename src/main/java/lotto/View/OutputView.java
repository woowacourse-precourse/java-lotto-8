package lotto.View;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {
    private static final String PURCHASE_AMOUNT = "\n%d개를 구매했습니다.";
    private static final String STATISTICS = "\n당첨통계" + "\n---";
    private static final String MATCH_3 = "3개 일치 (5,000원) - %d개";
    private static final String MATCH_4 = "4개 일치 (50,000원) - %d개";
    private static final String MATCH_5 = "5개 일치 (1,500,000원) - %d개";
    private static final String MATCH_5_WITH_BONUS = "5개 일치, 보너스 볼 일치 (30,000,000원) - %d개";
    private static final String MATCH_6 = "6개 일치 (2,000,000,000원) - %d개";
    private static final String PROFIT_RATE = "총 수익률은 %.1f%%입니다.";

    private OutputView() {}

    public static void printPurchaseLottoAmount(int amount) {
        System.out.println(String.format(PURCHASE_AMOUNT, amount));
    }

    public static void printLottoNumbers(List<Integer> lottoNumbers) {
        System.out.println("[" + lottoNumbers.stream().sorted().map(String::valueOf).collect(Collectors.joining(", ")) + "]");
    }

    public static void printWinningStatistics(int[] winningStatistics, float profitRate) {
        System.out.println(STATISTICS);
        System.out.println(String.format(MATCH_3, winningStatistics[0]));
        System.out.println(String.format(MATCH_4, winningStatistics[1]));
        System.out.println(String.format(MATCH_5, winningStatistics[2]));
        System.out.println(String.format(MATCH_5_WITH_BONUS, winningStatistics[3]));
        System.out.println(String.format(MATCH_6, winningStatistics[4]));
        System.out.println(String.format(PROFIT_RATE, profitRate));
    }
}
