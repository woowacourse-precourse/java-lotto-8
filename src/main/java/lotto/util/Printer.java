package lotto.util;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import lotto.lotto.LottoRank;
import lotto.lotto.LottoBundle;

public class Printer {

    public void printLottoBundle(LottoBundle bundle) {
        System.out.println("\n" + bundle.getLottoCount() + "개를 구매했습니다.");
        System.out.println(bundle);
    }

    public void printResult(Map<LottoRank, Long> bundleData, Double profitRatio) {
        System.out.println("\n당첨 통계\n---");

        Arrays.stream(LottoRank.values())
                .sorted(Comparator.comparing(LottoRank::getPrize))
                .filter(lottoRank -> !LottoRank.MISS.equals(lottoRank))
                .forEach(lottoRank -> System.out.printf("%s - %d개\n",
                        lottoRank,
                        bundleData.getOrDefault(lottoRank, 0L))
                );

        System.out.printf("총 수익률은 %.1f%%입니다.", profitRatio);
    }

}
