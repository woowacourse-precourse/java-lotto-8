package lotto;

import lotto.controller.LottoController;
import lotto.service.LottoNumberGenerator;
import lotto.service.LottoService;

public class Application {
    public static void main(String[] args) {

        LottoNumberGenerator numberGenerator = new LottoNumberGenerator();
        LottoService lottoService = new LottoService(numberGenerator);
        LottoController lottoController = new LottoController(lottoService);


        lottoController.run();
    }
}
