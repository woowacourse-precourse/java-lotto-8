package lotto;

import lotto.generator.LottoMachine;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoMachine lottoMachine = new LottoMachine();

        LottoGame game = new LottoGame(inputView, outputView, lottoMachine);
        game.run();
    }
}
