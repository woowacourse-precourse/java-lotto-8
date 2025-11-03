package lotto;

import lotto.controller.Controller;
import lotto.factory.LottoGameControllerFactory;

public class Application {
    public static void main(String[] args) {
        LottoGameControllerFactory factory = new LottoGameControllerFactory();
        Controller controller = factory.create();
        controller.run();
    }
}
