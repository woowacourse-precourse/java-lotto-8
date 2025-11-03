package lotto.Output;

import java.util.Arrays;
import lotto.Dto.Lotto;
import lotto.Dto.LottoResult;
import lotto.Dto.LottoTickets;
import lotto.Dto.Rank;
import lotto.Framework.Component;

@Component
public class OutputView {

    public void printPurchasedLottos(LottoTickets myTickets) {
        System.out.println(myTickets.size() + "개를 구매했습니다.");

        for (Lotto lotto : myTickets.tickets()) {
            System.out.println(lotto); // toString() 자동 호출 → [1, 2, 3, 4, 5, 6]
        }
        System.out.println();
    }

    public void outputWinningHistory(LottoResult result) {
        System.out.println("당첨 통계");
        System.out.println("---");

        for (Rank rank : Arrays.asList(Rank.FIFTH, Rank.FOURTH, Rank.THIRD,
                Rank.SECOND, Rank.FIRST)) {
            int count = result.getRankStatistics().getOrDefault(rank, 0);
            System.out.printf("%s (%,d원) - %d개%n",
                    rank.getDescription(),
                    rank.getPrizeMoney(),
                    count);
        }

        System.out.printf("총 수익률은 %.1f%%입니다.%n", result.getProfitRate());
    }

    public void printError(String errorMessage) {
        System.out.println(errorMessage);
    }
}
