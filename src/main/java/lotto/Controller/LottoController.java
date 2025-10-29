package lotto.Controller;

import lotto.View.InputView;

public class LottoController {

    private final InputView inputView;

    public LottoController(InputView inputView){
        this.inputView = inputView;
    }

    public void lotto(){
        inputView.getInput();
    }

}
