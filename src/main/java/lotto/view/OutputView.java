package lotto.view;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;

public class OutputView {

    public void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            List<Integer> sortedNumbers = new ArrayList<>(lotto.getNumbers());
            Collections.sort(sortedNumbers);
            System.out.println(sortedNumbers);
        }
    }

    public void printLotteryStatistics(Map<LottoRank, Integer> statistics, double profitRate) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        LottoRank[] ranksToDisplay =
                {LottoRank.FIFTH, LottoRank.FOURTH, LottoRank.THIRD, LottoRank.SECOND, LottoRank.FIRST};

        for (LottoRank rank : ranksToDisplay) {
            int count = statistics.getOrDefault(rank, 0);
            String bonusText = "";
            if (rank.bonusMatch) {
                bonusText = ", 보너스 볼 일치";
            }

            System.out.printf("%d개 일치%s (%,d원) - %d개\n", rank.matchCount, bonusText, rank.prize, count);
        }

        System.out.printf("총 수익률은 %.1f%%입니다.\n", profitRate);
    }
}
