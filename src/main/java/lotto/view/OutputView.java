package lotto.view;

import java.text.DecimalFormat;
import java.util.EnumMap;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

public class OutputView {

    public void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printStatistics(LottoResult lottoResult) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        EnumMap<Rank, Integer> rankCountMap = lottoResult.getRankCount();
        for (Rank r : Rank.values()) {
            if (!r.shouldDisplay()) {
                continue;
            }
            int count = rankCountMap.get(r);
            System.out.println(r.getDescription() + " - " + count + "개");
        }

        DecimalFormat df = new DecimalFormat("0.0");
        System.out.println("총 수익률은 " + df.format(lottoResult.getYield()) + "%입니다.");
    }

    public void printError(String message) {
        System.out.println(message);
    }
}