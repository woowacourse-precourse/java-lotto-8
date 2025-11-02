package lotto.view;

import lotto.domain.Lotto;
import java.util.List;

public class OutputHandler {
    private static final String PURCHASE_FORMAT = "%d개를 구매했습니다.";
    private static final String LOTTO_FORMAT = "%s";

    public void printPurchaseMessage(int quantity) {
        System.out.println();
        System.out.printf(PURCHASE_FORMAT, quantity);
        System.out.println();
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(formatLotto(lotto));
        }
    }

    private String formatLotto(Lotto lotto) {
        return String.format(LOTTO_FORMAT, lotto.getNumbers().toString());
    }
}
