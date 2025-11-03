package lotto.view;

import lotto.model.Rank;
import lotto.model.Statistics;
import java.util.Map;

public class OutputView {

    public void printPurchaseAmount(int amount) {
        int count = amount / 1000;
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(java.util.List<lotto.model.Lotto> lottos) {
        for (lotto.model.Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printStatistics(Statistics statistics) {
        System.out.println("당첨 통계");
        System.out.println("---");

        Map<Rank, Integer> result = statistics.getResult();
        for (Rank rank : Rank.values()) {
            if (rank == Rank.NONE) {
                continue;
            }
            printRank(rank, result.getOrDefault(rank, 0));
        }

        double profitRate = statistics.calculateProfitRate();
        System.out.printf("총 수익률은 %.1f%%입니다.%n", profitRate);
    }

    private void printRank(Rank rank, int count) {
        StringBuilder sb = new StringBuilder();
        sb.append(rank.getMatchCount()).append("개 일치");

        if (rank.hasBonus()) {
            sb.append(", 보너스 볼 일치");
        }

        sb.append(String.format(" (%s원) - %d개", String.format("%,d", rank.getPrize()), count));
        System.out.println(sb);
    }
}