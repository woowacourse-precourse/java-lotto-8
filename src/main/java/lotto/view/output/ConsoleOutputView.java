package lotto.view.output;

import static lotto.constant.Message.Error.ERROR_PREFIX;
import static lotto.constant.Message.Output.PURCHASE_MESSAGE_FORMAT;

import lotto.domain.PurchasedLottos;
import lotto.util.LottoFormatter;

public class ConsoleOutputView implements OutputView {

    @Override
    public void printPurchasedLottos(PurchasedLottos purchasedLottos) {
        printPurchasedLottoCount(purchasedLottos);
        printLottoNumbers(purchasedLottos);
        printLineBreak();
    }

    private void printPurchasedLottoCount(PurchasedLottos purchasedLottos) {
        System.out.printf(PURCHASE_MESSAGE_FORMAT, purchasedLottos.size());
    }

    private void printLottoNumbers(PurchasedLottos purchasedLottos) {
        purchasedLottos.getLottos()
                .forEach(lotto -> System.out.println(LottoFormatter.format(lotto)));
    }

    private void printLineBreak() {
        System.out.println();
    }

    @Override
    public void printErrorMessage(String message) {
        System.out.println(ERROR_PREFIX + message);
    }
}
