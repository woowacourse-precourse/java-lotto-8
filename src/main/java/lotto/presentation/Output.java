package lotto.presentation;

import java.util.List;
import java.util.Map;
import lotto.Lotto;
import lotto.domain.Rank;

public class Output {

    public static void printLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public static void printResult(Map<Rank, Long> results) {
        long totalPrize = results.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
        long totalSpent = results.values().stream().mapToLong(count -> count * 1000).sum();

        System.out.println("\n당첨 통계");
        System.out.println("---------");
        System.out.println("3개 일치 (5,000원) - " + results.get(Rank.FIFTH) + "개");
        System.out.println("4개 일치 (50,000원) - " + results.get(Rank.FOURTH) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + results.get(Rank.THIRD) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + results.get(Rank.SECOND) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + results.get(Rank.FIRST) + "개");

        System.out.println("총 수익률은 " + String.format("%.1f", (double) totalPrize / totalSpent * 100) + "%입니다.");
    }
}
