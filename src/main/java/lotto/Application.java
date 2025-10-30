package lotto;

import lotto.controller.LottoController;
import lotto.view.InputView;
import lotto.view.OutView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        InputView inputView = new InputView();
        OutView outView = new OutView();
        LottoController lottoController = new LottoController(inputView, outView);
        lottoController.execute();
    }
}
