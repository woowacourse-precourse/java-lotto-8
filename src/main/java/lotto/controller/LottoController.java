package lotto.controller;

import static lotto.domain.Rank.FIVE;
import static lotto.domain.Rank.FIVE_BONUS;
import static lotto.domain.Rank.FOUR;
import static lotto.domain.Rank.SIX;
import static lotto.domain.Rank.THREE;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.Result;
import lotto.domain.WinningNumbers;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService lottoService;

    public LottoController(InputView inputView, OutputView outputView, LottoService lottoService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoService = lottoService;
    }

    public void run() {
        try {
            int purchaseAmount = inputView.inputPurchaseAmount();

            List<Lotto> lottos = lottoService.buy(purchaseAmount);
            outputView.outputPurchasedLottos(
                    lottos.stream().map(Lotto::getNumbers).toList()
            );

            List<Integer> winning = inputView.inputWinningNumbers();
            int bonus = inputView.inputBonusNumber();
            WinningNumbers winningNumbers = new WinningNumbers(winning, bonus);

            Result result = lottoService.evaluate(lottos, winningNumbers);

            outputView.outputStatisticsHeader();
            Map<Rank, Integer> counts = result.counts();
            outputView.outputStatistics(
                    counts.getOrDefault(THREE, 0),
                    counts.getOrDefault(FOUR, 0),
                    counts.getOrDefault(FIVE, 0),
                    counts.getOrDefault(FIVE_BONUS, 0),
                    counts.getOrDefault(SIX, 0)
            );

            String profit = lottoService.profitPercent(result, purchaseAmount);
            outputView.outputProfit(profit);
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
            return;
        }
    }
}