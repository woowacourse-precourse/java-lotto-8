package lotto.application;

import lotto.application.provided.LottoStarter;
import lotto.application.required.InputHandler;
import lotto.application.required.OutputHandler;
import lotto.domain.*;
import lotto.adapter.in.ConsoleInputHandler;
import lotto.adapter.out.ConsoleOutputHandler;

import java.util.List;

public class LottoService implements LottoStarter {
    private final LottoMachine lottoMachine;
    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;
    private final LottoGame lottoGame;
    private final PayAmount payAmount;

    public LottoService(InputHandler inputHandler, OutputHandler outputHandler, LottoMachine lottoMachine){
        this.inputHandler = inputHandler;
        this.outputHandler = outputHandler;
        this.lottoMachine = lottoMachine;
        payAmount = inputHandler.readPayAmount();
        Lotto winningNumbers = inputHandler.readWinningLottoNumbers();
        BonusNumber bonusNumber = inputHandler.readBonusNumber(winningNumbers);
        lottoGame = new LottoGame(winningNumbers, bonusNumber);
    }

    public void run() {
        List<Lotto> all_lottos = lottoMachine.publishLotteries(payAmount);
        outputHandler.showPurchasedLotteries(all_lottos);
        LottoResult result = lottoGame.calculateResult(all_lottos);
        outputHandler.showResult(result, payAmount);
    }
}