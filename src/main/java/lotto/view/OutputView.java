package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoMatchResult;
import lotto.model.LottoRank;
import lotto.model.LottoStatistics;

import java.util.Comparator;
import java.util.List;

public class OutputView {
    public void printLottoCount(int count) {
        System.out.println("\n" + count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printResult(LottoStatistics statistic) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        LottoRank[] ranks = {LottoRank.FIFTH, LottoRank.FOURTH, LottoRank.THIRD, LottoRank.SECOND, LottoRank.FIRST};

        for (LottoRank rank : ranks) {
            int count = statistic.getCount(rank);
            String bonus = "";
            if (rank.getMatchBonus()){
                bonus = ", 보너스 볼 일치";
            }
            System.out.printf("%d개 일치%s (%,d원) - %d개%n",
                    rank.getMatchCount(), bonus, rank.getPrize(), count);
        }
    }

    public void printProfitRate(double profitRate) {
        System.out.printf("총 수익률은 %.1f%%입니다.", profitRate);
    }
}
