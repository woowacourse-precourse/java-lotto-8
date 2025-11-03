package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.service.Result;

import java.util.List;
import java.util.Map;

public class OutputView {
    private OutputView() {}

    public static void printIssued(List<Lotto> tickets) {
        System.out.println();
        System.out.println(tickets.size() + "개를 구매했습니다.");
        for (Lotto t : tickets) {
            System.out.println(t.numbers());
        }
        System.out.println();
    }

    public static void printStats(Result result, double yieldRate) {
        System.out.println("당첨 통계");
        System.out.println("---");
        Map<Rank, Integer> counts = result.counts();
        System.out.printf("3개 일치 (5,000원) - %d개%n", counts.getOrDefault(Rank.FIFTH, 0));
        System.out.printf("4개 일치 (50,000원) - %d개%n", counts.getOrDefault(Rank.FOURTH, 0));
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", counts.getOrDefault(Rank.THIRD, 0));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", counts.getOrDefault(Rank.SECOND, 0));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", counts.getOrDefault(Rank.FIRST, 0));
        System.out.printf("총 수익률은 %.1f%%입니다.%n", round1(yieldRate));
    }

    private static double round1(double rate) {
        return Math.round(rate * 10.0) / 10.0;
    }
}

