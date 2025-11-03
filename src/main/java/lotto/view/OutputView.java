package lotto.view;

import lotto.domain.LottoPurchaseAmount;
import lotto.domain.LottoTicket;

public class OutputView {

    private static final String TICKET_BUY_RESULT_FORMAT = "개를 구매했습니다.";

    public void printBuyingLottoQuantity(LottoPurchaseAmount purchaseAmount) {
        System.out.println();
        System.out.println(purchaseAmount.getLottoQuantity() + TICKET_BUY_RESULT_FORMAT);
    }

    public void printLottoTicket(LottoTicket lottoTicket) {
        lottoTicket.getDrawnLotteryNumbers()
                .forEach(System.out::println);
    }

    public void printException(Exception exception) {
        System.out.println(exception.getMessage());
    }

}
