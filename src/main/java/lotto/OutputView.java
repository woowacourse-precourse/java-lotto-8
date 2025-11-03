package lotto;

import java.text.NumberFormat;
import java.util.List;
import java.util.Map;

public class OutputView {

    public void printLottoList(List<Lotto> lottos) {
        System.out.printf("%d개를 구매했습니다.%n", lottos.size());
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printStatistics(Map<Rank, Integer> results, int money) {
        System.out.println("당첨 통계");
        System.out.println("---------");

        for (Rank rank : Rank.values()) {
            if (rank == Rank.NONE) continue; // NONE 제외
            int count = results.getOrDefault(rank, 0);
            String prize = NumberFormat.getInstance().format(rank.getPrize());
            String bonus = rank == Rank.SECOND ? ", 보너스 볼 일치" : "";

            System.out.printf("%d개 일치%s (%s원) - %d개%n",
                    rank.getMatchCount(), bonus, prize, count);
        }

        int totalPrize = results.entrySet().stream()
                .mapToInt(e -> e.getKey().getPrize() * e.getValue())
                .sum();
        double yield = (double) totalPrize / money * 100;
        System.out.printf("총 수익률은 %.1f%%입니다.%n", yield);
    }
}
