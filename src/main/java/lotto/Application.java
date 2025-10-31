package lotto;

import lotto.controller.LottoController;
import lotto.validate.Input.InputValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        InputValidator inputValidator = new InputValidator();
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        LottoController lottoController = new LottoController(inputView, outputView, inputValidator);
        lottoController.run();
    }
}
