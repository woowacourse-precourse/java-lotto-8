package lotto;

import lotto.controller.LottoController;
import lotto.service.LottoService;
import lotto.validator.LottoValidator;
import lotto.view.InputManager;

public class Application {
    public static void main(String[] args) {
        InputManager inputManager = new InputManager();
        LottoService lottoService = new LottoService(new LottoValidator());
        LottoController controller = new LottoController(inputManager, lottoService);

        controller.run();
    }
}
