package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import java.util.Map;

public class Application {

    private static final LottoService lottoService = new LottoService();

    @SuppressWarnings("SpellingCheckingInspection")
    public static void main(String[] args) {
        int purchasePrice = InputView.getPurchasePrice();
        List<Lotto> lottos = lottoService.buyLottos(purchasePrice);

        OutputView.printPurchaseLottos(lottos);

        Lotto winner = InputView.getWinner();
        int bonusNumber = InputView.getBonusNumber(winner);

        Map<Rank, Integer> results = lottoService.getResult(lottos, winner, bonusNumber);

        OutputView.printLottosResult(results);
        OutputView.printYield(lottoService.calculateYield(results, purchasePrice));

        Console.close();
    }
}
