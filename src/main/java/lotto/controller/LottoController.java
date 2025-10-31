package lotto.controller;

import lotto.model.Amount;
import lotto.model.LottoMachine;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private InputView inputView = new InputView();
    private OutputView outputView = new OutputView();

    public void run() {
        Amount amount = setAmount();
        LottoMachine lottoMachine = new LottoMachine(amount);
        outputView.outputIssueLottos(lottoMachine);
    }

    private Amount setAmount() {
        try {
            int inputAmount = inputView.inputAmount();

            return new Amount(inputAmount);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());

            return setAmount();
        }
    }
}
