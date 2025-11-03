package lotto.controller;

import lotto.domain.Amount;
import lotto.domain.Bonus;
import lotto.domain.PlayerLotto;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private LottoService lottoService;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        try {
            lottoService = new LottoService();
            Amount amount = setPlayerLotto();
            WinningLotto winningLotto = inputView.getWinningLotto();
            Bonus bonus = inputView.getBonus(winningLotto);
            List<List<Integer>> result = lottoService.getResult(winningLotto, bonus);
            outputView.printFinalResult(result, amount);
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

    public Amount setPlayerLotto() {
        Amount amount = inputView.getAmount();
        PlayerLotto playerlotto = lottoService.getPlayerLotto(amount);
        outputView.writeLottoList(playerlotto);
        return amount;
    }
}
