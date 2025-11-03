package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;

import java.text.NumberFormat;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OutputView {

    public static void printError(String message) {
        System.out.println(message);
    }

    // 구매한 로또의 수량과 번호 출력
    public static void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getSortedNumbers().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", ", "[", "]")));
        }
    }

    // 당첨 통계 출력
    public static void printWinningStatistics(Map<Rank, Integer> results) {
        System.out.println("\n당첨 통계\n---");
        // 1,000,000원 처럼 콤마(,) 포맷팅 적용
        NumberFormat formatter = NumberFormat.getInstance();

        // 상금 오름차순 출력
        for (Rank rank : Rank.getSortedRanks()) { // Indent 1
            String prize = formatter.format(rank.getPrizeMoney());
            String description = rank.getDescription();
            int count = results.getOrDefault(rank, 0);
            System.out.println(description + " (" + prize + "원) - " + count + "개"); // Indent 2
        }
    }
        // 총 수익률 반올립해서 출력
        public static void printProfitRate(double profitRate) {
            // 소수점 둘째 자리에서 반올림 (printf "%.1f" 사용)
            System.out.printf("총 수익률은 %.1f%%입니다.\n", profitRate);
        }
}