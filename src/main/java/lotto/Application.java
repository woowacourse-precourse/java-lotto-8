package lotto;

import lotto.controller.LottoController;
import lotto.service.LottoResultService;
import lotto.util.LottoGenerator;
import lotto.util.Parser;
import lotto.util.Splitter;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        LottoController controller = new LottoController(
                new InputView(),
                new OutputView(),
                new Splitter(),
                new Parser(),
                new LottoGenerator(),
                new LottoResultService()
        );
        controller.run();
    }
}
