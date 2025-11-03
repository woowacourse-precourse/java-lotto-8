package lotto;

import lotto.controller.LottoController;
import lotto.service.LottoIssuer;
import lotto.service.LottoService;
import lotto.service.NumberGenerator;
import lotto.service.RandomNumberGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        NumberGenerator numberGenerator = new RandomNumberGenerator();
        LottoIssuer lottoIssuer = new LottoIssuer(numberGenerator);
        LottoService lottoService = new LottoService(lottoIssuer);

        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        LottoController lottoController = new LottoController(inputView, outputView, lottoService);

        lottoController.run();
    }
}
