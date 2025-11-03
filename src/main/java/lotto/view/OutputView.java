package lotto.view;

import java.text.NumberFormat;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Rank;
import lotto.domain.Statistics;

public class OutputView {

    /**
     * 구매한 로또 개수와 번호 목록 전체 출력
     */
    public void printPurchasedLottos(Lottos lottos) {
        List<Lotto> purchased = lottos.getLottos();
        System.out.println();
        System.out.println(purchased.size() + "개를 구매했습니다.");

        for (Lotto lotto : purchased) {
            String numbers = lotto.getNumbers().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));
            System.out.println("[" + numbers + "]");
        }
    }

    /**
     * 당첨 통계 출력 (5등 -> 1등)
     */
    public void printStatistics(Statistics statistics) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        Map<Rank, Integer> results = statistics.getResults();

        printRankResult(Rank.FIFTH, results.get(Rank.FIFTH)); // 5등
        printRankResult(Rank.FOURTH, results.get(Rank.FOURTH)); // 4등
        printRankResult(Rank.THIRD, results.get(Rank.THIRD)); // 3등
        printRankResult(Rank.SECOND, results.get(Rank.SECOND)); // 2등
        printRankResult(Rank.FIRST, results.get(Rank.FIRST)); // 1등
    }

    private void printRankResult(Rank rank, int count) {
        String message = String.format("%d개 일치", rank.getMatchCount());

        // 2등(SECOND)만 "보너스 볼 일치" 문구 추가
        if (rank == Rank.SECOND) {
            message += ", 보너스 볼 일치";
        }

        // 1,000단위 쉼표(,) 포맷 적용
        String prize = NumberFormat.getInstance().format(rank.getPrizeMoney());
        message += String.format(" (%s원) - %d개", prize, count);

        System.out.println(message);
    }

    /**
     * 총 수익률 출력
     */
    public void printProfitRate(double profitRate) {
        String formattedRate = String.format("%,.1f", profitRate);
        System.out.println("총 수익률은 " + formattedRate + "%입니다.");
    }

    /**
     * 재시도 에러 메시지 출력
     */
    public void printError(String message) {
        System.out.println(message);
    }
}
