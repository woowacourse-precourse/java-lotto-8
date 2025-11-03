package lotto.view;

import lotto.Lotto;
import lotto.Rank;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;

public class OutputView {

    public void printLottoCount(int count) {
        System.out.println("\n" + count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto); // Lotto의 toString() 호출
        }
    }

    public void printStatistics(Map<Rank, Integer> results) {
        System.out.println("\n당첨 통계\n---");

        System.out.printf("3개 일치 (%,d원) - %d개\n",
                Rank.FIFTH.getPrize(), results.getOrDefault(Rank.FIFTH, 0));
        System.out.printf("4개 일치 (%,d원) - %d개\n",
                Rank.FOURTH.getPrize(), results.getOrDefault(Rank.FOURTH, 0));
        System.out.printf("5개 일치 (%,d원) - %d개\n",
                Rank.THIRD.getPrize(), results.getOrDefault(Rank.THIRD, 0));
        System.out.printf("5개 일치, 보너스 볼 일치 (%,d원) - %d개\n",
                Rank.SECOND.getPrize(), results.getOrDefault(Rank.SECOND, 0));
        System.out.printf("6개 일치 (%,d원) - %d개\n",
                Rank.FIRST.getPrize(), results.getOrDefault(Rank.FIRST, 0));
    }

    public void printProfitRate(double profitRate) {
        DecimalFormat df = new DecimalFormat("#,##0.0");
        System.out.printf("총 수익률은 %s%%입니다.\n", df.format(profitRate));
    }

    public void printErrorMessage(String message) {
        System.out.println(message);
    }
}