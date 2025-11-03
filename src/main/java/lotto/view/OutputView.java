package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.service.LottoGameResult;

import java.util.List;
import java.util.Map;

public final class OutputView {

    private OutputView() {
    }

    public static void printPurchase(final List<Lotto> tickets) {
        System.out.println();
        System.out.println(LottoOutputFormatter.formatPurchaseCount(tickets.size()));
        for (Lotto ticket : tickets) {
            System.out.println(LottoOutputFormatter.formatLottoNumbers(ticket));
        }
        System.out.println();
    }

    public static void printStatistics(final LottoGameResult result) {
        Map<Rank, Integer> counts = result.counts();

        for (String line : LottoOutputFormatter.formatStatisticsHeader()) {
            System.out.println(line);
        }
        for (String line : LottoOutputFormatter.formatStatisticsBody(counts)) {
            System.out.println(line);
        }
        System.out.println(LottoOutputFormatter.formatYield(result.yield()));
    }

    public static void printError(final String message) {
        if (message.startsWith("[ERROR]")) {
            System.out.println(message);
            return;
        }
        System.out.println("[ERROR] " + message);
    }
}
