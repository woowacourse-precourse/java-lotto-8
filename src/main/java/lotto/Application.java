package lotto;

import lotto.controller.LottoController;

/**
 * 로또 애플리케이션의 메인 진입점 클래스.
 * <p>
 * 이 클래스의 주된 역할은 {@link LottoController}를 생성하고, 'run' 메서드를 호출하여 애플리케이션을 시작하는 것입니다.
 */
public class Application {
    /**
     * {@link LottoController}를 생성하고 애플리케이션을 실행합니다.
     *
     * @param args 프로그램 실행 시 전달되는 인자 (현재 사용되지 않음)
     */
    public static void main(String[] args) {
        LottoController lottoController = new LottoController();

        lottoController.run();
    }
}
