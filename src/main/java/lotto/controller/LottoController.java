package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoPrize;
import lotto.domain.Lottos;
import lotto.domain.WinningLotto;
import lotto.view.input.InputView;
import lotto.view.output.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoController(InputView inputView, OutputView outputView, LottoMachine lottoMachine) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoMachine = lottoMachine;
    }

    public void run() {
        outputView.printLottoPurchaseAmountPrompt();
        int amount = inputView.readLottoPurchaseAmount();

        Lottos purchasedLottos = lottoMachine.purchaseLottos(amount);
        outputView.printPurchaseLottos(purchasedLottos);

        outputView.printWinningNumbersPrompt();
        List<Integer> winningNumbers = inputView.readWinningNumbers();
        Lotto lotto = new Lotto(winningNumbers);

        outputView.printBonusNumberPrompt();
        int bonusNumber = inputView.readBonusNumber();

        WinningLotto winningLotto = new WinningLotto(lotto, bonusNumber);

        purchasedLottos.judgeAll(winningLotto);

        outputView.printWinningResult();

        double totalReward = LottoPrize.totalReward();
        outputView.printReturnRate(totalReward / amount * 100);
    }
}
