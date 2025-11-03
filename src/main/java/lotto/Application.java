package lotto;

import lotto.config.AppConfig;
import lotto.controller.LottoController;

public class Application {
    public static void main(String[] args) {
        AppConfig cfg = new AppConfig();
        LottoController lottoController = new LottoController(cfg.lottoService());
        lottoController.run();
    }
}
