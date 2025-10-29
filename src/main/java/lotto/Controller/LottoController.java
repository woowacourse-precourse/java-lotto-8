package lotto.Controller;

import lotto.View.InputView;
import lotto.View.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView = new OutputView();

    public LottoController(InputView inputView){
        this.inputView = inputView;
    }

    public void lotto(){
        inputView.getInput();

        int lottoCount = inputView.getLottoCount();
        outputView.printInfoOfLotto(lottoCount);

    }

}
