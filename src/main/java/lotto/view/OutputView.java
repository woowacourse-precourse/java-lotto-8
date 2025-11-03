package lotto.view;

import java.util.List;
import lotto.domain.Lotto;
import lotto.util.Constants;

public class OutputView {

    public void printPurchasedLottos(List<Lotto> lottos) {
        System.out.printf((Constants.PURCHASED_LOTTOS_COUNT) + "%n", lottos.size());

        for (Lotto lotto: lottos) {
            System.out.println(lotto.toString());
        }

        System.out.println();
    }

    public void printWinningStatisticsHeader() {
        System.out.println(Constants.WINNING_STATISTICS_HEADER);
    }

    public void printWinningResult(String description, int count) {
        System.out.printf("%s - %d°³\n", description, count);
    }

    public void printTotalReturnRate(double rate) {
        System.out.printf((Constants.TOTAL_RETURN_RATE) + "%n", rate);
    }

}
