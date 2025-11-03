package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Lottos;

public class OutputView {
    private static final String LOTTO_PRINT_MESSAGE = "\n%d개를 구매했습니다.";

    public void printLottos(Lottos lottos) {
        System.out.println(String.format(LOTTO_PRINT_MESSAGE, lottos.getCount()));
        for (Lotto lotto : lottos.getLottos()) {
            System.out.println(lotto.getNumbers());
        }
    }
}
