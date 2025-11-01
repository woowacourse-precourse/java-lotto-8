package lotto;

import lotto.config.AppConfig;
import lotto.controller.LottoController;
import lotto.service.LottoService;
import lotto.service.WinningResult;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        AppConfig.getLottoController().run();
    }
}
