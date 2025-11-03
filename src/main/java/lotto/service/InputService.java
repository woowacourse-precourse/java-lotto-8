package lotto.service;

import java.util.List;
import lotto.model.Money;
import lotto.parser.BonusNumberParser;
import lotto.parser.MoneyParser;
import lotto.parser.WinningNumbersParser;
import lotto.view.InputView;

public class InputService {
    private final InputView inputView;

    public InputService(InputView inputView) {
        this.inputView = inputView;
    }

    public Money requestMoney() {
        while (true) {
            try {
                String raw = inputView.readPurchaseAmount();
                return MoneyParser.parse(raw);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public List<Integer> requestWinningNumbers() {
        while (true) {
            try {
                String raw = inputView.readWinningNumbers();
                return WinningNumbersParser.parse(raw);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public int requestBonusNumber(List<Integer> winningNumbers) {
        while (true) {
            try {
                String raw = inputView.readBonusNumber();
                return BonusNumberParser.parse(raw, winningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}