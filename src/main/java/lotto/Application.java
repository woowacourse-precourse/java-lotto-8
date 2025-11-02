package lotto;

import lotto.domain.PurchaseAmount;
import lotto.view.InputView;
import lotto.util.Parser;
import lotto.domain.LottoGenerator;
import lotto.domain.Lotto;
import lotto.view.OutputView;

import java.util.List;


public class Application {
    public static void main(String[] args) {
        PurchaseAmount amount = readPurchaseAmount();
        List<Lotto> tickets = LottoGenerator.generate(amount);
        OutputView.printPurchased(tickets);

        // TODO: 당첨 번호 입력 -> 결과 집계/출력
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