package lotto;

import lotto.controller.LottoController;
import lotto.service.LottoService;
import lotto.view.ExceptionView;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        ExceptionView exceptionView = new ExceptionView();
        LottoService lottoService = new LottoService();

        new LottoController(exceptionView, inputView, outputView, lottoService).run();
    }
}
