package lotto.controller;

import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoController {

    private final LottoGenerator lottoGenerator;
    private final LottoResultCalculator resultCalculator;

    public LottoController() {
        this.lottoGenerator = new LottoGenerator();
        this.resultCalculator = new LottoResultCalculator();
    }

    public void run() {
        int amount = readPurchaseAmount();
        Lottos lottos = lottoGenerator.generate(amount);
        OutputView.printLottos(lottos);

        List<Integer> winningNumbers = readWinningNumbers();
        int bonusNumber = readBonusNumber(winningNumbers);

        Map<LottoRank, Integer> result = resultCalculator.calculateResults(lottos, winningNumbers, bonusNumber);
        OutputView.printResult(result);

        double profitRate = ProfitCalculator.calculateProfitRate(result, amount);
        OutputView.printProfit(profitRate);
    }

    private int readPurchaseAmount() {
        while (true) {
            try {
                return InputView.readPurchaseAmount();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Integer> readWinningNumbers() {
        while (true) {
            try {
                return InputView.readWinningNumbers();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int readBonusNumber(List<Integer> winningNumbers) {
        while (true) {
            try {
                return InputView.readBonusNumber(winningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
