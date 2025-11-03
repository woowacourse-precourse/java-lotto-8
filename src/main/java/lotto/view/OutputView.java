package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.Result;

import java.util.List;
import java.util.Map;

public class OutputView {

    public static void printLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public static void printResult(Result result, double profitRate) {
        System.out.println("당첨 통계");
        System.out.println("---");

        Map<Rank, Integer> rankCountMap = result.getRankCountMap();
        for (Rank rank : Rank.values()) {
            if (rank == Rank.MISS) continue;
            System.out.printf("%s - %d개%n", rank.getDescription(), rankCountMap.getOrDefault(rank, 0));
        }

        System.out.printf("총 수익률은 %.1f%%입니다.%n", profitRate);
    }
}
