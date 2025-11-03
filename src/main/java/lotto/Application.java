package lotto;

import lotto.controller.LottoGameController;
import lotto.util.LottoGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        LottoGameController gameController = new LottoGameController(
                inputView,
                outputView
        );

        gameController.run();
    }
}
