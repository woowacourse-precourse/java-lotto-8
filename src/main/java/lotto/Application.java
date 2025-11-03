package lotto;

import lotto.domain.GameController;
import lotto.factory.Factory;

public class Application {

    public static void main(String[] args) {
        GameController gameController = Factory.gameController();
        gameController.run();

    }
}
