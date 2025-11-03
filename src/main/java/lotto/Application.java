package lotto;

import lotto.controller.LottoController;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoController controller = new LottoController(inputView, outputView);

        while (true) {
            try {
                controller.run();
                break; // 예외 없이 완료되면 루프 종료
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                // 예외 발생 시 루프 계속 (다시 입력 받기)
            }
        }
    }
}