package lotto;

import lotto.controller.LottoGameController;
import lotto.domain.LottoMachine;
import lotto.service.LottoService;
import lotto.validator.InputValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        InputValidator inputValidator = new InputValidator();

        LottoMachine lottoMachine = new LottoMachine();
        LottoService lottoService = new LottoService(lottoMachine);

        LottoGameController gameController = new LottoGameController(
                inputView,
                outputView,
                inputValidator,
                lottoService
        );

        gameController.run();
    }
}
