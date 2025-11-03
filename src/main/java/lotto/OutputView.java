package lotto;

import java.util.List;
import java.util.Map;

import lotto.Lotto;

public class OutputView {
    public void printLottos(List<Lotto> lottos) {
        System.out.println("");
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers()); // 로또 번호 리스트 출력
        }
        System.out.println();
    }

    public void printStatistics(Map<Rank, Integer> results) {
        System.out.println("당첨 통계");
        System.out.println("---");
        for (Rank rank : Rank.values()) {
            if (rank == Rank.MISS) continue;
            String bonusMessage = rank == Rank.SECOND ? ", 보너스 볼 일치" : "";
            System.out.printf("%d개 일치%s (%s원) - %d개%n",
                    rank.getMatchCount(),
                    bonusMessage,
                    String.format("%,d", rank.getPrize()),
                    results.getOrDefault(rank, 0));
        }
    }

    public void printProfitRate(double profitRate) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", profitRate);
    }
}
