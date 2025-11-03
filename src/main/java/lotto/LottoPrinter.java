package lotto;

import java.util.List;

public class LottoPrinter {
    private static final String PURCHASE_MESSAGE = "개를 구매했습니다.";

    public void printLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + PURCHASE_MESSAGE);
        for (Lotto lotto : lottos) {
            printLotto(lotto);
        }
    }

    private void printLotto(Lotto lotto) {
        System.out.println(lotto.getNumbers());
    }
}
