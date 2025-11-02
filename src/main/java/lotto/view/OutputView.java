package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;

public class OutputView {

    public void printPurchaseCount(int count) {
        System.out.println(); // 구입 금액 입력 후 한 줄 띄움 (유지)
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.toString());
        }
        System.out.println(); // <-- 로또 출력 후 한 줄 띄움 (이 줄을 추가!)
    }

    public void printStatistics(Map<Rank, Integer> statistics) {
        System.out.println("당첨 통계");
        System.out.println("---");

        System.out.println(String.format("3개 일치 (%,d원) - %d개",
                Rank.FIFTH.getPrize(), statistics.get(Rank.FIFTH)));

        System.out.println(String.format("4개 일치 (%,d원) - %d개",
                Rank.FOURTH.getPrize(), statistics.get(Rank.FOURTH)));

        System.out.println(String.format("5개 일치 (%,d원) - %d개",
                Rank.THIRD.getPrize(), statistics.get(Rank.THIRD)));

        System.out.println(String.format("5개 일치, 보너스 볼 일치 (%,d원) - %d개",
                Rank.SECOND.getPrize(), statistics.get(Rank.SECOND)));

        System.out.println(String.format("6개 일치 (%,d원) - %d개",
                Rank.FIRST.getPrize(), statistics.get(Rank.FIRST)));
    }

    public void printProfitRate(double profitRate) {
        DecimalFormat df = new DecimalFormat("#,##0.0");
        System.out.println(String.format("총 수익률은 %s%%입니다.", df.format(profitRate)));
    }
}