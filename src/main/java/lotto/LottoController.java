package lotto;

import java.util.List;
import java.util.Map;
import lotto.domain.model.Lotto;
import lotto.domain.model.LottoPurchaseAmount;
import lotto.domain.model.LottoTickets;
import lotto.domain.model.Rank;
import lotto.domain.model.WinningNumber;
import lotto.domain.service.LottoGenerator;
import lotto.domain.service.LottoPurchaseService;
import lotto.domain.service.PrizeCalculator;
import lotto.domain.service.RankEvaluator;
import lotto.ui.InputView;
import lotto.ui.OutputView;
import lotto.ui.BonusNumberParser;
import lotto.ui.MoneyParser;
import lotto.ui.WinningNumberParser;


public class LottoController {

    private final LottoPurchaseService purchaseService = new LottoPurchaseService(new LottoGenerator());
    private final RankEvaluator rankEvaluator = new RankEvaluator();
    private final PrizeCalculator prizeCalculator = new PrizeCalculator();

    public void run() {
        // 1. 구입 금액 입력(에러 시 동일 단계부터 재입력)
        LottoPurchaseAmount purchaseAmount = readPurchaseAmount();

        // 2. 로또 구매 및 출력
        LottoTickets tickets = purchaseService.purchase(purchaseAmount);
        OutputView.printPurchaseCount(tickets.size());
        OutputView.printTickets(
                tickets.getTickets().stream()
                        .map(Lotto::getNumbers)
                        .toList()
        );

        // 3. 당첨 번호 + 보너스 입력(각 단계별로 에러 시 해당 단계부터 재입력)
        WinningNumber winningNumber = readWinningNumberAndBonus();

        // 4. 당첨 결과 집계
        Map<lotto.domain.model.Rank, Integer> rankCounts = rankEvaluator.rankEvaluate(tickets, winningNumber);

        // 5. 출력
        OutputView.printStatisticsHeader();
        rankCounts.entrySet().stream()
                .filter(entry -> entry.getKey() != Rank.NONE)
                .forEach(entry ->
                        OutputView.printRankResult(entry.getKey().getMessageFormat(), entry.getValue())
                );

        // 7. 수익률 출력
        double profitRate = prizeCalculator.calculateProfitRate(rankCounts, purchaseAmount);
        OutputView.printProfit(profitRate);
    }

    private LottoPurchaseAmount readPurchaseAmount() {
        while (true) {
            try {
                OutputView.printPurchasePrompt();
                String raw = InputView.readPurchaseAmount();
                return MoneyParser.parse(raw);
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private WinningNumber readWinningNumberAndBonus() {
        List<Integer> winningNumbers;
        while (true) {
            try {
                OutputView.printWinningNumberPrompt();
                winningNumbers = WinningNumberParser.parse(InputView.readWinningNumbers());
                break;
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }

        while (true) {
            try {
                OutputView.printBonusNumberPrompt();
                int bonus = BonusNumberParser.parse(InputView.readBonusNumber());
                return new WinningNumber(winningNumbers, bonus);
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }
}
