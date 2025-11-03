package lotto;

import java.util.List;

public class OutputView {

    public void printPurchaseCount(int count) {
        System.out.println("\n" + count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers().toString());
        }
    }

    public void printStatistics(LottoResult lottoResult) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        List<Rank> ranksToPrint = List.of(
            Rank.FIFTH,
            Rank.FOURTH,
            Rank.THIRD,
            Rank.SECOND,
            Rank.FIRST
        );

        for (Rank rank : ranksToPrint) {
            String message = rank.getMessage(); // "3개 일치 (5,000원)"
            int count = lottoResult.getCount(rank);

            System.out.println(message + " - " + count + "개");
        }
    }

    public void printRateOfReturn(double rate) {
        System.out.printf("총 수익률은 %.1f%%입니다.\n", rate);
    }

    public void printError(String message) {
        System.out.println(message);
    }
}