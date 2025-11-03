package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.Result;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.List;

public class OutputView {
    public static void printPurchaseCount(int count) {
        System.out.println("\n" + count + "개를 구매했습니다.");
    }

    public static void printTickets(List<Lotto> tickets) {
        for (Lotto ticket : tickets) {
            System.out.println(ticket.numbers());
        }
    }

    public static void printStatistics(Result result) {
        System.out.println("\n당첨 통계");
        System.out.println("---");
        System.out.printf("3개 일치 (5,000원) - %d개\n", result.countOf(Rank.FIFTH));
        System.out.printf("4개 일치 (50,000원) - %d개\n", result.countOf(Rank.FOURTH));
        System.out.printf("5개 일치 (1,500,000원) - %d개\n", result.countOf(Rank.THIRD));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개\n", result.countOf(Rank.SECOND));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개\n", result.countOf(Rank.FIRST));
    }

    public static void printYield(BigDecimal yield) {
        DecimalFormat fmt = new DecimalFormat("#,##0.0%");
        System.out.println("총 수익률은 " + fmt.format(yield) + "입니다.");
    }
}
