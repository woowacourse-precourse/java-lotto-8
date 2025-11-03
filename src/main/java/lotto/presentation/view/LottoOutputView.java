package lotto.presentation.view;

import lotto.application.message.GuideMessage;
import lotto.domain.model.PurchasedLotto;

public class LottoOutputView {

    public static void printPurchasedLottos(PurchasedLotto purchasedLotto) {
        System.out.println(purchasedLotto.ticketCount() + GuideMessage.PURCHASE_TICKET_AMOUNT.getMessage());
        purchasedLotto.lottos().forEach(numbers ->
                System.out.println(numbers)
        );
    }

}
