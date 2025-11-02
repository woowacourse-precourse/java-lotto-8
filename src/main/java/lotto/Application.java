package lotto;

import lotto.app.LottoGame;
import lotto.view.InputView;

public class Application {
    public static void main(String[] args) {
        try {
            new LottoGame().run();
        } finally {
            InputView.close();
        }
    }
}
