package lotto;

import lotto.controller.LottoController;
import lotto.domain.AutoLottosGenerator;
import lotto.domain.LottosGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottosGenerator lottosGenerator = new AutoLottosGenerator();

        LottoController lottoController = new LottoController(inputView, outputView, lottosGenerator);
        lottoController.run();

        inputView.readClose();
    }
}
