package view;

import domain.Lotto;
import domain.Rank;
import domain.Result;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class OutputView {

    public static void printPurchased(List<Lotto> tickets) {
        System.out.println(tickets.size() + "개를 구매했습니다.");
        for (Lotto t : tickets) System.out.println(t.getNumbers());
    }

    public static void printStatistics(Result result) {
        System.out.println("당첨 통계");
        System.out.println("---");
        Map<Rank,Integer> c = result.getCounts();
        System.out.printf("3개 일치 (5,000원) - %d개%n", c.getOrDefault(Rank.THREE, 0));
        System.out.printf("4개 일치 (50,000원) - %d개%n", c.getOrDefault(Rank.FOUR, 0));
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", c.getOrDefault(Rank.FIVE, 0));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", c.getOrDefault(Rank.FIVE_BONUS, 0));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", c.getOrDefault(Rank.SIX, 0));
    }

    public static void printYield(Result result) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", result.getYieldPercent());
    }
}
