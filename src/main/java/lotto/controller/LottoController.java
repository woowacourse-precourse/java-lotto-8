package lotto.controller;

import java.util.function.Supplier;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoNumber;
import lotto.domain.LottosStatistic;
import lotto.domain.Money;
import lotto.domain.PurchasedLottos;
import lotto.domain.WinningLotto;
import lotto.parser.LottoParser;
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
        Money money = getMoney();
        PurchasedLottos purchasedLottos = lottoMachine.issue(money);
        outputView.printPurchasedLottos(purchasedLottos);

        Lotto winningNumbers = getWinningNumbers();
        WinningLotto winningLotto = getWinningLotto(winningNumbers);

        LottosStatistic statistic = purchasedLottos.calculateStatistic(winningLotto);
        outputView.printStatistics(statistic, money);

    }

    private Money getMoney() {
        return retryUntilValid(() -> {
            int purchaseAmount = inputView.readPurchaseAmount();
            return new Money(purchaseAmount);
        });
    }

    private Lotto getWinningNumbers() {
        return retryUntilValid(() -> {
            String rawNumbers = inputView.readWinningNumbers();
            return LottoParser.parse(rawNumbers);
        });
    }

    private WinningLotto getWinningLotto(Lotto winningNumbers) {
        return retryUntilValid(() -> {
            int number = inputView.readBonusNumber();
            LottoNumber bonusNumber = new LottoNumber(number);
            return new WinningLotto(winningNumbers, bonusNumber);
        });
    }

    private <T> T retryUntilValid(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }
}
