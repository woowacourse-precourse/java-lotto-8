package lotto;

import lotto.model.PurchaseAmount;
import lotto.model.Result;
import lotto.model.WinningNumbers;
import lotto.service.LottoGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            // 1) 구입 금액 1회 입력 및 검증 (재시도 없음)
            PurchaseAmount purchaseAmount = readPurchaseAmount();

            // 2) 발행 및 출력
            List<Lotto> lottos =
                    new LottoGenerator().generateByCount(purchaseAmount.toTicketCount());
            OutputView.printPurchaseResult(lottos);

            // 3) 당첨/보너스 1회 입력 및 검증 (재시도 없음)
            WinningNumbers winningNumbers = readWinningNumbers();

            // 4) 결과 계산 및 통계 출력
            Result result = Result.calculate(lottos, winningNumbers);
            OutputView.printStatistics(result, purchaseAmount.toTicketCount() * 1000);

        } catch (IllegalArgumentException e) {
            // 테스트의 runException(...) 시나리오를 만족: 에러 출력 후 종료
            System.out.println(e.getMessage());
        }
    }

    private static PurchaseAmount readPurchaseAmount() {
        String input = InputView.readLine("구입금액을 입력해 주세요.");
        return PurchaseAmount.from(input);
    }

    private static WinningNumbers readWinningNumbers() {
        String main = InputView.readLine("당첨 번호를 입력해 주세요.");
        String bonus = InputView.readLine("보너스 번호를 입력해 주세요.");
        return WinningNumbers.from(main, bonus);
    }
}
