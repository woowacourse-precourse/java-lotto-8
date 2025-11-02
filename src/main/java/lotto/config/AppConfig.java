package lotto.config;

import lotto.common.util.RandomNumbersGenerator;
import lotto.common.util.RandomNumbersGeneratorImpl;
import lotto.controller.LottoController;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class AppConfig {

    public InputView inputView() {
        return new InputView();
    }

    public OutputView outputView() {
        return new OutputView();
    }

    public RandomNumbersGenerator randomNumbersGenerator() {
        return new RandomNumbersGeneratorImpl();
    }

    public LottoService lottoService() {
        return new LottoService(randomNumbersGenerator());
    }

    public LottoController lottoController() {
        return new LottoController(inputView(), outputView(), lottoService());
    }
}
