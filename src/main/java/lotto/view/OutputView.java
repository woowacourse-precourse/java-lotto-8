package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoMatchResult;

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

    public void result(List<LottoMatchResult> result) {
        int third = 0, fourth = 0, fifth = 0, fifthBonus = 0, sixth = 0;

        for (LottoMatchResult matchResult : result) {
            int match = matchResult.getMatchCount();
            boolean bonus = matchResult.getMatchBonus();

            if (match == 3) { third++; continue; }
            if (match == 4) { fourth++; continue; }
            if (match == 5 && bonus) { fifthBonus++; continue; }
            if (match == 5) { fifth++; continue; }
            if (match == 6) { sixth++; }
        }

        System.out.println("\n당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - " + third + "개");
        System.out.println("4개 일치 (50,000원) - " + fourth + "개");
        System.out.println("5개 일치 (1,500,000원) - " + fifth + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + fifthBonus + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + sixth + "개");
    }
}
