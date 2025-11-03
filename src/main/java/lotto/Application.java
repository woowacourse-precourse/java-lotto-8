package lotto;

import lotto.view.InputView;
import lotto.view.OutputView;
import lotto.controller.LottoController;

public class Application {
    public static void main(String[] args) {

        OutputView outputView = new OutputView();
        InputView inputView = new InputView();
        LottoController lottoController = new LottoController(inputView, outputView);
        lottoController.playLottery();

    }
}
