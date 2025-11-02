package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.PurchaseAmount;
import lotto.view.InputView;
import lotto.util.Parser;


public class Application {
    public static void main(String[] args) {
        PurchaseAmount amount = readPurchaseAmount();      // 구입금액 입력/검증
    }

    private static PurchaseAmount readPurchaseAmount() {
        while (true) {
            try {
                String line = InputView.readPurchaseAmountLine();
                int raw = Parser.parseValidatedInt(line);
                return new PurchaseAmount(raw);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}