package lotto.view.output;

import static lotto.constant.Message.Error.ERROR_PREFIX;
import static lotto.constant.Message.Output.PURCHASE_MESSAGE_FORMAT;

import lotto.domain.PurchasedLottos;
import lotto.util.LottoFormatter;

public class ConsoleOutputView implements OutputView {

    @Override
    public void printPurchasedLottos(PurchasedLottos purchasedLottos) {
        System.out.printf(PURCHASE_MESSAGE_FORMAT, purchasedLottos.size());
        purchasedLottos.getLottos()
                .forEach(lotto -> System.out.println(LottoFormatter.format(lotto)));
    }

    @Override
    public void printErrorMessage(String message) {
        System.out.println(ERROR_PREFIX + message);
    }
}
