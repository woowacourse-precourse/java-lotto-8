package lotto;

import camp.nextstep.edu.missionutils.Console;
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
}