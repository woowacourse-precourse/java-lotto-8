package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Rank;
import lotto.domain.WinningResult;

public class OutputView {
    private static final String LOTTO_PRINT_MESSAGE = "\n%d개를 구매했습니다.";
    private static final String WINNING_RESULT_HEADER = "\n당첨 통계\n---";
    private static final String RANK_FORMAT = "%s (%s원) - %d개";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.";

    public void printLottos(Lottos lottos) {
        System.out.println(String.format(LOTTO_PRINT_MESSAGE, lottos.getCount()));
        for (Lotto lotto : lottos.getLottos()) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printWinningResult(WinningResult result, int purchaseAmount) {
        System.out.println(WINNING_RESULT_HEADER);

        System.out.println(formatRank(Rank.FIFTH, result));
        System.out.println(formatRank(Rank.FOURTH, result));
        System.out.println(formatRank(Rank.THIRD, result));
        System.out.println(formatRank(Rank.SECOND, result));
        System.out.println(formatRank(Rank.FIRST, result));

        double profitRate = result.calculateProfitRate(purchaseAmount);
        System.out.println(String.format(PROFIT_RATE_FORMAT, profitRate));
    }

    private String formatRank(Rank rank, WinningResult result) {
        return String.format(RANK_FORMAT,
                rank.getMessage(),
                String.format("%,d", rank.getPrize()),
                result.getCount(rank));
    }
}
