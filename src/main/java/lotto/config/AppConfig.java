package lotto.config;

import lotto.controller.LottoController;
import lotto.service.LottoService;
import lotto.strategy.NumberGenerator;
import lotto.strategy.RandomNumberGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class AppConfig {

    public AppConfig() {
    }

    public LottoController lottoController() {
        return new LottoController(
                lottoService(),
                inputView(),
                outputView()
        );
    }

    public LottoService lottoService() {
        return new LottoService(numberGenerator());
    }

    public NumberGenerator numberGenerator() {
        return new RandomNumberGenerator();
    }

    public InputView inputView() {
        return new InputView();
    }

    public OutputView outputView() {
        return new OutputView();
    }
}
