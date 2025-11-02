package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoRank;
import lotto.model.LottoResult;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Output {
    public static void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            List<Integer> sorted = lotto.getNumbers().stream()
                    .sorted(Comparator.naturalOrder())
                    .collect(Collectors.toList());

            System.out.println(sorted);
        }
    }

    public static void printStatistics(LottoResult stats) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        Map<LottoRank, Integer> ranks = stats.getRankCount();
        System.out.printf("3개 일치 (5,000원) - %d개%n", ranks.getOrDefault(LottoRank.FIFTH, 0));
        System.out.printf("4개 일치 (50,000원) - %d개%n", ranks.getOrDefault(LottoRank.FOURTH, 0));
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", ranks.getOrDefault(LottoRank.THIRD, 0));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n",
                ranks.getOrDefault(LottoRank.SECOND, 0));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n",
                ranks.getOrDefault(LottoRank.FIRST, 0));

        System.out.printf("총 수익률은 %.1f%%입니다.%n", stats.getProfitRate());
    }
}
