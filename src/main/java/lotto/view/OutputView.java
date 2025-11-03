package lotto.view;

import java.util.List;
import lotto.domain.Lotto;

public class OutputView {
    public void writeLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void writeError(String errorMessage) {
        System.out.println(errorMessage);
    }
}
