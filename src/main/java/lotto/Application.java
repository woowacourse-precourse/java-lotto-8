package lotto;

import lotto.model.PurchaseAmount;
import lotto.model.Lotto;
import lotto.service.LottoGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        PurchaseAmount purchaseAmount = readPurchaseAmountWithRetry();
        List<Lotto> lottos = new LottoGenerator().generate(purchaseAmount.toTicketCount() * 1000);
        OutputView.printPurchaseResult(lottos);
        // TODO: 이후 단계에서 당첨 번호 입력 로직으로 이동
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
}
