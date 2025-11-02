package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.domain.LottoRank;

public class OutputView {
    public void requestPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void printError(IllegalArgumentException e) {
        System.out.println(e.getMessage());
        ;
    }

    public void printLottoCount(int lottoCount) {
        System.out.println("\n" + lottoCount + "개를 구매했습니다.");
    }

    public void printPurchasedLotto(List<Integer> numbers) {
        System.out.println(numbers
        );
    }

    public void requestWinningNumber() {
        System.out.println("\n당첨 번호를 입력해 주세요.");
    }

    public void requestBonusNumber() {
        System.out.println("\n보너스 번호를 입력해 주세요.");
    }

    public void printLottoStatistics(Map<LottoRank, Integer> rankCounts) {
        System.out.println("\n당첨 통계\n---");

        printSingleRankResult(rankCounts, LottoRank.FIFTH);
        printSingleRankResult(rankCounts, LottoRank.FOURTH);
        printSingleRankResult(rankCounts, LottoRank.THIRD);
        printSingleRankResult(rankCounts, LottoRank.SECOND);
        printSingleRankResult(rankCounts, LottoRank.FIRST);
    }


    private void printSingleRankResult(Map<LottoRank, Integer> rankCounts, LottoRank rank) {
        String formattedPrize = formatPrizeMoney(rank.getPrizeMoney());
        String description = rank.getDescription();
        int count = rankCounts.get(rank);

        System.out.printf("%s (%s) - %d개\n", description, formattedPrize, count);
    }

    private String formatPrizeMoney(int money) {
        // "%,d"가 1000단위 쉼표를 찍어줍니다.
        String formattedNumber = String.format("%,d", money);
        return formattedNumber + "원";
    }

    public void printProfitRate(Double profitRate) {
        System.out.printf("총 수익률은 %.1f%%입니다.\n", profitRate);
    }
}

