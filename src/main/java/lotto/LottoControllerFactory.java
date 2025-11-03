package lotto;

import lotto.controller.LottoController;
import lotto.service.LottoService;
import lotto.view.LottoInputValidator;
import lotto.view.LottoView;
import lotto.view.failHandler.FailHandler;
import lotto.view.failHandler.FailLooper;
import lotto.view.io.IOConsoleHandler;
import lotto.view.io.IOHandler;

public final class LottoControllerFactory {
    private LottoControllerFactory() {}

    public static LottoController createIOConsoleLottoController(){
        IOHandler ioHandler = new IOConsoleHandler();
        LottoInputValidator lottoInputValidator = new LottoInputValidator();
        FailHandler failHandler = new FailLooper();
        LottoView lottoView = new LottoView(ioHandler, lottoInputValidator, failHandler);

        LottoService lottoService = new LottoService();

        return new LottoController(lottoView, lottoService);
    }
}
