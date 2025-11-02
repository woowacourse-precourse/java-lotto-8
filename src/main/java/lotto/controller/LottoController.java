package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.NumberGenerator;
import lotto.domain.WinningLotto;
import lotto.view.ConsoleInput;
import lotto.view.ConsoleOutput;

public class LottoController {

    private final ConsoleInput consoleInput;
    private final ConsoleOutput consoleOutput;
    private final NumberGenerator lottoNumberGenerator;

    public LottoController(ConsoleInput consoleInput, ConsoleOutput consoleOutput,
                           NumberGenerator lottoNumberGenerator) {
        this.consoleInput = consoleInput;
        this.consoleOutput = consoleOutput;
        this.lottoNumberGenerator = lottoNumberGenerator;
    }

    public void run() {
        Lottos purchasedLottos = purchaseLottos();
        consoleOutput.printLottos(purchasedLottos.getLottos());

        WinningLotto winningLotto = getWinningLotto();
        showResults(purchasedLottos, winningLotto);
    }

    private Lottos purchaseLottos() {
        consoleOutput.printStartMessage();
        int purchaseAmount = consoleInput.readPurchaseAmount();

        Lottos lottos = Lottos.buy(purchaseAmount, lottoNumberGenerator);

        consoleOutput.printLottoCount(lottos.getLottos().size());
        return lottos;
    }

    private WinningLotto getWinningLotto() {
        Lotto winningNumbers = readWinningNumbers();

        int bonusNumber = readBonusNumber();

        return WinningLotto.of(winningNumbers, bonusNumber);
    }

    private Lotto readWinningNumbers() {
        consoleOutput.printWinningNumbers();
        List<Integer> numbers = consoleInput.readWinningNumbers();

        return new Lotto(numbers);
    }

    private int readBonusNumber() {
        consoleOutput.printBonusNumber();
        return consoleInput.readBonusNumber();
    }

    private void showResults(Lottos purchasedLottos, WinningLotto winningLotto) {
        LottoResult result = purchasedLottos.calculateResult(winningLotto);
        consoleOutput.printStatistics(result);
        consoleOutput.printTotalReturnRate(result.totalReturnRate());
    }

}
