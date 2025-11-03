package lotto.view;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;
import lotto.domain.Rank;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OutputView {

    public void printMyLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
        System.out.println();
    }

    public void printStatistics(Map<Rank, Integer> rankCounts) {
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - " + rankCounts.get(Rank.FIFTH) + "개");
        System.out.println("4개 일치 (50,000원) - " + rankCounts.get(Rank.FOURTH) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + rankCounts.get(Rank.THIRD) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + rankCounts.get(Rank.SECOND) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + rankCounts.get(Rank.FIRST) + "개");
    }

    public void printProfit(double rate) {
        double roundedRate = Math.round(rate * 10) / 10.0;


        System.out.printf("총 수익률은 %,.1f%%입니다.%n", roundedRate);

    }

}
