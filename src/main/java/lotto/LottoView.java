package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.EnumMap;
import java.util.List;
import java.util.stream.Collectors;

public class LottoView {

    public String promptPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String money = Console.readLine();
        System.out.println();
        return money;
    }

    public void printPurchasedLottos(int ticketCount, List<Lotto> purchasedLottos) {
        System.out.println(ticketCount + "개를 구매했습니다.");
        for (Lotto purchasedLotto : purchasedLottos) {
            String formatted = purchasedLotto.getNumbers().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", ", "[", "]"));
            System.out.println(formatted);
        }
        System.out.println();
    }

    public String promptWinningNumber() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String winningNumber = Console.readLine();
        System.out.println();
        return winningNumber;
    }

    public String promptBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        String BonusNumber = Console.readLine();
        System.out.println();
        return BonusNumber;
    }

    public void printWinStatistics(EnumMap<Rank, Integer> winStatistics) {
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.printf("3개 일치 (5,000원) - %d개%n", winStatistics.get(Rank.FIFTH));
        System.out.printf("4개 일치 (50,000원) - %d개%n", winStatistics.get(Rank.FOURTH));
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", winStatistics.get(Rank.THIRD));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", winStatistics.get(Rank.SECOND));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", winStatistics.get(Rank.FIRST));
    }

    public void printProfitRate(Double profitRate) {
        String formattedRate = String.format("%.1f", profitRate);
        System.out.println("총 수익률은 " + formattedRate + "%입니다.");
    }
}