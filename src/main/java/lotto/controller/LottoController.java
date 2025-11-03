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
    private final LottoGenerator lottoGenerator;

    public LottoController(InputView inputView, OutputView outputView, LottoGenerator lottoGenerator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoGenerator = lottoGenerator;
    }

    public void run() {
        Integer purchaseAmount = readPurchaseAmount();
        List<Lotto> lottos = lottoGenerator.generate(purchaseAmount);
        outputView.printPurchasedLottos(lottos);
        List<Integer> winningNumbers = readWinningNumbers();
        Integer bonusNumber = readBonusNumber(winningNumbers);
        WinningLotto winningLotto = new WinningLotto(new Lotto(winningNumbers), bonusNumber);
        WinnerResult winnerResult = WinnerResult.of(lottos, winningLotto);
        outputView.printWinnerResult(winnerResult, purchaseAmount);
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
