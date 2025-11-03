package lotto;

import lotto.Lotto;
import lotto.model.PurchaseAmount;
import lotto.model.WinningNumbers;
import lotto.service.LottoGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        PurchaseAmount purchaseAmount = readPurchaseAmountWithRetry();
        List<Lotto> lottos = new LottoGenerator().generateByCount(purchaseAmount.toTicketCount());
        OutputView.printPurchaseResult(lottos);

        WinningNumbers winningNumbers = readWinningNumbersWithRetry();
        // TODO: 다음 단계에서 등수 계산 및 통계 출력 로직 추가
    }

    private static PurchaseAmount readPurchaseAmountWithRetry() {
        while (true) {
            try {
                String input = InputView.readLine("구입금액을 입력해 주세요.");
                return PurchaseAmount.from(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static WinningNumbers readWinningNumbersWithRetry() {
        while (true) {
            try {
                String main = InputView.readLine("당첨 번호를 입력해 주세요.");
                String bonus = InputView.readLine("보너스 번호를 입력해 주세요.");
                return WinningNumbers.from(main, bonus);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
