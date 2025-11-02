package lotto.view;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lotto.domain.entity.Lotto;
import lotto.domain.entity.Rank;
import lotto.domain.entity.Statistics;

public class OutputHandler {

    public static final String PURCHASE_RESULT = "개를 구매했습니다.";
    public static final String WINNING_STATISTICS = "당첨 통계";
    private static final Rank[] PRINT_ORDER = {
            Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST
    };

    public void printPurchased(int count, List<Lotto> lottos) {
        System.out.println();
        System.out.println(count + PURCHASE_RESULT);
        for (Lotto lotto : lottos) {
            System.out.println(
                    "[" +
                    lotto.getNumbers().stream()
                            .map(String::valueOf)
                            .collect(Collectors.joining(", "))
                    + "]"
            );
        }
    }

    public void printStatistics(Statistics statistics, double profitRatio) {
        System.out.println();
        System.out.println(WINNING_STATISTICS);
        System.out.println("---");

        Map<Rank, Integer> winCounts = statistics.getCounts();
        for (Rank rank : PRINT_ORDER) {
            int matchDescription = rank.getMatch();
            String prize = String.format("%,d원", rank.getPrize());
            int winCount = winCounts.getOrDefault(rank, 0);
            System.out.println(matchMessage(rank, matchDescription, prize, winCount));
        }
        System.out.printf("총 수익률은 %.1f%%입니다.%n", profitRatio);
    }

    private String matchMessage(Rank rank, int matchDescription, String prize, int winCount) {
        StringBuilder message = new StringBuilder();
        message.append(matchDescription).append("개 일치");
        if(rank.equals(Rank.SECOND)) {
            message.append(", 보너스 볼 일치");
        }
        message.append(" (").append(prize).append(") - ").append(winCount).append("개");
        return message.toString();
    }
}
