package lotto.view;

import java.util.List;
import lotto.common.InputHandler;
import lotto.common.LottoConstants;
import lotto.domain.Money;
import lotto.error.ErrorMessage;

public class InputProcessor {
    private final InputView inputView;
    private final OutputView outputView;
    private final InputParser inputParser;

    public InputProcessor(InputView inputView, OutputView outputView, InputParser inputParser) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.inputParser = inputParser;
    }

    public Money readMoney() {
        return InputHandler.retryUntilValid(() -> {
            outputView.printPurchaseAmountMessage();
            return inputParser.parseMoney(inputView.readPurchaseAmount());
        });
    }

    public List<Integer> readWinningNumbers() {
        return InputHandler.retryUntilValid(() -> {
            outputView.printWinningNumbersMessage();
            List<Integer> numbers = inputParser.parseWinningNumbers(inputView.readWinningNumbers());
            validateWinningNumbersCount(numbers);
            return numbers;
        });
    }

    private void validateWinningNumbersCount(List<Integer> numbers) {
        if (numbers.size() != LottoConstants.LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_SIZE.message());
        }
    }


    public int readBonusNumber() {
        return InputHandler.retryUntilValid(() -> {
            outputView.printBonusNumberMessage();
            return inputParser.parseBonusNumber(inputView.readBonusNumber());
        });
    }
}