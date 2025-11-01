package lotto.view.output;

import lotto.domain.PurchasedLottos;

public interface OutputView {

    void printPurchasedLottos(PurchasedLottos lottos);

    void printErrorMessage(String message);
}
