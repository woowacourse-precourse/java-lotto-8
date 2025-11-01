package lotto.controller;

import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.Message;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoController(InputView inputView, OutputView outputView, LottoMachine lottoMachine) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoMachine = lottoMachine;
    }

    public void start() {
        Money purchaseMoney = getPurchaseMoney();
        List<Lotto> purchasedLottos = buyLottos(purchaseMoney);
        WinningLotto winningLotto = getWinningLotto();
        showResults(purchasedLottos, winningLotto, purchaseMoney);
    }

    private Money getPurchaseMoney() {
        while (true) {
            try {
                outputView.printMessage(Message.PURCHASE_PRICE.getMessage());
                String inputPrice = inputView.readPurchasePrice();
                return new Money(inputPrice); // Money 객체가 스스로 검증
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private List<Lotto> buyLottos(Money purchaseMoney) {
        List<Lotto> lottos = lottoMachine.buyLottos(purchaseMoney);
        outputView.printPurchaseConfirmation(lottos.size());
        outputView.printPurchasedLottos(lottos);
        return lottos;
    }

    private WinningLotto getWinningLotto() {
        Lotto winningNumbers = getWinningNumbers();
        int bonusNumber = getBonusNumber(winningNumbers);
        return new WinningLotto(winningNumbers, bonusNumber);
    }

    private Lotto getWinningNumbers() {
        while (true) {
            try {
                outputView.printMessage(Message.WINNING_NUMBERS.getMessage());
                String inputWinningNumbers = inputView.readWinningNumbers();
                return Lotto.from(inputWinningNumbers); // Lotto가 스스로 검증
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private int getBonusNumber(Lotto winningNumbers) {
        while (true) {
            try {
                outputView.printMessage(Message.BONUS_NUMBER.getMessage());
                String inputBonusNumber = inputView.readBonusNumber();
                WinningLotto.validateBonusNumber(winningNumbers, inputBonusNumber);
                return Integer.parseInt(inputBonusNumber);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private void showResults(List<Lotto> purchasedLottos, WinningLotto winningLotto, Money purchaseMoney) {
        LottoResult result = new LottoResult();
        for (Lotto lotto : purchasedLottos) {
            result.recordWinning(winningLotto.calculateRank(lotto));
        }

        outputView.printWinningStatisticsHeader();
        outputView.printWinningStatistics(result);
        outputView.printReturnRate(result.calculateReturnRate(purchaseMoney));
    }
}
