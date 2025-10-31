package lotto.view;

import lotto.domain.lotto.Lotto;
import lotto.domain.result.LottoWinnerResult;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class OutputView {

    private final String BUY_COUNT_MESSAGE = "개를 구매했습니다.";

    public void printLottosNumber(List<Lotto> buyLottos) {
        System.out.println("\n" + buyLottos.size() + BUY_COUNT_MESSAGE);

        buyLottos.forEach(lotto -> {
            System.out.println(getSortedNumbers(lotto.getNumbers()));
        });

        System.out.println();
    }

    public void printWinnerResult(LottoWinnerResult winnerResult) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        winnerResult.getResult().forEach(((rank, rankCount) -> {
            System.out.printf(rank.getPrintComment(), rankCount.getCount());
        }));

        System.out.printf("총 수익률은 %.1f%%입니다.", winnerResult.getAverageReturn());
    }

    private List<Integer> getSortedNumbers(Set<Integer> numbers) {
        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        Collections.sort(sortedNumbers);
        return List.copyOf(sortedNumbers); // 불변성 보장
    }
}
