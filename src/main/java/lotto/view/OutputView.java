package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoRank;
import lotto.model.Lottos;
import lotto.model.WinResult;

import java.util.List;
import java.util.Map;

public class OutputView {
    public void outputIssueLottos(Lottos lottos) {
        List<Lotto> lotto = lottos.getLottos();

        System.out.println();
        System.out.println(lotto.size() + "개를 구매했습니다.");
        for (int i = 0; i < lotto.size(); i++) {
            System.out.println(lotto.get(i));
        }
        System.out.println();
    }

    public void outputResult(WinResult winResult) {
        Map<LottoRank, Integer> winResults = winResult.getWinResults();
        int first = 0, second = 0, third = 0, fourth = 0, fifth = 0;
        for (LottoRank rank : winResults.keySet()) {
            if (rank == LottoRank.FIRST) first = winResults.get(rank);
            if (rank == LottoRank.SECOND) second = winResults.get(rank);
            if (rank == LottoRank.THIRD) third = winResults.get(rank);
            if (rank == LottoRank.FOURTH) fourth = winResults.get(rank);
            if (rank == LottoRank.FIFTH) fifth = winResults.get(rank);
        }
        System.out.println("당첨 통계\n---");
        System.out.println("3개 일치 (5,000원) - " + fifth + "개");
        System.out.println("4개 일치 (50,000원) - " + fourth + "개");
        System.out.println("5개 일치 (1,500,000원) - " + third + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + second + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + first + "개");
        System.out.print("총 수익률은 " + String.format("%.1f", winResult.winRate()) + "%입니다.");
    }
}
