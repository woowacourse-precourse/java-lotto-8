package lotto.view;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Rank;

public class OutputView {

    public void printLottoCount(int count) {
        System.out.printf("\n%d개를 구매했습니다.\n", count);
    }

    public void printLottos(Lottos lottos) {
        for (Lotto lotto : lottos.getLottos()) {
            String numbers = lotto.getNumbers().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));
            System.out.println("[" + numbers + "]");
        }
    }

    public void printStatistics(Map<Rank, Integer> statistics) {
        System.out.println("\n당첨 통계");
        System.out.println("---");
        DecimalFormat prizeFormat = new DecimalFormat("###,###");

        Arrays.stream(Rank.values())
                .filter(rank -> rank != Rank.MISS)
                .sorted(Comparator.comparingInt(Rank::getPrize))
                .forEach(rank -> printRank(rank, statistics, prizeFormat));
    }

    private void printRank(Rank rank, Map<Rank, Integer> statistics, DecimalFormat formatter) {
        System.out.printf("%s (%s원) - %d개\n",
                rank.getDescription(),
                formatter.format(rank.getPrize()),
                statistics.getOrDefault(rank, 0));
    }

    public void printProfitRate(double profitRate) {
        System.out.printf("총 수익률은 %.1f%%입니다.\n", profitRate);
    }

    public void printErrorMessage(String message) {
        System.out.println(message);
    }
}