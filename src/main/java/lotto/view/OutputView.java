package lotto.view;

import lotto.Lotto;
import lotto.Lottos;

public class OutputView {
    private OutputView() {
    }
    public static void printLottos(Lottos lottos) {
        System.out.println("8개를 구매했습니다.");
        for (Lotto lotto : lottos.getLottos()) {
            System.out.println(lotto.getNumbers());
        }
    }
}
