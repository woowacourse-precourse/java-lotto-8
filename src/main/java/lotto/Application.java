package lotto;

import lotto.controller.LottoGameController;
import lotto.io.InputView;
import lotto.io.OutputFormatter;
import lotto.io.OutputView;
import lotto.service.LottoGameService;

public class Application {

    private LottoGameController gameController;

    public static void main(String[] args) {
        LottoGameController controller =
                new LottoGameController(
                        new InputView(),
                        new OutputView(),
                        new OutputFormatter(),
                        new LottoGameService()
                );

        controller.run();
    }
}
