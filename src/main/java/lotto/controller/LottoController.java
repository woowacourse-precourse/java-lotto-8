package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoResultChecker;
import lotto.domain.LottoVendingMachine;
import lotto.dto.LottoResult;
import lotto.dto.WinningLotto;
import lotto.util.Parser;
import lotto.util.Retryer;
import lotto.view.LottoInputView;
import lotto.view.LottoOutputView;

import java.util.List;

public class LottoController {
    private final LottoInputView lottoInputView;
    private final LottoOutputView lottoOutputView;
    private final LottoVendingMachine lottoVendingMachine;
    private final LottoResultChecker lottoResultChecker;

    public LottoController(
            LottoInputView lottoInputView,
            LottoOutputView lottoOutputView,
            LottoVendingMachine lottoVendingMachine,
            LottoResultChecker lottoResultChecker
    ) {
        this.lottoInputView = lottoInputView;
        this.lottoOutputView = lottoOutputView;
        this.lottoVendingMachine = lottoVendingMachine;
        this.lottoResultChecker = lottoResultChecker;
    }

    public void run() {
        List<Lotto> lottos = Retryer.retryUntilSuccess(this::buyLotto);
        WinningLotto winningLotto = Retryer.retryUntilSuccess(this::getWinningLotto);
        printResult(lottos, winningLotto);
    }

    private List<Lotto> buyLotto() {
        String amountInput = lottoInputView.inputAmount();
        int amount = Parser.parseInt(amountInput);

        List<Lotto> lottos = lottoVendingMachine.buy(amount);

        lottoOutputView.printLottos(lottos);
        return lottos;
    }

    private WinningLotto getWinningLotto() {
        List<Integer> winningLotto = inputWinningLotto();
        int bonusNumber = inputBonusNumber();
        return new WinningLotto(new Lotto(winningLotto), bonusNumber);
    }

    private List<Integer> inputWinningLotto() {
        List<String> winningLottoInput = lottoInputView.inputWinningLotto();
        return Parser.parseIntList(winningLottoInput);
    }

    private int inputBonusNumber() {
        String bonusInput = lottoInputView.inputBonusNumber();
        return Parser.parseInt(bonusInput);
    }

    private void printResult(List<Lotto> lottos, WinningLotto winningLotto) {
        LottoResult lottoResult = lottoResultChecker.check(lottos, winningLotto);
        lottoOutputView.printLottoResult(lottoResult);
        lottoInputView.close();
    }
}
