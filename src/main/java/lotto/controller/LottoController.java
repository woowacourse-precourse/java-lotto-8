package lotto.controller;

import lotto.model.Amount;
import lotto.model.LottoMachine;
import lotto.model.Lottos;
import lotto.view.InputView;

public class LottoController {
    private InputView inputView = new InputView();

    public void run() {
        Amount amount = setAmount();
        LottoMachine lottoMachine = new LottoMachine(amount);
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
