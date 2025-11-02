package lotto.view;

import java.util.List;
import lotto.model.Lotto;

public class OutputView {
    private final String purchasedLottoMessage = "개를 구매했습니다.";

    public void purchasedLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + purchasedLottoMessage);

        lottos.forEach((lotto -> {
            System.out.println(lotto.get());
        }));
    }
}
