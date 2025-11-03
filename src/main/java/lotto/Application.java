package lotto;

import lotto.controller.LottoController;

/**
 * 로또 게임 애플리케이션의 메인 클래스.
 * 프로그램의 실행 시작점이다.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.11.03
 */
public class Application {
    /**
     * 애플리케이션의 메인 메서드.
     * LottoController를 생성하고 실행한다.
     *
     * @param args 커맨드 라인 인자 (사용하지 않음)
     */
    public static void main(String[] args) {
        LottoController lottoController = new LottoController();
        lottoController.run();
    }
}