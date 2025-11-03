package lotto.view;

import lotto.domain.LottoResult;
import lotto.domain.LottoTickets;
import lotto.domain.Rank;

public class OutputView {
    private OutputView() {
    }

    public static void printLottoTickets(LottoTickets lottoTickets) {
        System.out.println(lottoTickets.getLottoTickets().size() + "개를 구매했습니다.");
        lottoTickets.getLottoTickets().forEach(
                lotto -> System.out.println(lotto.getNumbers())
        );
        System.out.println();
    }

    public static void printLottoResult(LottoResult lottoResult) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        System.out.println(Rank.FIFTH.toStatisticsMessage(lottoResult.getCountByRank(Rank.FIFTH)));
        System.out.println(Rank.FOURTH.toStatisticsMessage(lottoResult.getCountByRank(Rank.FOURTH)));
        System.out.println(Rank.THIRD.toStatisticsMessage(lottoResult.getCountByRank(Rank.THIRD)));
        System.out.println(Rank.SECOND.toStatisticsMessage(lottoResult.getCountByRank(Rank.SECOND)));
        System.out.println(Rank.FIRST.toStatisticsMessage(lottoResult.getCountByRank(Rank.FIRST)));

        System.out.printf("총 수익률은 %.1f%%입니다.%n", lottoResult.getInterestRate());
    }
}
