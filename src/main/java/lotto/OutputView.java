package lotto;

import java.util.List;

public class OutputView {
    public static void viewRandomLottos(int ticketCount, List<Lotto> lottos) {
        System.out.println("\n" + ticketCount + "개를 구매하였습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public static void viewWinningStatistics(Integer ticketCount, List<Integer> winningStatistics) {
        double rateOfReturn = calculateRateOfReturn(ticketCount, winningStatistics);

        System.out.println();
        System.out.println("당첨 통계\n---");
        System.out.println("3개 일치 (5,000원) - " + winningStatistics.get(0) + "개");
        System.out.println("4개 일치 (50,000원) - " + winningStatistics.get(1) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + winningStatistics.get(2) + "개");
        System.out.println("5개 + 보너스 볼 일치 (30,000,000원) - " + winningStatistics.get(3) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + winningStatistics.get(4) + "개");
        System.out.println("총 수익률은 " + String.format("%.2f", rateOfReturn) + "%입니다.");
    }

    private static double calculateRateOfReturn(Integer ticketCount, List<Integer> winningStatistics) {
        return (double) ((5000 * winningStatistics.get(0)
                + 50000 * winningStatistics.get(1)
                + 1500000 * winningStatistics.get(2)
                + 30000000 * winningStatistics.get(3)
                + 2000000000 * winningStatistics.get(4))
        ) / (ticketCount * 1000) * 100; // 구입금액 반영
    }

}
