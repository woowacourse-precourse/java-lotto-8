package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

public class ConsoleOutput {

    public void printStartMessage() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void printLottoCount(int count) {
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
        System.out.println();
    }

    public void printWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    public void printBonusNumber() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public void printStatistics(LottoResult result) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        Map<Rank, Integer> winningCounts = result.winningCounts();

        printRankResult(Rank.FIFTH, winningCounts.getOrDefault(Rank.FIFTH, 0));
        printRankResult(Rank.FOURTH, winningCounts.getOrDefault(Rank.FOURTH, 0));
        printRankResult(Rank.THIRD, winningCounts.getOrDefault(Rank.THIRD, 0));
        printRankResult(Rank.SECOND, winningCounts.getOrDefault(Rank.SECOND, 0));
        printRankResult(Rank.FIRST, winningCounts.getOrDefault(Rank.FIRST, 0));
    }

    public void printTotalReturnRate(double rate) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", rate);
    }

    private void printRankResult(Rank rank, int count) {
        System.out.printf("%s - %d개%n", rank.getDescription(), count);
    }

}