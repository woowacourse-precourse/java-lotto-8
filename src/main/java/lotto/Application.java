package lotto;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Application {

    private static final LottoService lottoService = new LottoService();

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

        Map<Rank, Integer> results = lottoService.getResult(lottos, winner, bonusNumber);
        OutputView.printLottosResult(results);
        OutputView.printYield(lottoService.calculateYield(results, lottoPrice));
    }
}
