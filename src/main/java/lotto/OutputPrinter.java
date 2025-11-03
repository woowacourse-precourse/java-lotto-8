package lotto;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OutputPrinter {
    public static void printLottoCount(int count) {
        System.out.printf("\n%d개를 구매했습니다.\n", count);
    }

    public static void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(formatLottoNumbers(lotto.getNumbers()));
        }
    }

    private static String formatLottoNumbers(List<Integer> numbers) {
        List<Integer> sortedNumbers = numbers.stream()
                .sorted()
                .collect(Collectors.toList());
        return sortedNumbers.toString();
    }

    public static void printStatisticsHeader() {
        System.out.println("\n당첨 통계\n---");
    }

    public static void printStatistics(Map<Rank, Integer> statistics) {
        for (Rank rank : Rank.values()) {
            if (rank == Rank.NONE) continue;

            System.out.printf("%s - %d개\n",
                    rank.getDescription(),
                    statistics.getOrDefault(rank, 0)
            );
        }
    }

    public static void printProfitRate(double profitRate) {
        System.out.printf("총 수익률은 %.1f%%입니다.\n", profitRate);
    }
}
