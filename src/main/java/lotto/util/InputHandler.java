package lotto.util;

import java.util.function.Supplier;
import lotto.game.Money;
import lotto.lotto.WinningLotto;

public class InputHandler {

    private final Reader reader;
    private final Parser parser;

    public InputHandler(Reader reader, Parser parser) {
        this.reader = reader;
        this.parser = parser;
    }

    public WinningLotto getWinningLotto() {
        return retryInvalidInput(
                () -> {
                    String winningNumber = reader.readWinningNumbers();
                    ReaderRule.WINNING_NUMBER.validate(winningNumber);

                    String bonusNumber = reader.readBonusNumber();
                    ReaderRule.BONUS_NUMBER.validate(bonusNumber);

                    return parser.parseWinningLotto(winningNumber, bonusNumber);
                }
        );
    }

    public Money getPurchaseAmount() {
        return retryInvalidInput(
                () -> {
                    String purchaseAmount = reader.readPurchaseAmount();
                    ReaderRule.PURCHASE_AMOUNT.validate(purchaseAmount);
                    return parser.parseMoney(purchaseAmount);
                }
        );
    }

    private <T> T retryInvalidInput(Supplier<T> inputSupplier) {
        while (true) {
            try {
                return inputSupplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
