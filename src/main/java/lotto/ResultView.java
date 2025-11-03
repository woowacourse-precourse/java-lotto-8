package lotto;

import java.util.Map;

public class ResultView {

    public static void printStatistics(Map<LottoResult, Integer> results, int totalPurchase) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        int totalPrize = 0;

        LottoResult[] orderedResults = {
                LottoResult.FIFTH, LottoResult.FOURTH,
                LottoResult.THIRD, LottoResult.SECOND, LottoResult.FIRST
        };

        for (LottoResult result : orderedResults) {
            int count = results.getOrDefault(result, 0);
            totalPrize += result.getPrize() * count;

            String label = (result == LottoResult.SECOND)
                    ? "5개 일치, 보너스 볼 일치"
                    : result.getMatchCount() + "개 일치";

            System.out.printf("%s (%s원) - %d개\n",
                    label,
                    String.format("%,d", result.getPrize()),
                    count);
        }

        double profitRate = (double) totalPrize / totalPurchase * 100;
        System.out.printf("총 수익률은 %.1f%%입니다.\n", profitRate);
    }
}