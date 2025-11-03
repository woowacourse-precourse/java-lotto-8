package lotto;

import lotto.controller.LottoController;
import lotto.generator.LottoGenerator;
import lotto.generator.RandomLottoGenerator;
import lotto.model.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoGenerator lottoGenerator = new RandomLottoGenerator();
        LottoService lottoService = new LottoService(lottoGenerator);

        LottoController lottoController = new LottoController(inputView,outputView, lottoService);

        lottoController.run();
    }
}
