package lotto.view;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import lotto.Lotto;
import lotto.domain.Rank;

public final class OutputView {
    public void printPurchased(List<Lotto> tickets) {
        System.out.println(tickets.size() + "개를 구매했습니다.");
        for (Lotto ticket : tickets) {
            System.out.println(formatTicket(ticket));
        }
    }

    public void printStats(Map<Rank, Integer> stats, double yieldRatio) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        printRank(stats, Rank.FIFTH);
        printRank(stats, Rank.FOURTH);
        printRank(stats, Rank.THIRD);
        printRank(stats, Rank.SECOND);
        printRank(stats, Rank.FIRST);
        System.out.println("총 수익률은 " + formatPercent(yieldRatio) + "입니다.");
    }

    public void printError(String message) {
        System.out.println(message);
    }

    private void printRank(Map<Rank, Integer> stats, Rank rank) {
        int count = stats.getOrDefault(rank, 0);
        System.out.println(rank.label() + " (" + formatMoney(rank.prize()) + ") - " + count + "개");
    }

    private String formatTicket(Lotto ticket) {
        StringBuilder sb = new StringBuilder("[");
        List<Integer> nums = ticket.numbers();
        for (int i = 0; i < nums.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(nums.get(i));
        }
        sb.append("]");
        return sb.toString();
    }

    private String formatMoney(long amount) {
        NumberFormat nf = NumberFormat.getInstance(Locale.KOREA);
        return nf.format(amount) + "원";
    }

    private String formatPercent(double ratio) {
        // ratio가 0.625면 62.5% 출력, 천 단위 콤마 포함
        DecimalFormat df = new DecimalFormat("#,##0.0'%'");
        return df.format(ratio * 100.0);
    }
}


