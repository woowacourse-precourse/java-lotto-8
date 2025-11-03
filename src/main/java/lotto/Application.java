package lotto;

import controller.LottoController;

public class Application {
    public static void main(String[] args) {
        LottoController simulation = new LottoController();
        simulation.runLotto();
    }
}
