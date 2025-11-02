package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public class OutputView {
    public void printIssuedLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.toString());
        }
    }

    public void printStatistics(LottoResult result) {
        System.out.println("\n당첨 통계\n---");
        Map<Rank, Integer> stats = result.getStatistics();

        // 요구사항의 출력 순서 (5등 -> 1등)
        printRankLine(Rank.FIFTH, stats.get(Rank.FIFTH));
        printRankLine(Rank.FOURTH, stats.get(Rank.FOURTH));
        printRankLine(Rank.THIRD, stats.get(Rank.THIRD));
        printRankLine(Rank.SECOND, stats.get(Rank.SECOND));
        printRankLine(Rank.FIRST, stats.get(Rank.FIRST));
    }

    private void printRankLine(Rank rank, int count) {
        // ex: 3개 일치 (5,000원) - 1개
        System.out.printf("%s (%,d원) - %d개\n",
                rank.getDescription(),
                rank.getPrizeMoney(),
                count);
    }

    public void printProfitRate(double profitRate) {
        // 소수점 둘째 자리에서 반올림하여 첫째 자리까지 출력
        System.out.printf("총 수익률은 %.1f%%입니다.\n", profitRate);
    }

    public void printError(String message) {
        System.out.println(message);
    }
}
}
