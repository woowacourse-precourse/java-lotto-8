package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Lottos;

public class OutputView {
    public static class MessageConstants {
        private MessageConstants() {}

        public static final String PURCHASE_RESULT = "개를 구매했습니다.";
    }

    public static void printLottos(Lottos lottos) {
        System.out.println(lottos.count()+MessageConstants.PURCHASE_RESULT);
        for (Lotto lotto : lottos.getLottos()) {
            System.out.println(lotto);
        }
    }
}
