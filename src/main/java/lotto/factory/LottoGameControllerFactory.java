package lotto.factory;

import lotto.controller.LottoGameController;
import lotto.generator.LottoNumberGenerator;
import lotto.parser.NumberExtractor;
import lotto.service.LottoGameService;
import lotto.service.LottoGameServiceImpl;
import lotto.view.input.ConsoleInputView;
import lotto.view.input.InputView;
import lotto.view.output.ConsoleOutputView;
import lotto.view.output.OutputView;

public class LottoGameControllerFactory implements ControllerFactory<LottoGameController> {
    @Override
    public LottoGameController create() {
        LottoNumberGenerator numberGenerator = new LottoNumberGenerator();
        NumberExtractor numberExtractor = new NumberExtractor();
        LottoGameService service = createService(numberGenerator, numberExtractor);
        InputView<String> inputView = new ConsoleInputView();
        OutputView<String> outputView = new ConsoleOutputView();
        return new LottoGameController(service, inputView, outputView);
    }

    private LottoGameService createService(final LottoNumberGenerator generator, final NumberExtractor extractor) {
        return new LottoGameServiceImpl(generator, extractor);
    }
}
