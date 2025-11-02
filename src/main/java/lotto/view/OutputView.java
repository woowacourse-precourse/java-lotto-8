package lotto.view;

import lotto.domain.Lotto;
import java.util.List;

public class OutputView {

    public void printPurchaseCount(int count) {
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> tickets) {
        for (Lotto lotto : tickets) {
            System.out.println(lotto);
        }
    }

}
