package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.Lotto;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public class IOView {

    public String readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        return Console.readLine();
    }

    public void printLottoCount(int count) {
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public String readWinningNumbers() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
        return Console.readLine();
    }

    public String readBonusNumber() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        return Console.readLine();
    }

    public void printWinningStatistics(Map<Rank, Integer> statistics) {
        System.out.println("\n당첨 통계");
        System.out.println("---");
        System.out.println(String.format("3개 일치 (%,d원) - %d개", Rank.FIFTH.getPrizeMoney(), statistics.getOrDefault(Rank.FIFTH, 0)));
        System.out.println(String.format("4개 일치 (%,d원) - %d개", Rank.FOURTH.getPrizeMoney(), statistics.getOrDefault(Rank.FOURTH, 0)));
        System.out.println(String.format("5개 일치 (%,d원) - %d개", Rank.THIRD.getPrizeMoney(), statistics.getOrDefault(Rank.THIRD, 0)));
        System.out.println(String.format("5개 일치, 보너스 볼 일치 (%,d원) - %d개", Rank.SECOND.getPrizeMoney(), statistics.getOrDefault(Rank.SECOND, 0)));
        System.out.println(String.format("6개 일치 (%,d원) - %d개", Rank.FIRST.getPrizeMoney(), statistics.getOrDefault(Rank.FIRST, 0)));
    }

    public void printTotalProfitRate(double profitRate) {
        System.out.println(String.format("총 수익률은 %,.1f%%입니다.", profitRate));
    }

    public void printError(String message) {
        System.out.println(message);
    }
}
