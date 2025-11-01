package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

import java.util.List;

public class OutputView {
    private static final String PURCHASE_MESSAGE = "\n%d개를 구매했습니다.\n";
    private static final String STATISTICS_HEADER = "\n당첨 통계\n---";
    private static final String MATCH_3 = "3개 일치 (5,000원) - %d개\n";
    private static final String MATCH_4 = "4개 일치 (50,000원) - %d개\n";
    private static final String MATCH_5 = "5개 일치 (1,500,000원) - %d개\n";
    private static final String MATCH_5_BONUS = "5개 일치, 보너스 볼 일치 (30,000,000원) - %d개\n";
    private static final String MATCH_6 = "6개 일치 (2,000,000,000원) - %d개\n";
    private static final String PROFIT_RATE_MESSAGE = "총 수익률은 %.1f%%입니다.\n";

    public void printPurchaseResult(List<Lotto> lottos) {
        System.out.printf(PURCHASE_MESSAGE, lottos.size());
        lottos.forEach(lotto -> System.out.println(lotto.getNumbers()));
    }

    public void printStatistics(LottoResult lottoResult, double profitRate) {
        System.out.println(STATISTICS_HEADER);
        printRankStatistics(lottoResult);
        System.out.printf(PROFIT_RATE_MESSAGE, profitRate);
    }

    private void printRankStatistics(LottoResult lottoResult) {
        System.out.printf(MATCH_3, lottoResult.getCount(Rank.FIFTH));
        System.out.printf(MATCH_4, lottoResult.getCount(Rank.FOURTH));
        System.out.printf(MATCH_5, lottoResult.getCount(Rank.THIRD));
        System.out.printf(MATCH_5_BONUS, lottoResult.getCount(Rank.SECOND));
        System.out.printf(MATCH_6, lottoResult.getCount(Rank.FIRST));
    }
}


