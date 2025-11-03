package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.Result;

import java.util.List;
import java.util.Map;

public class OutputView {

    public static void printIssued(List<Lotto> tickets) {
        System.out.println("\n" + tickets.size() + "개를 구매했습니다.");
        for (Lotto t : tickets) System.out.println(t.numbers().stream().sorted().toList());
    }

    public static void printStatistics(Result result) {
        System.out.println("\n당첨 통계");
        System.out.println("---");
        Map<Rank,Integer> c = result.counts();
        print("3개 일치 (5,000원) - %d개", c.get(Rank.FIFTH));
        print("4개 일치 (50,000원) - %d개", c.get(Rank.FOURTH));
        print("5개 일치 (1,500,000원) - %d개", c.get(Rank.THIRD));
        print("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개", c.get(Rank.SECOND));
        print("6개 일치 (2,000,000,000원) - %d개", c.get(Rank.FIRST));
    }

    public static void printYield(String percent) {
        System.out.println("총 수익률은 " + percent + "입니다.");
    }

    public static void printError(String msg) {
        System.out.println(msg.startsWith("[ERROR]") ? msg : "[ERROR] " + msg);
    }

    private static void print(String fmt, int n) {
        System.out.println(String.format(fmt, n));
    }
}
