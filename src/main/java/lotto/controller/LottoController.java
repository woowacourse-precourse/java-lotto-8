package lotto.controller;

import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.Rank;
import lotto.model.WinningLotto;
import lotto.util.LottoGenerator;
import lotto.util.ResultCalculator;
import lotto.validator.BonusNumberValidator;
import lotto.validator.WinningNumberValidator;
import lotto.validator.PurchaseAmountValidator;
import lotto.view.Input;
import lotto.view.Output;

public class LottoController {
    private final Input input;
    private final Output output;

    public LottoController() {
        this.input = new Input();
        this.output = new Output();
    }

    public void run() {
        int purchaseAmount = readPurchaseAmount();
        List<Lotto> lottos = LottoGenerator.generate(purchaseAmount);
        output.printPurchaseResult(lottos);

        WinningLotto winningLotto = readWinningLotto();
        Map<Rank, Integer> result = ResultCalculator.calculate(lottos, winningLotto);

        output.printStatistics(result);
        double profitRate = ResultCalculator.calculateProfitRate(result, purchaseAmount);
        output.printProfitRate(profitRate);
    }

    private int readPurchaseAmount() {
        while (true) {
            try {
                String purchaseAmount = input.inputPurchaseAmount();
                return PurchaseAmountValidator.validate(purchaseAmount);
            } catch (IllegalArgumentException e) {
                output.printErrorMessage(e);
            }
        }
    }

    private WinningLotto readWinningLotto() {
        List<Integer> winningNumbers = readWinningNumbers();
        int bonusNumber = readBonusNumber(winningNumbers);
        return new WinningLotto(winningNumbers, bonusNumber);
    }

    private List<Integer> readWinningNumbers() {
        while (true) {
            try {
                String winningNumbers = input.inputWinningNumbers();
                return WinningNumberValidator.validate(winningNumbers);
            } catch (IllegalArgumentException e) {
                output.printErrorMessage(e);
            }
        }
    }

    private int readBonusNumber(List<Integer> winningNumbers) {
        while (true) {
            try {
                String bonusNumber = input.inputBonusNumber();
                return BonusNumberValidator.validate(bonusNumber, winningNumbers);
            } catch (IllegalArgumentException e) {
                output.printErrorMessage(e);
            }
        }
    }
}