package lotto.support;

import lotto.domain.Lotto;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public class OutputView {
    private OutputView() {}

    public static void printPurChaseCount(int count) {
        System.out.println(count + "개를 구매했습니다.");
    }

    public static void printLottos(List<Lotto> lottos) {
        for (Lotto l : lottos) {
            System.out.println(l.numbers());
        }
    }

    private static void printLine(Rank rank, int count) {
        System.out.println(rank.label() + " - " + count + "개");
    }
    public static void printStatistics(Map<Rank, Integer> stats) {
        printLine(Rank.FIFTH, stats.get(Rank.FIFTH));
        printLine(Rank.FOURTH, stats.get(Rank.FOURTH));
        printLine(Rank.THIRD, stats.get(Rank.THIRD));
        printLine(Rank.SECOND, stats.get(Rank.SECOND));
        printLine(Rank.FIRST, stats.get(Rank.FIRST));
    }

    public static void printRate(String rateStr) {
        System.out.println(rateStr);
    }
}
