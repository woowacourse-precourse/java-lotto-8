package lotto;

import lotto.controller.LottoController;

/*
 * 프로그램의 시작점.
 * 컨트롤러 run()을 호출해 시작한다.
 */
public class Application {
    public static void main(String[] args) {
        new LottoController().run();
    }
}
