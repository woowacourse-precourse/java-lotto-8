package lotto.controller;

import lotto.model.*;
import lotto.view.ConsoleInputHandler;
import lotto.view.ConsoleOutputHandler;

import java.util.List;

public class LottoController {
    private final LottoMachine lottoMachine;
    private final ConsoleInputHandler inputHandler;
    private final ConsoleOutputHandler consoleOutputHandler;
    private final LottoGame lottoGame;

    public LottoController(ConsoleInputHandler inputHandler, ConsoleOutputHandler outputHandler, LottoMachine lottoMachine){
        this.inputHandler = inputHandler;
        this.consoleOutputHandler = outputHandler;
        this.lottoMachine = lottoMachine;
        Lotto winningNumbers = inputHandler.readWinningLottoNumbers();
        BonusNumber bonusNumber = inputHandler.readBonusNumber(winningNumbers);
        lottoGame = new LottoGame(winningNumbers, bonusNumber);
    }

    public void run() {
        PayAmount payAmount = inputHandler.readPayAmount();
        List<Lotto> all_lottos = lottoMachine.publishLotteries(payAmount);
        consoleOutputHandler.showPurchasedLotteries(all_lottos);
        LottoResult result = lottoGame.calculateResult(all_lottos);
        consoleOutputHandler.showResult(result, payAmount);
    }
}