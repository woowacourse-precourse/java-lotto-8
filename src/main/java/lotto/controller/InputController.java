package lotto.controller;

import java.util.List;
import lotto.domain.Input;
import lotto.view.InputView;
import lotto.Lotto;

public class InputController {

    private Input input;
    private Lotto lotto;
    private InputView inputView;

    public InputController(Input input, InputView inputView, Lotto lotto) {
        this.input = input;
        this.inputView = inputView;
        this.lotto = lotto;
    }

    public int getInputSpend() {
        return input.getSpend();
    }

    public List<Integer> getLottoNumbers() {
        return lotto.getLottoNumbers();
    }

    public int getInputBonusNumber() {
        return input.getBonus();
    }

    public int getInputTicketCount() {
        return input.getTicketCount();
    }


}


