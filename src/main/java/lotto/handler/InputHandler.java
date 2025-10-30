package lotto.handler;

import java.util.List;
import lotto.converter.InputConverter;
import lotto.domain.PurchaseAmount;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.util.InputParser;
import lotto.view.InputView;

public class InputHandler {
    private final InputView view;
    private final InputParser parser;

    public InputHandler(InputView view, InputParser parser) {
        this.view = view;
        this.parser = parser;
    }

    public PurchaseAmount readPurchaseAmount() {
        String input = view.readPurchaseAmount();
        int purchaseAmount = parser.parsePurchaseAmount(input);
        return new PurchaseAmount(purchaseAmount);
    }

    public Lotto readLotto() {
        String input = view.readLotto();
        List<Integer> lotto = parser.parseLotto(input);
        return new Lotto(lotto);
    }

    public BonusNumber readBonusNumber() {
        String input = view.readBonusNumber();
        int bonusNumber = parser.parseBonusNumber(input);
        return new BonusNumber(bonusNumber);
    }
}
