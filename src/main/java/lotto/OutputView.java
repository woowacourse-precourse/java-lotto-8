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
        for (Rank rank : Rank.values()) {
            int count = results.getOrDefault(rank, 0);
            System.out.printf("%d개 일치 (%s원) - %d개%n", rank.getMatchCount(), String.format("%,d", rank.getPrize()),
                    count);
        }
    }
}
