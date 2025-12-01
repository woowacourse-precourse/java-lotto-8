package controller;

import lotto.Lotto;
import service.Rank;

import java.util.List;
import java.util.Map;

public class OutputHandler {

    public void printLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        lottos.forEach(lotto -> System.out.println(lotto.getNumbers()));
    }

    public void printResults(Map<Rank, Long> results) {
        System.out.println("당첨 통계");
        System.out.println("---");
        for (Rank rank : Rank.values()) {
            if (rank == Rank.FAIL) continue;
            System.out.printf("%d개 일치%s (%,d원) - %d개%n", rank.getMatch(), rank == Rank.SECOND ? ", 보너스 볼 일치" : "", rank.getMoney(), results.getOrDefault(rank, 0L));
        }
    }

    public void printProfitRate(double rate) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", rate);
    }
}
