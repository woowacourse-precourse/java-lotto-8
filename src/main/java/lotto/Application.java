package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            System.out.println("구입금액을 입력해 주세요.");
            String purchaseAmountString = Console.readLine();

            List<Lotto> lottos = LottoShop.getInstance().buyLotto(purchaseAmountString);

            System.out.println("당첨 번호를 입력해 주세요.");
            String winningNumbersString = Console.readLine();

            System.out.println("보너스 번호를 입력해 주세요.");
            String bonusNumberString = Console.readLine();

            Round round = Round.makeRound(winningNumbersString, bonusNumberString);
            Checker checker = new Checker(round);
            checker.checkAndPrintLottoResult(lottos);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }

    }
}
