package lotto.view;

import lotto.domain.LottoPurchaseAmount;
public class OutputView {

    private static final String TICKET_BUY_RESULT_FORMAT = "개를 구매했습니다.";

    public void printBuyingLottoQuantity(LottoPurchaseAmount purchaseAmount) {
        System.out.println();
        System.out.println(purchaseAmount.getLottoQuantity() + TICKET_BUY_RESULT_FORMAT);
    }
    public void printException(Exception exception) {
        System.out.println(exception.getMessage());
    }

}
