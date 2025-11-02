package lotto;

import lotto.controller.LottoController;
import lotto.service.LottoMachine;
import lotto.service.ProfitCalculator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        LottoController controller = createController();
        controller.run();
    }

    private static LottoController createController() {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoMachine lottoMachine = new LottoMachine();
        ProfitCalculator profitCalculator = new ProfitCalculator();

        return new LottoController(inputView, outputView, lottoMachine, profitCalculator);
    }
}
