package lotto.View;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public class OutputView {

    public void printLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public void printResult(LottoResult result){
        System.out.println("\n당첨 통계");
        System.out.println("---");
        Map<Rank, Integer> map = result.getResults();
        System.out.println("3개 일치 (5,000원) - " + map.get(Rank.FIFTH) + "개");
        System.out.println("4개 일치 (50,000원) - " + map.get(Rank.FOURTH) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + map.get(Rank.THIRD) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + map.get(Rank.SECOND) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + map.get(Rank.FIRST) + "개");
        System.out.println("총 수익률은 " + result.getProfitRate() + "%입니다.");
    }
}
