package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

public class OutputView {

    private static final String PURCHASE_COUNT_MESSAGE_FORMAT = "\n%d개를 구매했습니다.";
    private static final String STATISTICS_HEADER = "\n당첨 통계";
    private static final String STATISTICS_DIVIDER = "---";
    private static final String STATISTICS_RESULT_FORMAT = "%s - %d개";
    private static final String RETURN_RATE_MESSAGE_FORMAT = "총 수익률은 %.1f%%입니다.\n";


    public void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println(String.format(PURCHASE_COUNT_MESSAGE_FORMAT, lottos.size()));
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public void printStatistics(LottoResult result, int purchaseAmount) {
        System.out.println(STATISTICS_HEADER);
        System.out.println(STATISTICS_DIVIDER);

        Map<Rank, Integer> statistics = result.getStatistics();

        for (Rank rank : Rank.getRanksForStatistics()) {
            System.out.println(
                    String.format(STATISTICS_RESULT_FORMAT, rank.getDescription(), statistics.get(rank))
            );
        }

        double returnRate = result.calculateReturnRate(purchaseAmount);
        System.out.printf(RETURN_RATE_MESSAGE_FORMAT, returnRate);
    }

    public void printErrorMessage(String message) {
        System.out.println(message);
    }
}