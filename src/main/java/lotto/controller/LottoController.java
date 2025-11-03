package lotto.controller;

import java.util.List;
import lotto.Lotto;
import lotto.model.LottoMachine;
import lotto.model.LottoResult;
import lotto.model.Rank;
import lotto.model.WinningNumbers;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        int purchaseAmount = getPurchaseAmount();
        List<Lotto> lottos = purchaseLottos(purchaseAmount);

        WinningNumbers winningNumbers = getWinningNumbers();

        LottoResult result = calculateResult(lottos, winningNumbers);
        outputView.printResult(result, purchaseAmount);
    }

    private int getPurchaseAmount() {
        while (true) {
            try {
                return inputView.readPurchaseAmount();
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private List<Lotto> purchaseLottos(int amount) {
        LottoMachine machine = new LottoMachine();
        List<Lotto> lottos = machine.issue(amount);
        outputView.printLottos(lottos, amount / 1000);
        return lottos;
    }

    private WinningNumbers getWinningNumbers() {
        while (true) {
            try {
                List<Integer> numbers = inputView.readWinningNumbers();
                int bonusNumber = inputView.readBonusNumber();
                return new WinningNumbers(numbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private LottoResult calculateResult(List<Lotto> lottos, WinningNumbers winningNumbers) {
        LottoResult result = new LottoResult();
        for (Lotto lotto : lottos) {
            Rank rank = winningNumbers.match(lotto);
            result.addRank(rank);
        }
        return result;
    }
}
