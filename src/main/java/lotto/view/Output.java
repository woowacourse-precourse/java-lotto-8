package lotto.view;

import lotto.dto.LottoDto;
import lotto.model.LottoRank;
import lotto.model.LottoResult;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Output {
    public static void printPurchasedLottos(List<LottoDto> tickets) {
        System.out.println("\n" + tickets.size() + "개를 구매했습니다.");
        tickets.stream()
                .map(LottoDto::numbers)
                .map(numbers -> numbers.stream()
                        .sorted(Comparator.naturalOrder())
                        .collect(Collectors.toList()))
                .forEach(System.out::println);
    }

    public static void printStatistics(LottoResult stats) {
        System.out.println("\n당첨 통계\n---");
        Map<LottoRank, Integer> ranks = stats.getRankCount();

        printResultLine(LottoRank.FIFTH, ranks.getOrDefault(LottoRank.FIFTH, 0));
        printResultLine(LottoRank.FOURTH, ranks.getOrDefault(LottoRank.FOURTH, 0));
        printResultLine(LottoRank.THIRD, ranks.getOrDefault(LottoRank.THIRD, 0));
        printResultLine(LottoRank.SECOND, ranks.getOrDefault(LottoRank.SECOND, 0));
        printResultLine(LottoRank.FIRST, ranks.getOrDefault(LottoRank.FIRST, 0));

        printProfitRate(stats.getProfitRate());
    }

    private static void printResultLine(LottoRank rank, int count) {
        if (rank == LottoRank.MISS) return;
        String bonusSuffix = "";
        if (rank == LottoRank.SECOND) {
            bonusSuffix = ", 보너스 볼 일치";
        }

        System.out.printf(
                "%d개 일치%s (%s원) - %d개%n",
                rank.getMatchCount(),
                bonusSuffix,
                String.format("%,d", rank.getPrize()),
                count
        );
    }

    private static void printProfitRate(double profitRate) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", profitRate);
    }
}
