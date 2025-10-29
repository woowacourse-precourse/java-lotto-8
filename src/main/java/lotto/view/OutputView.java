package lotto.view;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.Rank;

public class OutputView {

    public void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            List<Integer> copy = new ArrayList<>(lotto.getNumbers());
            Collections.sort(copy);
            System.out.println(copy);
        }
    }

    public void printStatistics(EnumMap<Rank, Integer> rankCountMap, double yieldPercent) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        for (Rank r : Rank.values()) {
            if (!r.shouldDisplay()) {
                continue;
            }
            int count = rankCountMap.get(r);
            // 예: "3개 일치 (5,000원) - 1개"
            System.out.println(r.getDescription() + " - " + count + "개");
        }

        DecimalFormat df = new DecimalFormat("0.0");
        System.out.println("총 수익률은 " + df.format(yieldPercent) + "%입니다.");
    }

    public void printError(String message) {
        System.out.println("[ERROR] " + message);
    }
}