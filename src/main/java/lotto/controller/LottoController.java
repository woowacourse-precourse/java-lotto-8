package lotto.controller;

import lotto.service.LottoService;
import lotto.view.InputView;

public class LottoController {
    InputView inputView = new InputView();
    LottoService service = new LottoService();

    public LottoController(InputView inputView, LottoService service) {
        this.inputView = inputView;
        this.service = service;
    }

    public void start(){
        int cost = inputView.printCost();

        service.validateCost(cost);

    }
}
