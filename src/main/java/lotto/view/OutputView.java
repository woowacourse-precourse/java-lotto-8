package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import java.util.List;
import java.util.Map;

public class OutputView {

    public void printPurchaseCount(int count) {
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> tickets) {
        for (Lotto lotto : tickets) {
            System.out.println(lotto);
        }
    }

    public void printStatistics(Map<Rank, Integer> result) {
        System.out.println("당첨 통계");
        System.out.println("---");

        for (Rank rank : Rank.values()) {
            if (rank == Rank.MISS) continue;
            int count = result.getOrDefault(rank, 0);
            String text = buildLine(rank, count);
            System.out.println(text);
        }
    }

    private String buildLine(Rank rank, int count) {
        if (rank == Rank.SECOND) {
            return String.format("5개 일치, 보너스 볼 일치 (%s원) - %d개", formatMoney(rank.getPrize()), count);
        }
        return String.format("%d개 일치 (%s원) - %d개", rank.getMatchCount(), formatMoney(rank.getPrize()), count);
    }

    private String formatMoney(int amount) {
        return String.format("%,d", amount);
    }

    public void printProfitRate(double rate) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", rate);
    }

    public void printError(String message) {
        System.out.println(message);
    }

}
