package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoMatchResult;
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

    public void printResult(LottoStatistics stats) {
        System.out.println("\n당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - " + stats.getThird() + "개");
        System.out.println("4개 일치 (50,000원) - " + stats.getFourth() + "개");
        System.out.println("5개 일치 (1,500,000원) - " + stats.getFifth() + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + stats.getFifthBonus() + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + stats.getSixth() + "개");
    }

    public void printProfitRate(double profitRate) {
        System.out.println("총 수익률은 " + profitRate + "%입니다.");
    }
}
