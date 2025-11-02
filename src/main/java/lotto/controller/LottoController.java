package lotto.controller;

import lotto.domain.*;
import lotto.adapter.in.ConsoleInputHandler;
import lotto.adapter.out.ConsoleOutputHandler;

import java.util.List;

public class LottoController {
    private final LottoMachine lottoMachine;
    private final ConsoleInputHandler inputHandler;
    private final ConsoleOutputHandler consoleOutputHandler;
    private final LottoGame lottoGame;
    private final PayAmount payAmount;

    public LottoController(ConsoleInputHandler inputHandler, ConsoleOutputHandler outputHandler, LottoMachine lottoMachine){
        this.inputHandler = inputHandler;
        this.consoleOutputHandler = outputHandler;
        this.lottoMachine = lottoMachine;
        payAmount = inputHandler.readPayAmount();
        Lotto winningNumbers = inputHandler.readWinningLottoNumbers();
        BonusNumber bonusNumber = inputHandler.readBonusNumber(winningNumbers);
        lottoGame = new LottoGame(winningNumbers, bonusNumber);
    }

    public void run() {
        List<Lotto> all_lottos = lottoMachine.publishLotteries(payAmount);
        consoleOutputHandler.showPurchasedLotteries(all_lottos);
        LottoResult result = lottoGame.calculateResult(all_lottos);
        consoleOutputHandler.showResult(result, payAmount);
    }
}