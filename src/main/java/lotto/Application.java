package lotto;

import lotto.controller.LottoController;
import lotto.service.LottoResultService;
import lotto.service.LottoService;

public class Application {
    public static void main(String[] args) {
        LottoService lottoService = new LottoService();
        LottoResultService lottoResultService = new LottoResultService();
        LottoController lottoController = new LottoController(lottoService, lottoResultService);
        lottoController.run();
    }
}
