package lotto;

import lotto.config.LottoConfigurator;
import lotto.controller.LottoController;

public class Application {
    public static void main(String[] args) {
        LottoConfigurator configurator = new LottoConfigurator();

        LottoController lottoController = configurator.createLottoController();

        lottoController.run();
    }
}
