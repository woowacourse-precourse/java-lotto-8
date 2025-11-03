package lotto.view;

import lotto.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.LottoResult;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class OutputView {

    private OutputView() {
    }

    // 구매한 로또 개수와 번호 목록을 출력
    public static void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println(String.format("\n%d개를 구매했습니다.", lottos.size()));

        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers().toString());
        }
    }

    // 당첨 통계 결과를 출력
    public static void printWinningStatistics(LottoResult lottoResult) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        Map<LottoRank, Integer> statistics = lottoResult.getStatistics();

        // 5등부터 1등 순서로 출력
        printRankResult(LottoRank.FIFTH, statistics.get(LottoRank.FIFTH));
        printRankResult(LottoRank.FOURTH, statistics.get(LottoRank.FOURTH));
        printRankResult(LottoRank.THIRD, statistics.get(LottoRank.THIRD));
        printRankResult(LottoRank.SECOND, statistics.get(LottoRank.SECOND));
        printRankResult(LottoRank.FIRST, statistics.get(LottoRank.FIRST));
    }

    // 통계 출력 헬퍼 메서드
    private static void printRankResult(LottoRank rank, int count) {
        String bonusText = "";
        if (rank == LottoRank.SECOND) {
            bonusText = ", 보너스 볼 일치";
        }

        String prize = NumberFormat.getNumberInstance(Locale.US).format(rank.getPrizeMoney());

        String message = String.format("%d개 일치%s (%s원) - %d개",
                rank.getMatchCount(),
                bonusText,
                prize,
                count
        );
        System.out.println(message);
    }

    // 총 수익률 출력
    public static void printProfitRate(LottoResult lottoResult, int purchaseAmount) {
        double profitRate = lottoResult.calculateProfitRate(purchaseAmount);
        System.out.println(String.format("총 수익률은 %.1f%%입니다.", profitRate));
    }
}