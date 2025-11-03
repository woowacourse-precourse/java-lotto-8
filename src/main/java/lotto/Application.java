package lotto;

import lotto.controller.LottoController;
import lotto.domain.LottoMachine;
import lotto.generator.RandomLottoGenerator;
import lotto.view.input.ConsoleInputView;
import lotto.view.input.InputView;
import lotto.view.output.ConsoleOutputView;
import lotto.view.output.OutputView;

public class Application {

    public static void main(String[] args) {
        InputView inputView = new ConsoleInputView();
        OutputView outputView = new ConsoleOutputView();
        LottoMachine lottoMachine = new LottoMachine(new RandomLottoGenerator());

        LottoController controller = new LottoController(inputView, outputView, lottoMachine);
        controller.run();
    }
}
