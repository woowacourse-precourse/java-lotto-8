package lotto.view;

import static lotto.enums.InfoMessages.SHOW_PURCHASE_QUANTITY;

public class OutputView {
    public void printPurchasedLotto(long lottoNum, String purchasedLotto) {
        System.out.println(SHOW_PURCHASE_QUANTITY.format(lottoNum));
        System.out.println(purchasedLotto);
    }
}
