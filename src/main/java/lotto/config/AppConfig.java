package lotto.config;

import lotto.controller.LottoController;
import lotto.converter.InputConverter;
import lotto.handler.InputHandler;
import lotto.util.InputParser;
import lotto.view.InputView;
import lotto.view.OutputView;

public class AppConfig {

    public LottoController create() {
        InputView inputView = new InputView();
        InputParser inputParser = new InputParser();
        InputConverter inputConverter = new InputConverter();

        InputHandler inputHandler = new InputHandler(inputView, inputParser, inputConverter);

        OutputView outputView = new OutputView();
        return new LottoController(inputHandler, outputView);
    }

}
