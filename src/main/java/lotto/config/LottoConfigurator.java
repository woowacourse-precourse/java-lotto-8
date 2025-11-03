package lotto.config;

import lotto.controller.LottoController;
import lotto.domain.LottoNumberGenerator;
import lotto.domain.LottoStore;
import lotto.domain.RandomLottoNumberGenerator;
import lotto.service.InputParser;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoConfigurator {

    public LottoController createLottoController() {
        return new LottoController(
                createInputView(),
                createOutputView(),
                createInputParser(),
                createLottoStore(createLottoNumberGenerator()) // 의존성 주입
        );
    }

    private InputView createInputView() {
        return new InputView();
    }

    private OutputView createOutputView() {
        return new OutputView();
    }

    private InputParser createInputParser() {
        return new InputParser();
    }

    private LottoStore createLottoStore(LottoNumberGenerator numberGenerator) {
        return new LottoStore(numberGenerator);
    }

    private LottoNumberGenerator createLottoNumberGenerator() {
        return new RandomLottoNumberGenerator();
    }
}
