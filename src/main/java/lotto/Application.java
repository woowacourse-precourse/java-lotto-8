package lotto;

import lotto.service.LottoService;
import lotto.controller.LottoController;

public class Application {
    public static void main(String[] args) {
        LottoService lottoService = new LottoService();
        LottoController lottoController = new LottoController(lottoService);

        lottoController.run();
    }
}
