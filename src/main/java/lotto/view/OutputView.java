package lotto.view;


import lotto.domain.*;
import lotto.util.Money;


public class OutputView {
    public void printIssued(LottoBundle bundle) {
        System.out.println();
        System.out.printf("%d개를 구매했습니다.%n", bundle.size());
        for (LottoTicket t : bundle.tickets()) System.out.println(t.lotto());
        System.out.println();
    }


    public void printStats(ResultSummary sum) {
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.printf("3개 일치 (%s) - %d개%n", Money.won(5_000), sum.count(Rank.FIFTH));
        System.out.printf("4개 일치 (%s) - %d개%n", Money.won(50_000), sum.count(Rank.FOURTH));
        System.out.printf("5개 일치 (%s) - %d개%n", Money.won(1_500_000), sum.count(Rank.THIRD));
        System.out.printf("5개 일치, 보너스 볼 일치 (%s) - %d개%n", Money.won(30_000_000), sum.count(Rank.SECOND));
        System.out.printf("6개 일치 (%s) - %d개%n", Money.won(2_000_000_000L), sum.count(Rank.FIRST));
    }


    public void printYield(String percent) {
        System.out.printf("총 수익률은 %s입니다.%n", percent);
    }


    public void printError(String msg) {
        System.out.println(msg);
    }
}