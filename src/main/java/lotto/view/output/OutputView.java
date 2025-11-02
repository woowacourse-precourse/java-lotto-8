package lotto.view.output;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;

public class OutputView {
    private static final String PURCHASE_COUNT_MESSAGE = "%n%d개를 구매했습니다.\n";
    private static final String WINNING_STATS_HEADER = "\n당첨 통계\n---";
    private static final String WINNING_RESULT_FORMAT = "%d개 일치 (%s원) - %d개";
    private static final String SECOND_RESULT_FORMAT = "%d개 일치, 보너스 볼 일치 (%s원) - %d개";
    private static final String ROI_FORMAT = "총 수익률은 %.1f%%입니다.";

    public void printPurchaseCount(int count) {
        System.out.printf(PURCHASE_COUNT_MESSAGE, count);
    }

    public void printLotto(List<Lotto> lottos) {
        lottos.forEach(lotto -> {
            List<Integer> numbers = lotto.getNumbers();
            System.out.println(numbers.toString());
        });
    }

    public void printErrorMessage(String message) {
        System.out.println(message);
    }

    public void printWinningStatistics(Map<LottoResult, Integer> results) {
        System.out.println(WINNING_STATS_HEADER);

        List<LottoResult> winningRanks = LottoResult.getWinningRanks();

        for (LottoResult rank : winningRanks) {
            int count = results.getOrDefault(rank, 0);
            String prizeFormatted = formatPrize(rank.getPrize());

            if (rank == LottoResult.SECOND) {
                System.out.printf(SECOND_RESULT_FORMAT, rank.getMatchCount(), prizeFormatted, count);
            } else {
                System.out.printf(WINNING_RESULT_FORMAT, rank.getMatchCount(), prizeFormatted, count);
            }
            System.out.println();
        }
    }

    public void printROI(double roi) {
        System.out.printf(ROI_FORMAT, roi);
    }

    private String formatPrize(int prize) {
        return String.format("%,d", prize);
    }
}
