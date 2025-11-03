package lotto.service;

import lotto.Lotto;
import lotto.support.NumberGenerator;
import java.util.ArrayList;
import java.util.List;

public class LottoMachine {
    private static final int LOTTO_PRICE = 1000;
    private static final String ERROR_PREFIX = "[ERROR]";

    private final NumberGenerator generator;

    public LottoMachine(NumberGenerator generator) {
        this.generator = generator;
    }

    public int countByAmount(int amount) {
        validateAmount(amount);
        return amount / LOTTO_PRICE;
    }

    public List<Lotto> issue(int amount) {
        int count = countByAmount(amount);
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            lottos.add(new Lotto(generator.generateSix()));
        }
        return lottos;
    }

    private void validateAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 금액은 1원 이상이어야 합니다.");
        }
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 구매 금액은 1,000원 단위여야 합니다.");
        }
    }
}
