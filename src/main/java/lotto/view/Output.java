package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.Rank;

public class Output {
    public void printPurchaseResult(List<Lotto> lottos) {
        System.out.println(String.format("%d개를 구매했습니다.", lottos.size()));
        printLottos(lottos);
        System.out.println();
    }

    public void printStatistics(Map<Rank, Integer> result) {
        System.out.println("당첨 통계");
        System.out.println("---");
        printWinningResults(result);
    }

    private void printLottos(List<Lotto> tickets) {
        for (Lotto lotto : tickets) {
            printLotto(lotto);
        }
    }

    private void printLotto(Lotto lotto) {
        List<Integer> sortedNumbers = lotto.getNumbers().stream()
                .sorted()
                .toList();
        System.out.println(sortedNumbers);
    }

    private void printWinningResults(Map<Rank, Integer> result) {
        List<Rank> ranks = List.of(Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST);
        for (Rank rank : ranks) {
            printWinningResult(rank, result.get(rank));
        }
    }

    private void printWinningResult(Rank rank, int count) {
        System.out.println(String.format("%s - %d개", rank.getMessage(), count));
    }

    public void printProfitRate(double profitRate) {
        System.out.println(String.format("총 수익률은 %.1f%%입니다.", profitRate));
    }

    public void printErrorMessage(Exception e) {
        System.out.println(e.getMessage());
    }
}
