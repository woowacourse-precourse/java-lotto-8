package lotto;

import lotto.domain.PurchaseAmount;
import lotto.domain.WinningNumbers;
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

        WinningNumbers winning = readWinningNumbers();

        // TODO: 결과 집계/출력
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
    private static WinningNumbers readWinningNumbers() {
        while (true) {
            try {
                List<Integer> numbers = Parser.parseToIntList(InputView.readWinningNumbersLine());
                int bonus = Parser.parseValidatedInt(InputView.readBonusNumberLine());
                return new WinningNumbers(numbers, bonus);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}