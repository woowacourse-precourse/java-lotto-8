package lotto.view;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;

public class OutputView {
    public void printBoughtLotto(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");

        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public void printStats(Map<LottoRank, Integer> lottoResult, String yield) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        NumberFormat numberFormat = NumberFormat.getNumberInstance(Locale.KOREA);
        for (LottoRank lottoRank : LottoRank.print()) {
            String stat = lottoRank.message() + " (" + numberFormat.format(lottoRank.prize()) + "원) - "
                + lottoResult.getOrDefault(lottoRank, 0) + "개";
            System.out.println(stat);
        }

        System.out.println("총 수익률은 " + yield + "입니다.");
    }
}
