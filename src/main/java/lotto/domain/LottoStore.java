package lotto.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class LottoStore {

    private static final int UNIT = 1000;

    private final NumberGenerator generator;

    public LottoStore(NumberGenerator generator) {
        this.generator = generator;
    }

    private void validateAmount(int amount) {
        if (amount < UNIT || amount % UNIT != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위 이상이어야 합니다.");
        }
    }
}
