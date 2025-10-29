package lotto.config;

import lotto.controller.LottoController;
import lotto.converter.InputConverter;
import lotto.handler.InputHandler;
import lotto.handler.OutputHandler;
import lotto.service.LottoMatcher;
import lotto.service.LottoNumberGenerator;
import lotto.service.RandomLottoNumberGenerator;
import lotto.util.InputParser;
import lotto.util.OutputFormatter;
import lotto.view.InputView;
import lotto.view.OutputView;

public class AppConfig {

    public LottoController create() {
        InputView inputView = new InputView();
        InputParser inputParser = new InputParser();
        InputConverter inputConverter = new InputConverter();

        InputHandler inputHandler = new InputHandler(inputView, inputParser, inputConverter);

        OutputView outputView = new OutputView();
        OutputFormatter outputFormatter = new OutputFormatter();
        OutputHandler outputHandler = new OutputHandler(outputView, outputFormatter);

        LottoNumberGenerator lottoNumberGenerator = new RandomLottoNumberGenerator();
        LottoMatcher lottoMatcher = new LottoMatcher();

        return new LottoController(inputHandler, outputHandler, lottoNumberGenerator, lottoMatcher);
    }

}
