package lotto.view;

import static lotto.domain.Rank.*;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;

public class OutputView {
    public void printPurchasedLottos(int count, List<Lotto> lottos) {
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");

        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }

        System.out.println();
    }

    public void printLottoResult(LottoResult result, int count) {
        NumberFormat nf = NumberFormat.getNumberInstance(Locale.KOREA);
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.printf("3개 일치 (%s원) - %d개%n", nf.format(RANK5.prize), result.get(RANK5));
        System.out.printf("4개 일치 (%s원) - %d개%n", nf.format(RANK4.prize), result.get(RANK4));
        System.out.printf("5개 일치 (%s원) - %d개%n", nf.format(RANK3.prize), result.get(RANK3));
        System.out.printf("5개 일치, 보너스 볼 일치 (%s원) - %d개%n", nf.format(RANK2.prize), result.get(RANK2));
        System.out.printf("6개 일치 (%s원) - %d개%n", nf.format(RANK1.prize), result.get(RANK1));

        long total = result.totalPrize();
        double rate = Math.round((double) total / (count * 1000) * 100 * 10) / 10.0;

        System.out.printf("총 수익률은 %s%%입니다.%n", nf.format(rate));
    }
}
