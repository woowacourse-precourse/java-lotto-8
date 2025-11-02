package lotto.config;

import lotto.controller.LottoController;
import lotto.view.InputView;
import lotto.view.OutputView;

public class AppConfig {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoController lottoController;

    public AppConfig() {
        this.inputView = createInputView();
        this.outputView = createOutputView();
        this.lottoController = createLottoController();
    }

    private InputView createInputView() {
        return new InputView();
    }

    private OutputView createOutputView() {
        return new OutputView();
    }

    private LottoController createLottoController() {
        return new LottoController(inputView, outputView);
    }

    public LottoController getLottoController() {
        return lottoController;
    }

}
