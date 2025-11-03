package lotto;

import lotto.controller.InputParser;
import lotto.controller.LottoController;
import lotto.domain.LottoMachine;
import lotto.infra.RandomNumberGenerator;
import lotto.view.ErrorView;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputParser inputParser = new InputParser();
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        ErrorView errorView = new ErrorView();
        LottoMachine lottoMachine = new LottoMachine(new RandomNumberGenerator());
        LottoController controller = new LottoController(lottoMachine, inputParser, inputView, outputView, errorView);
        controller.run();
    }
}
