package lotto.controller;

import lotto.view.InputView;

public class LottoController {
    InputView inputView = new InputView();

    public LottoController(InputView inputView) {
        this.inputView = inputView;
    }

    public void start(){
        String cost = inputView.printCost();

    }
}
