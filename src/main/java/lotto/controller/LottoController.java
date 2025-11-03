package lotto.controller;

import lotto.application.LottoMachine;
import lotto.application.ResultCalculator;
import lotto.domain.Lotto;
import lotto.domain.WinningNumbers;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoController {

    public void run() {
        int purchaseAmount = readPurchaseAmountWithRevalidation();
        List<Lotto> lottos = LottoMachine.generate(purchaseAmount);
        OutputView.printPurchaseResult(lottos);

        WinningNumbers winningNumbers = readWinningWithRevalidation();
        Map<lotto.domain.Rank, Integer> tally = ResultCalculator.tallyRanks(lottos, winningNumbers);

        long totalPrize = ResultCalculator.totalPrize(tally);
        String profitRate = ResultCalculator.profitRate(totalPrize, purchaseAmount);
        OutputView.printStatistics(tally, profitRate);
    }

    // --- step-wise re-input with domain validation ---

    private int readPurchaseAmountWithRevalidation() {
        while (true) {
            try {
                int amount = InputView.readPurchaseAmount();
                // 도메인 규칙 재검증 (1,000원 단위 등) → LottoMachine에서 최종 검증하지만
                // 여기서도 미리 확인해서 해당 단계 재입력 UX 보장
                LottoMachine.generate(amount, () -> List.of(1,2,3,4,5,6)); // dry-run
                return amount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningNumbers readWinningWithRevalidation() {
        while (true) {
            try {
                List<Integer> winning = InputView.readWinningNumbers();
                int bonus = InputView.readBonusNumber();
                return new WinningNumbers(winning, bonus); // 내부에서 범위/중복 검증
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                // 당첨 번호부터 다시
            }
        }
    }
}
