package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Lottos;

public class OutputView {

    public void printLottoCount(Lottos lottos) {
        System.out.println();
        System.out.println(lottos.getCount() + "개를 구매했습니다.");
    }

    public void printLottos(Lottos lottos) {
        for (Lotto lotto : lottos.getLottos()) {
            System.out.println(lotto.getNumbers());
        }
        System.out.println();
    }

    public void printError(Exception e) {
        System.out.println(e.getMessage());
    }
}
