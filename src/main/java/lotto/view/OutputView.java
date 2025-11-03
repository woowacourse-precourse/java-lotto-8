package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;

public class OutputView {

    public void printErrorMessage(String message) {
        System.out.println(message);
    }

    public void printPurchasedLottos(Lottos lottos) {
        List<Lotto> issuedLottos = lottos.getIssuedLottos();

        System.out.println();
        System.out.println(issuedLottos.size() + "개를 구매했습니다.");

        for (Lotto lotto : issuedLottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printWinningStatistics(LottoResult result, int purchaseAmount) {
        Map<LottoRank, Integer> statistics = result.getStatistics();

        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        printRankResult(statistics, LottoRank.FIFTH, "3개 일치 (5,000원) - ");
        printRankResult(statistics, LottoRank.FOURTH, "4개 일치 (50,000원) - ");
        printRankResult(statistics, LottoRank.THIRD, "5개 일치 (1,500,000원) - ");
        printRankResult(statistics, LottoRank.SECOND, "5개 일치, 보너스 볼 일치 (30,000,000원) - ");
        printRankResult(statistics, LottoRank.FIRST, "6개 일치 (2,000,000,000원) - ");

        String profitRate = result.calculateProfitRate(purchaseAmount);
        System.out.println("총 수익률은 " + profitRate + "%입니다.");
    }

    private void printRankResult(Map<LottoRank, Integer> statistics, LottoRank rank, String message) {
        System.out.println(message + statistics.get(rank) + "개");
    }
}