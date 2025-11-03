package lotto;

import java.text.NumberFormat;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OutputView {
    private static final String ERROR_PREFIX = "[ERROR] ";

    static void printErrorMessage(String message) {
        System.out.println(ERROR_PREFIX + message);
    }

    static void printPurchaseCount(int count) {
        System.out.printf(OutputMessage.PURCHASE_COUNT_FORMAT.getMessage(), count);
    }

    static void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            String lottoNumbers = lotto.getNumbers().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));
            System.out.printf((OutputMessage.LOTTO_NUMBERS_FORMAT.getMessage()) + "%n", lottoNumbers);
        }
    }

    static void printStatisticsHeader() {
        System.out.println(OutputMessage.STATISTICS_HEADER.getMessage());
    }

    static void printStatistics(Map<Rank, Integer> results) {
        NumberFormat formatter = NumberFormat.getInstance();

        for (Rank rank : Rank.values()) {
            if (rank == Rank.NONE) {
                continue;
            }
            System.out.printf(OutputMessage.STATISTICS_RESULT_FORMAT.getMessage(),
                    rank.getDescription(),
                    formatter.format(rank.getPrize()),
                    results.getOrDefault(rank, 0)
            );
        }
    }

    static void printProfitRate(double profitRate) {
        System.out.printf(OutputMessage.PROFIT_RATE_FORMAT.getMessage(), profitRate);
    }
}
