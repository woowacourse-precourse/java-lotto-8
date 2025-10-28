package lotto.handler;

import java.util.List;
import lotto.converter.InputConverter;
import lotto.domain.Amount;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.util.InputParser;
import lotto.view.InputView;

public class InputHandler {
    private final InputView inputView;
    private final InputParser inputParser;
    private final InputConverter inputConverter;

    public InputHandler(InputView inputView, InputParser inputParser,
                        InputConverter inputConverter) {
        this.inputView = inputView;
        this.inputParser = inputParser;
        this.inputConverter = inputConverter;
    }

    public Amount readPurchaseAmount() {
        String input = inputView.readPurchaseAmount();
        int amount = inputParser.parseAmount(input);
        return inputConverter.toAmount(amount);
    }

    public Lotto readLotto() {
        String input = inputView.readLotto();
        List<Integer> lotto = inputParser.parseLotto(input);
        return inputConverter.toLotto(lotto);
    }

    public BonusNumber readBonusNumber() {
        String input = inputView.readBonusNumber();
        int bonusNumber = inputParser.parseBonusNumber(input);
        return inputConverter.toBonusNumber(bonusNumber);
    }
}
