package lotto.config;

import lotto.controller.LottoController;
import lotto.service.LottoService;
import lotto.service.strategy.LottoNumberGenerator;
import lotto.service.strategy.RandomNumberGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class AppConfig {

    public LottoController lottoController() {
        return new LottoController(
                inputView(),
                outputView(),
                lottoService()
        );
    }

    public LottoService lottoService() {
        return new LottoService(lottoNumberGenerator());
    }

    public InputView inputView() {
        return new InputView();
    }

    public OutputView outputView() {
        return new OutputView();
    }

    public LottoNumberGenerator lottoNumberGenerator() {
        return new RandomNumberGenerator();
    }
}
