package lotto;

import java.util.List;

/**
 * 결과를 출력하는 클래스
 */
public class OutputView {

    /**
     * 발행한 로또 개수와 번호를 출력한다.
     *
     * @param lottos 발행된 로또 리스트
     */
    public void printLottos(List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    /**
     * 당첨 통계를 출력한다.
     *
     * @param result 당첨 결과
     */
    public void printWinningStatistics(LottoResult result) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        printRankStatistics(LottoRank.FIFTH, result);
        printRankStatistics(LottoRank.FOURTH, result);
        printRankStatistics(LottoRank.THIRD, result);
        printRankStatistics(LottoRank.SECOND, result);
        printRankStatistics(LottoRank.FIRST, result);
    }

    private void printRankStatistics(LottoRank rank, LottoResult result) {
        String message = formatRankMessage(rank);
        System.out.println(message + " - " + result.getCount(rank) + "개");
    }

    private String formatRankMessage(LottoRank rank) {
        if (rank == LottoRank.SECOND) {
            return "5개 일치, 보너스 볼 일치 (" + formatMoney(rank.getPrizeMoney()) + "원)";
        }
        return rank.getMatchCount() + "개 일치 (" + formatMoney(rank.getPrizeMoney()) + "원)";
    }

    private String formatMoney(int money) {
        return String.format("%,d", money);
    }

    /**
     * 수익률을 출력한다.
     *
     * @param profitRate 수익률
     */
    public void printProfitRate(double profitRate) {
        System.out.println("총 수익률은 " + profitRate + "%입니다.");
    }
}
