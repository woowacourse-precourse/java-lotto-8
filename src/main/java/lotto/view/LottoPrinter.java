package lotto.view;

import java.util.Arrays;
import java.util.List;
import lotto.domain.Lotto;

public class LottoPrinter {
    public static void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(Arrays.toString(lotto.getNumbers().toArray()));
        }
    }
}
