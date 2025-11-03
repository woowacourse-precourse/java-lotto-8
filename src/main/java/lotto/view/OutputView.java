package lotto.view;

import java.util.List;
import java.util.Map; // import
import lotto.Lotto;
import lotto.domain.LottoResult; // import
import lotto.domain.Rank; // import

public class OutputView {
    // ... (printLottoCount, printLottos) ...
    public void printLottoCount(int count) {
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        lottos.forEach(lotto -> System.out.println(lotto.getSortedNumbers()));
    }

    /**
     * 당첨 통계를 5등부터 1등 순으로 출력합니다.
     *
     * @param result 당첨 통계 결과 객체
     */
    public void printStatistics(LottoResult result) {
        System.out.println("\n당첨 통계\n---");

        Map<Rank, Integer> rankCounts = result.getRankCounts();

        // 5등부터 1등 순서로 출력
        for (Rank rank : Rank.getDisplayRanks()) {
            int count = rankCounts.getOrDefault(rank, 0);
            System.out.printf("%s (%s원) - %d개\n",
                    rank.getDescription(),
                    rank.getFormattedPrizeMoney(),
                    count);
        }
    }

    /**
     * 총 수익률을 소수점 둘째 자리에서 반올림하여 출력합니다.
     *
     * @param rate 계산된 수익률
     */
    public void printProfitRate(double rate) {
        // "총 수익률은 62.5%입니다." 형식으로 출력 (소수점 첫째 자리)
        System.out.printf("총 수익률은 %,.1f%%입니다.\n", rate);
    }
}