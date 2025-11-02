package lotto;

import lotto.controller.LottoController;
import lotto.service.LottoService;
import lotto.validator.LottoValidator;

public class Application {
    public static void main(String[] args) {
        LottoService lottoService = new LottoService(new LottoValidator());
        LottoController controller = new LottoController(lottoService);

        controller.run();
    }
}
