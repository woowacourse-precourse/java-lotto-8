package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoRank;

import java.util.ArrayList;
import java.util.Map;

public class OutputView {

    public void printAmount(int amount) {
        System.out.println(amount + "개를 구매했습니다.");
    }

    public void printLottos(ArrayList<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers().toString());
        }
    }

    public void printStatistics(Map<LottoRank, Long> stats, double profitRate) {
        System.out.println("당첨 통계");
        System.out.println("---");

        printRankResult(LottoRank.FIFTH, stats);
        printRankResult(LottoRank.FOURTH, stats);
        printRankResult(LottoRank.THIRD, stats);
        printRankResult(LottoRank.SECOND, stats);
        printRankResult(LottoRank.FIRST, stats);

        System.out.printf("총 수익률은 %.1f%%입니다.\n", profitRate);
    }

    private void printRankResult(LottoRank rank, Map<LottoRank, Long> stats) {
        long count = stats.getOrDefault(rank, 0L);
        String bonusText = "";

        if (rank == LottoRank.SECOND) {
            bonusText = ", 보너스 볼 일치";
        }

        System.out.printf("%d개 일치%s (%s원) - %d개\n",
                rank.getMatchCount(),
                bonusText,
                String.format("%,d", rank.getPrize()),
                count
        );
    }

    public void printError(String message) {
        System.out.println(message);
    }
}
