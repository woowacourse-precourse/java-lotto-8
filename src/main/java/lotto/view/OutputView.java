package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.Lottos;
import lotto.domain.Result;

import java.util.Map;

public class OutputView {
    public void printLottos(Lottos purchasedLottos) {
        System.out.println();
        System.out.printf("%d개를 구매했습니다.%n", purchasedLottos.size());

        for (Lotto lotto : purchasedLottos.getLottos()) {
            System.out.println(lotto.getNumbers());
        }

        System.out.println();

    }

    public void printResult(Result result) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        Map<LottoRank, Integer> results = result.getResultMap();

        printThreeMatch(results);
        printFourMatch(results);
        printFiveMatch(results);
        printFiveBonusMatch(results);
        printSixMatch(results);

    }

    public void printProfitRate(Result result, int purchaseAmount) {
        double profitRate = result.calculateProfitRate(purchaseAmount);
        System.out.printf("총 수익률은 %.1f%%입니다.%n", profitRate);
    }

    private void printThreeMatch(Map<LottoRank, Integer> results) {
        int count = results.getOrDefault(LottoRank.FIFTH, 0);
        System.out.printf("3개 일치 (%,d원) - %d개%n",
                LottoRank.FIFTH.getPrizeMoney(), count);
    }

    private void printFourMatch(Map<LottoRank, Integer> results) {
        int count = results.getOrDefault(LottoRank.FOURTH, 0);
        System.out.printf("4개 일치 (%,d원) - %d개%n",
                LottoRank.FOURTH.getPrizeMoney(), count);
    }

    private void printFiveMatch(Map<LottoRank, Integer> results) {
        int count = results.getOrDefault(LottoRank.THIRD, 0);
        System.out.printf("5개 일치 (%,d원) - %d개%n",
                LottoRank.THIRD.getPrizeMoney(), count);
    }

    private void printFiveBonusMatch(Map<LottoRank, Integer> results) {
        int count = results.getOrDefault(LottoRank.SECOND, 0);
        System.out.printf("5개 일치, 보너스 볼 일치 (%,d원) - %d개%n",
                LottoRank.SECOND.getPrizeMoney(), count);
    }

    private void printSixMatch(Map<LottoRank, Integer> results) {
        int count = results.getOrDefault(LottoRank.FIRST, 0);
        System.out.printf("6개 일치 (%,d원) - %d개%n",
                LottoRank.FIRST.getPrizeMoney(), count);
    }

}
