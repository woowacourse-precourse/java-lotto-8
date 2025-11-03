package lotto.output;

import lotto.domain.Lotto;
import lotto.domain.Lottos;

public class LottosPrinter {

    public static void print(Lottos lottos) {

        for (Lotto lotto : lottos.getValues()) {
            System.out.println(lotto);
        }
        System.out.println();
    }
}
