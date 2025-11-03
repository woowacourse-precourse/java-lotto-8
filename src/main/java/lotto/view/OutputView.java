package lotto.view;

import lotto.domain.*;

import java.text.DecimalFormat;
import java.util.Map;

public class OutputView {

    private static final String STATISTICS_HEADER = "\n당첨 통계\n---";
    private static final String PROFIT_RATE_MESSAGE = "총 수익률은 %.1f%%입니다.";
    private static final String ERROR_PREFIX = "[ERROR] ";

    public void printLottoCount(Lottos lottos) {
        System.out.println();
        System.out.println(lottos.getCount() + "개를 구매했습니다.");
    }

    public void printLottos(Lottos lottos) {
        for (Lotto lotto : lottos.getLottos()) {
            System.out.println(lotto.getNumbers());
        }
        System.out.println();
    }

    public void printStatistics(Statistics statistics) {
        System.out.println(STATISTICS_HEADER);
        Map<Rank, Integer> result = statistics.getResult();

        printRankResult(Rank.FIFTH, result);
        printRankResult(Rank.FOURTH, result);
        printRankResult(Rank.THIRD, result);
        printRankResult(Rank.SECOND, result);
        printRankResult(Rank.FIRST, result);
    }

    private void printRankResult(Rank rank, Map<Rank, Integer> result) {
        System.out.println(formatRankMessage(rank) + " - " + result.get(rank) + "개");
    }

    private String formatRankMessage(Rank rank) {
        DecimalFormat formatter = new DecimalFormat("#,###");
        String prize = formatter.format(rank.getPrizeMoney());
        String message = "%d개 일치 (%s원)";

        if (rank == Rank.SECOND) {
            message = "%d개 일치, 보너스 볼 일치 (%s원)";
        }

        return String.format(message, rank.getMatchCount(), prize);
    }

    public void printProfitRate(Statistics statistics, PurchaseAmount purchaseAmount) {
        double rate = statistics.calculateProfitRate(purchaseAmount);

        System.out.printf(PROFIT_RATE_MESSAGE, rate);
    }

    public void printError(Exception e) {
        System.out.println(ERROR_PREFIX + e.getMessage());
    }
}
