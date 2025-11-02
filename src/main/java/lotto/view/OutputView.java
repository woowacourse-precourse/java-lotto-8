package lotto.view;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

public class OutputView {

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printLottoList(List<Lotto> lottoList) {
        System.out.println();
        System.out.println(lottoList.size() + "개를 구매했습니다.");

        for (Lotto lotto : lottoList) {
            System.out.println(lotto.toString());
        }
    }

    public void printStatistics(LottoResult result, int purchaseAmount) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        List<Rank> ranksToDisplay = Arrays.asList(Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST);
        Map<Rank, Integer> statistics = result.getStatistics();

        for (Rank rank : ranksToDisplay) {
            System.out.printf("%s (%,d원) - %d개\n",
                    rank.getDescription(),
                    rank.getPrizeMoney(),
                    statistics.getOrDefault(rank, 0)
            );
        }

        double profileRate = result.calculateProfitRate(purchaseAmount);
        System.out.printf("총 수익률은 %,.1f%%입니다.\n", profileRate);
    }
}
