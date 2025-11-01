package lotto;

import lotto.Controller.LottoController;
import lotto.View.InputView;
import lotto.View.OutputView;

public class AppConfig {

    public LottoController lottoController(){
        return new LottoController(inputview(),outputview());
    }

    public InputView inputview(){
        return new InputView();
    }
    public OutputView outputview(){
        return new OutputView();
    }
}
