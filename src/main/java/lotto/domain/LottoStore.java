package lotto.domain;

import lotto.Lotto;
import java.util.ArrayList;
import java.util.List;

public class LottoStore {
    public static final int PRICE_PER_TICKET = 1000;

    public List<Lotto> buy(int money) {
        validateMoney(money);

        int count = money / PRICE_PER_TICKET;
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(LottoFactory.createRandom());
        }
        return lottos;
    }

    private void validateMoney(int money) {
        if (money < PRICE_PER_TICKET || money % PRICE_PER_TICKET != 0) {
            throw new IllegalArgumentException("[ERROR] 금액은 1,000원 단위여야 합니다.");
        }
    }
}
