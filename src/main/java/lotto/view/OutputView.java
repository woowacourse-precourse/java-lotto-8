package lotto.view;

import java.util.*;
import lotto.domain.Lotto;

public class OutputView {
    public void displayPurchaseDetails(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void displayWinningStatistics() {
        System.out.println("\n" + "당첨 통계\n" + "---");
    }
}
