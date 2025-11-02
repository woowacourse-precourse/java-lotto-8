package lotto.view;

import java.util.EnumMap;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.LottoResults;

public final class OutputView {

    private static final String PURCHASED_COUNT_MESSAGE = "%d개를 구매했습니다.";
    private static final String STATISTICS_HEADER = "당첨 통계\n---";
    private static final String YIELD_MESSAGE = "총 수익률은 %.1f%%입니다.%n";

    public void printPurchasedCount(int count) {
        System.out.printf(PURCHASED_COUNT_MESSAGE + "%n", count);
    }

    public void printPurchasedLotto(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printStatistics() {
        System.out.println(STATISTICS_HEADER);
    }

    public void printStatisticsResults(LottoResults results) {
        EnumMap<LottoRank, Integer> countByRank = results.countByRank();
        for (LottoRank rank : LottoRank.values()) {
            System.out.printf("%s (%,d원) - %d개%n",
                    rank.getDescription(),
                    rank.getPrice(),
                    countByRank.getOrDefault(rank, 0));
        }
    }

    public void printYields(double yield) {
        System.out.printf(YIELD_MESSAGE, yield);
    }

    public void printEmptyLine() {
        System.out.println();
    }

    public void printError(String errorMessage) {
        System.out.println(errorMessage);
    }
}
