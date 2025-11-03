package lotto.View;

import java.util.List;
import lotto.Domain.Lotto;

public class OutputView {
    public void printLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printError(String message) {
        System.out.println(message);
    }
}
