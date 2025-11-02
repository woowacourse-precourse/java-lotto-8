package lotto;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OutputView {

    public static void printPurchaseLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        StringBuilder output = new StringBuilder();
        for (Lotto lotto : lottos) {
            output.append('[');
            String result = lotto.getNumbers().stream()
                    .sorted()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));
            output.append(result);
            output.append(']');
            output.append('\n');
        }
        System.out.println(output);
    }

    public static void printLottosResult(Map<Rank, Integer> results) {
        System.out.println("당첨 통계");
        System.out.println("---");
        StringBuilder output = new StringBuilder();
        for (Rank rank : Rank.values()) {
            int count = results.getOrDefault(rank, 0);
            output.append(rank.getMatchCount()).append("개 일치");
            if (rank == Rank.SECOND) {
                output.append(", 보너스 볼 일치");
            }
            output.append(" (").append(String.format("%,d", rank.getPrize())).append("원)");
            output.append(" - ").append(count).append("개");
            output.append('\n');
        }
        System.out.println(output);
    }

    public static void printYield(double yield) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", yield);
    }
}
