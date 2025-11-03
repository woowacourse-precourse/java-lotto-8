package lotto;

import lotto.model.PurchaseAmount;
import lotto.view.InputView;

public class Application {
    public static void main(String[] args) {
        PurchaseAmount purchaseAmount = readPurchaseAmountWithRetry();
        // TODO: 이후 단계에서 purchaseAmount.toTicketCount()로 로또 발행 로직 연결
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
