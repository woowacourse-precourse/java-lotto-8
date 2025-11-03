package lotto.io;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

import lotto.Lotto;
import lotto.type.Rank;

public final class OutputFormatter {
    public void printPurchased(List<Lotto> tickets) {
        System.out.println();
        System.out.println(tickets.size() + "개를 구매했습니다.");
        for (Lotto t : tickets) {
            System.out.println(formatTicket(t) + " "); // 줄 끝 공백 유지
        }
    }

    public void printStatistics(Map<Rank, Long> tally, String yieldPercent) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        printLine(tally, Rank.FIFTH);
        printLine(tally, Rank.FOURTH);
        printLine(tally, Rank.THIRD);
        printLine(tally, Rank.SECOND);
        printLine(tally, Rank.FIRST);
        System.out.println("총 수익률은 " + yieldPercent + "입니다.");
    }

    private void printLine(Map<Rank, Long> tally, Rank rank) {
        long cnt = tally.getOrDefault(rank, 0L);
        System.out.println(rank.label() + " - " + cnt + "개");
    }

    private String formatTicket(Lotto t) {
        List<Integer> nums = t.getNumbers().stream().sorted(Comparator.naturalOrder()).toList();
        return nums.toString();
    }
}
