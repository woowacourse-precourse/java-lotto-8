package lotto.config;

import lotto.controller.LottoController;
import lotto.domain.LottoGenerator;
import lotto.domain.LottoResultChecker;
import lotto.domain.LottoVendingMachine;
import lotto.view.LottoInputView;
import lotto.view.LottoOutputView;

public class AppConfig {
    public static LottoController createController() {
        return new LottoController(
                new LottoInputView(),
                new LottoOutputView(),
                new LottoVendingMachine(new LottoGenerator()),
                new LottoResultChecker()
        );
    }
}
