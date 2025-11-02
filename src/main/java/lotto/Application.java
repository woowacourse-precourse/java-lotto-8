package lotto;

import lotto.controller.LottoController;
import lotto.domain.Money;
import lotto.view.InputView;
import lotto.view.OutputView;
import lotto.domain.Lotto;
import lotto.domain.LottoGenerator;

public class Application {
    public static void main(String[] args) {
        new LottoController().run();
    }
}
