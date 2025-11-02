package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

import java.text.DecimalFormat;
import java.util.Comparator;
import java.util.List;

public class OutputView {

    public static void printPurchaseCount(int count) {
        System.out.printf("\n%d개를 구매했습니다.\n", count);
    }

    public static void printLottos(List<Lotto> lottos) {
        lottos.forEach(lotto -> System.out.println(lotto.getNumbers()));
    }

    public static void printStatistics(LottoResult result) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        result.getStatistics().keySet().stream()
                .sorted(Comparator.comparing(Rank::getMatchCount).reversed()
                        .thenComparing(Rank::isMatchBonus))
                .forEach(rank -> printRankResult(rank, result.getStatistics().getOrDefault(rank, 0)));

        printYield(result.calculateYield());
    }

    private static void printRankResult(Rank rank, int count) {
        DecimalFormat formatter = new DecimalFormat("###,###");

        String bonusMatchText = rank.isMatchBonus() ? ", 보너스 볼 일치" : "";
        String format = String.format("%d개 일치%s (%s원) - %d개",
                rank.getMatchCount(),
                bonusMatchText,
                formatter.format(rank.getPrizeMoney()),
                count);

        System.out.println(format);
    }

    private static void printYield(double yield) {
        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        System.out.printf("총 수익률은 %s%%입니다.\n", decimalFormat.format(yield));
    }
}
