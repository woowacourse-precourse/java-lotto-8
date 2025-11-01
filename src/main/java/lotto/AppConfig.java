package lotto;

import lotto.controller.LottoController;
import lotto.view.InputView;
import lotto.view.OutputView;

public class AppConfig {

    public LottoController lottoController() {
        return new LottoController(inputview(), outputview());
    }

    public InputView inputview() {
        return new InputView();
    }

    public OutputView outputview() {
        return new OutputView();
    }
}
