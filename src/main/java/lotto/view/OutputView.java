package lotto.view;

import java.text.DecimalFormat;
import lotto.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Rank;
import lotto.domain.Result;

public class OutputView {

    private static final DecimalFormat RATE_FORMAT = new DecimalFormat("0.0");

    public void printResult(Result result) {
        System.out.println("당첨 통계");
        System.out.println("---");

        printRank(result);

        double profitRate = result.getProfitRate();
        System.out.println("총 수익률은 " + RATE_FORMAT.format(profitRate) + "%입니다.");
    }

    private void printRank(Result result) {
        System.out.println("3개 일치 (5,000원) - " + result.getCount(Rank.FIFTH) + "개");
        System.out.println("4개 일치 (50,000원) - " + result.getCount(Rank.FOURTH) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + result.getCount(Rank.THIRD) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + result.getCount(Rank.SECOND) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + result.getCount(Rank.FIRST) + "개");
    }

    public void printLottos(Lottos lottos) {
        System.out.println(lottos.getSize() + "개를 구매했습니다.");
        for (Lotto lotto : lottos.getLottos()) {
            System.out.println(lotto.getInfo());
        }
        System.out.println();
    }
}
