package lotto;

import lotto.controller.LottoController;

/**
 * 애플리케이션의 메인 클래스입니다.
 */
public class Application {
    public static void main(String[] args) {
        LottoController lottoGame = new LottoController();
        lottoGame.run();
    }
}
