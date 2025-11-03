package lotto.view;

import lotto.domain.Rank;
import lotto.dto.LottosResult;
import lotto.dto.StatisticsResult;

public final class OutputView {

    private static final String ERROR_MESSAGE_PREFIX = "[ERROR] ";
    private static final String NEW_LINE = System.lineSeparator();

    private OutputView() {
    }

    public static void showPurchasedLottos(int lottoQuantity, LottosResult lottosResult) {
        showMessage(NEW_LINE + lottoQuantity + "개를 구매했습니다.");
        lottosResult.purchasedLottos()
                .forEach(lottoResult -> showMessage(lottoResult.numbers()));
    }

    public static void showStatistics(StatisticsResult statisticsResult) {
        showMessage(NEW_LINE + "당첨 통계" + NEW_LINE + "---");
        for (Rank rank : RankFormatter.orderedRanks()) {
            showMessage(RankFormatter.formatLine(rank, statisticsResult.matchingCounts().get(rank)));
        }
        showMessage("총 수익률은 %,.1f%%입니다.".formatted(statisticsResult.profit()));
    }

    public static void showError(String message) {
        showMessage(ERROR_MESSAGE_PREFIX + message);
    }

    private static <T> void showMessage(T message) {
        System.out.println(message);
    }
}
