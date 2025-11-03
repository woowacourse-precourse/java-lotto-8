package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.domain.LottoRank;
import lotto.domain.LottoResults;

public class Output {
    private static final String CONFIRM_PURCHASE_MESSAGE = "\n%d개를 구매했습니다.";
    private static final String RESULTS_HEADER = "\n당첨 통계";
    private static final String SEPARATOR = "---";
    private static final String RESULT_FORMAT = "%d개 일치 (%,d원) - %d개";
    private static final String RESULT_BONUS_FORMAT = "%d개 일치, 보너스 볼 일치 (%,d원) - %d개";
    private static final String TOTAL_RETURN_RATE_MESSAGE = "총 수익률은 %.1f%%입니다.";
    private static final String ERROR_PREFIX = "[ERROR] ";

    private Output() { }

    public static void printPurchaseConfirmation(int count) {
        System.out.println(String.format(CONFIRM_PURCHASE_MESSAGE, count));
    }

    public static void printLottoTickets(List<List<Integer>> tickets) {
        for (List<Integer> ticket : tickets) {
            System.out.println(ticket);
        }
    }

     public static void printWinningStatistics(LottoResults lottoResults) {
         System.out.println(RESULTS_HEADER);
         System.out.println(SEPARATOR);

         Map<LottoRank, Integer> results = lottoResults.getResults();
         LottoRank[] ranks = {LottoRank.FIFTH, LottoRank.FOURTH, LottoRank.THIRD, LottoRank.SECOND, LottoRank.FRIST};

         for (LottoRank rank : ranks) {
             if (rank == LottoRank.SECOND) {
                 System.out.println(String.format(RESULT_BONUS_FORMAT, rank.getMatchCount(), rank.getPrizeMoney(),
                        results.getOrDefault(rank, 0)));
             }
             else if (rank != LottoRank.MISS) {
                 System.out.println(String.format(
                         RESULT_FORMAT,
                         rank.getMatchCount(),
                         rank.getPrizeMoney(),
                         results.getOrDefault(rank, 0)));
             }
         }
     }

     public static void printTotalReturnRate(Double rate) {
         System.out.println(String.format(TOTAL_RETURN_RATE_MESSAGE, rate));
     }

    public static void printErrorMessage(String message) {
        System.out.println(message);
    }
}