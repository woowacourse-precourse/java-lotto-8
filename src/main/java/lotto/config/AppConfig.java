package lotto.config;

import lotto.controller.LottoController;
import lotto.model.generator.LottoNumberGenerator;
import lotto.model.generator.LottoNumberGeneratorImpl;
import lotto.service.LottoServiceImpl;
import lotto.validation.ValidationFacade;
import lotto.view.InputView;
import lotto.view.OutputView;

public class AppConfig {

    private AppConfig() {}

    private static class Holder {
        private static final AppConfig INSTANCE = new AppConfig();
    }

    public static AppConfig getInstance() {
        return Holder.INSTANCE;
    }

    private final LottoNumberGenerator lottoNumberGenerator = new LottoNumberGeneratorImpl();
    private final LottoServiceImpl lottoServiceImpl = new LottoServiceImpl(lottoNumberGenerator);
    private final ValidationFacade validationFacade = new ValidationFacade();
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    private final LottoController lottoController = new LottoController(
            inputView,
            outputView,
            lottoServiceImpl,
            validationFacade
    );

    public LottoController lottoController() {
        return lottoController;
    }
}
