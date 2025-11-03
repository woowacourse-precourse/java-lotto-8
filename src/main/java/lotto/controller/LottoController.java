package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoGenerator;
import lotto.domain.WinnerResult;
import lotto.domain.WinningLotto;
import lotto.util.InputParser;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        Integer purchaseAmountStr = readPurchaseAmount();
        List<Integer> winningNumbersStr = readWinningNumbers();
        Integer bonusNumberStr = readBonusNumber();
    }

    public Integer readPurchaseAmount() {
        while (true) {
            try {
                String input = inputView.readPurchaseAmount();
                return InputParser.parsePurchaseAmount(input);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    public List<Integer> readWinningNumbers() {
        while (true) {
            try {
                String input = inputView.readWinningNumbers();
                return InputParser.parseWinningNumbers(input);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    public Integer readBonusNumber(List<Integer> winningNumbers) {
        while (true) {
            try {
                String input = inputView.readBonusNumber();
                return InputParser.parseBonusNumber(input, winningNumbers);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }
}
