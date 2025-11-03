package view;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import lotto.LottoSummary;
import lotto.Lottos;
import lotto.Rank;

public class OutputView {
    private static final DecimalFormat MONEY_FORMAT = new DecimalFormat("#,###");

    public void showTicketCount(int ticketCount) {
        System.out.println(ticketCount + "개를 구매했습니다.");
    }

    public void showLottos(Lottos lottos) {
        System.out.println(lottos);
    }

    public void showResult(LottoSummary lottoSummary) {
        System.out.println("당첨 통계");
        System.out.println("---");
        printAmount("3개 일치", Rank.FIFTH.prize(), lottoSummary.countOf(Rank.FIFTH));
        printAmount("4개 일치", Rank.FOURTH.prize(), lottoSummary.countOf(Rank.FOURTH));
        printAmount("5개 일치", Rank.THIRD.prize(), lottoSummary.countOf(Rank.THIRD));
        printAmount("5개 일치, 보너스 볼 일치", Rank.SECOND.prize(), lottoSummary.countOf(Rank.SECOND));
        printAmount("6개 일치", Rank.FIRST.prize(), lottoSummary.countOf(Rank.FIRST));
    }

    public void showYield(double Yield) {
        DecimalFormat df = new DecimalFormat("#.##");
        System.out.printf("총 수익률은 %s%%입니다.", df.format(Yield));
    }

    private void printAmount(String s, Long prize, int count) {
        long won = prize;

        if (count > 1) {
            won = won * count;
        }
        System.out.printf("%s (%s원) - %d개%n", s, MONEY_FORMAT.format(won), count);
    }
}
