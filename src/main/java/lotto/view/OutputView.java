package lotto.view;
import java.util.List;
import java.util.Map;

import lotto.domain.Lotto;
import lotto.domain.Rank;

public class OutputView {

    public void printLottoCount(int count) {
        System.out.printf("%d개를 구매했습니다.%n", count);
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
        System.out.println();
    }

    public void printStatistics(Map<Rank, Integer> results) {
        System.out.println("당첨 통계");
        System.out.println("---");

        
        System.out.printf("3개 일치 (%,d원) - %d개%n",
                Rank.FIFTH.getPrizeMoney(), results.get(Rank.FIFTH));
                
        System.out.printf("4개 일치 (%,d원) - %d개%n",
                Rank.FOURTH.getPrizeMoney(), results.get(Rank.FOURTH));
                
        System.out.printf("5개 일치 (%,d원) - %d개%n",
                Rank.THIRD.getPrizeMoney(), results.get(Rank.THIRD));
                
        System.out.printf("5개 일치, 보너스 볼 일치 (%,d원) - %d개%n",
                Rank.SECOND.getPrizeMoney(), results.get(Rank.SECOND));
                
        System.out.printf("6개 일치 (%,d원) - %d개%n",
                Rank.FIRST.getPrizeMoney(), results.get(Rank.FIRST));
    }

    public void printProfitRate(double profitRate) {
        System.out.printf("총 수익률은 %,.1f%%입니다.%n", profitRate);
    }

    public void printError(String message) {
        System.out.println(message);
    }
}