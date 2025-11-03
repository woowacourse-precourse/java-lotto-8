package lotto.view;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

public class OutputView {

    private static final String RESULT_HEADER = "당첨 통계";
    private static final String DIVIDER = "---";
    private static final String COUNT_FORMAT = " - %d개";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.";

    public void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottos.size() + "개를 구매했습니다.");
        lottos.forEach(this::printLotto);
    }

    private void printLotto(Lotto lotto) {
        System.out.println(lotto.getNumbers());
    }

    public void printResult(LottoResult result, int purchaseAmount) {
        System.out.println();
        printResultHeader();
        printRankStatistics(result);
        printProfitRate(result, purchaseAmount);
    }

    private void printResultHeader() {
        System.out.println(RESULT_HEADER);
        System.out.println(DIVIDER);
    }

    private void printRankStatistics(LottoResult result) {
        printRankInfo(Rank.FIFTH, result);
        printRankInfo(Rank.FOURTH, result);
        printRankInfo(Rank.THIRD, result);
        printRankInfo(Rank.SECOND, result);
        printRankInfo(Rank.FIRST, result);
    }

    private void printRankInfo(Rank rank, LottoResult result) {
        int count = result.getCountByRank(rank);
        System.out.println(rank.getDescription() + String.format(COUNT_FORMAT, count));
    }

    private void printProfitRate(LottoResult result, int purchaseAmount) {
        double profitRate = result.calculateProfitRate(purchaseAmount);
        System.out.println(String.format(PROFIT_RATE_FORMAT, profitRate));
    }
}