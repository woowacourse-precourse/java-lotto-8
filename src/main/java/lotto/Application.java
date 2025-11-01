package lotto;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        int lottoPrice = InputView.getPurchasePrice();
        int lottoCount = lottoPrice / 1000;
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < lottoCount; i++) {
            lottos.add(Lotto.makeLotto());
        }
        OutputView.printPurchaseLottos(lottos);
        Lotto winner = InputView.getWinner();

        int bonusNumber = InputView.getBonusNumber(winner);
    }
}
