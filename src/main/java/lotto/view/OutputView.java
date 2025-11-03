package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public final class OutputView {

    private OutputView() { }

    public static void printPurchaseResult(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
        System.out.println();
    }

    public static void printStatistics(Map<Rank, Integer> tally, String profitRate) {
        System.out.println("당첨 통계");
        System.out.println("---");
        // 순서 고정 출력 (예시와 동일한 라벨/순서)
        System.out.println(formatLine("3개 일치 (5,000원) - ", tally.getOrDefault(Rank.FIFTH, 0)));
        System.out.println(formatLine("4개 일치 (50,000원) - ", tally.getOrDefault(Rank.FOURTH, 0)));
        System.out.println(formatLine("5개 일치 (1,500,000원) - ", tally.getOrDefault(Rank.THIRD, 0)));
        System.out.println(formatLine("5개 일치, 보너스 볼 일치 (30,000,000원) - ", tally.getOrDefault(Rank.SECOND, 0)));
        System.out.println(formatLine("6개 일치 (2,000,000,000원) - ", tally.getOrDefault(Rank.FIRST, 0)));
        System.out.println("총 수익률은 " + profitRate + "입니다.");
    }

    private static String formatLine(String label, int count) {
        return label + count + "개";
    }
}
