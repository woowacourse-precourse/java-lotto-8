package lotto.domain;

import java.util.ArrayList;
import java.util.List;
import lotto.Lotto;

public class LottoSeller {

    private static final int LOTTO_PRICE = 1_000;
    private final LottoGenerateStrategy defaultStrategy;

    public LottoSeller(LottoGenerateStrategy defaultStrategy) {
        this.defaultStrategy = defaultStrategy;
    }

    public Lottos sellLottos(int money) {
        validatePrice(money);
        int ticketCount = money / LOTTO_PRICE;
        return generateLottos(ticketCount);
    }

    private Lottos generateLottos(int ticketCount) {
        List<Lotto> lottoList = new ArrayList<>();
        for (int i = 0; i < ticketCount; i++) {
            lottoList.add(defaultStrategy.generateLotto());
        }
        return new Lottos(lottoList);
    }

    private void validatePrice(int money) {
        validateMinimum(money);
        validatePurchaseAmount(money);
    }

    private void validatePurchaseAmount(int money) {
        if (money % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    private void validateMinimum(int money) {
        if (money < LOTTO_PRICE) {
            throw new IllegalArgumentException("구입 금액은 최소 1,000원 이상이어야 합니다.");
        }
    }
}
