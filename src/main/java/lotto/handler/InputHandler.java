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
    private final InputConverter converter;

    public InputHandler(InputView view, InputParser parser,
                        InputConverter converter) {
        this.view = view;
        this.parser = parser;
        this.converter = converter;
    }

    public PurchaseAmount readPurchaseAmount() {
        String input = view.readPurchaseAmount();
        int purchaseAmount = parser.parsePurchaseAmount(input);
        return converter.toPurchaseAmount(purchaseAmount);
    }

    public Lotto readLotto() {
        String input = view.readLotto();
        List<Integer> lotto = parser.parseLotto(input);
        return converter.toLotto(lotto);
    }

    public BonusNumber readBonusNumber() {
        String input = view.readBonusNumber();
        int bonusNumber = parser.parseBonusNumber(input);
        return converter.toBonusNumber(bonusNumber);
    }
}
