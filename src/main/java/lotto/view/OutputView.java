package lotto.view;

import java.util.List;
import lotto.Lotto;
import lotto.model.LottoResult;
import lotto.model.Rank;

public class OutputView {
    private static final String LOTTO_COUNT_FORMAT = "%d개를 구매했습니다.";
    private static final String RESULT_HEADER = "당첨 통계\n---";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.";

    public void printLottos(List<Lotto> lottos, int count) {
        System.out.println(String.format(LOTTO_COUNT_FORMAT, count));
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
        System.out.println();
    }

    public void printResult(LottoResult result, int purchaseAmount) {
        System.out.println(RESULT_HEADER);
        printRankResults(result);
        printProfitRate(result, purchaseAmount);
    }

    private void printRankResults(LottoResult result) {
        printRankResult(result, Rank.FIFTH);
        printRankResult(result, Rank.FOURTH);
        printRankResult(result, Rank.THIRD);
        printRankResult(result, Rank.SECOND);
        printRankResult(result, Rank.FIRST);
    }

    private void printRankResult(LottoResult result, Rank rank) {
        System.out.println(String.format("%s - %d개",
                rank.getDescription(), result.getCount(rank)));
    }

    private void printProfitRate(LottoResult result, int purchaseAmount) {
        double profitRate = result.calculateProfitRate(purchaseAmount);
        System.out.println(String.format(PROFIT_RATE_FORMAT, profitRate));
    }

    public void printErrorMessage(String message) {
        System.out.println(message);
    }
}
