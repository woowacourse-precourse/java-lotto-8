package lotto.view;

import lotto.util.ViewMessages;

public class OutputView {

    public void printLottoQuantity(int quantity){
        System.out.println(String.format(ViewMessages.LOTTO_QUANTITY.get(),quantity));
    }
}
