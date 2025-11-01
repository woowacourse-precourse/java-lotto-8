package lotto.view;

import lotto.domain.lotto.Lotto;
import lotto.domain.result.LottoWinnerResult;

import java.util.List;

public class OutputView {

    private final String BUY_COUNT_MESSAGE = "개를 구매했습니다.";

    private final String WINNING_STATISTICS = "\n당첨 통계";
    private final String BETWEEN_LINE = "---";
    private final String TOTAL_RETURN_MESSAGE = "총 수익률은 %.1f%%입니다.";

    public void printLottosNumber(List<Lotto> buyLottos) {
        System.out.println("\n" + buyLottos.size() + BUY_COUNT_MESSAGE);

        buyLottos.forEach(lotto -> {
            System.out.println(lotto.getNumbers());
        });

        System.out.println();
    }

    public void printWinnerResult(LottoWinnerResult winnerResult) {
        System.out.println(WINNING_STATISTICS);
        System.out.println(BETWEEN_LINE);

        winnerResult.getResult().forEach(((rank, rankCount) -> {
            System.out.printf(rank.getPrintComment(), rankCount.getCount());
        }));

        System.out.printf(TOTAL_RETURN_MESSAGE, winnerResult.getAverageReturn());
    }
}
