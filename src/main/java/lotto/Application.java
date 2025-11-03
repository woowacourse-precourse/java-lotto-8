package lotto;

import lotto.controller.LottoController;
import lotto.random.NumberGenerator;
import lotto.random.RandomNumberGenerator;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView input = new InputView();
        OutputView output = new OutputView();
        NumberGenerator generator = new RandomNumberGenerator();
        LottoService service = new LottoService(generator);
        new LottoController(input, output, service).run();
    }
}
