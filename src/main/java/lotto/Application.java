package lotto;

import lotto.controller.AppController;
import lotto.controller.LottoController;

public class Application {
    public static void main(String[] args) {
        LottoController lottoController = AppController.run();
        lottoController.start();
    }
}
