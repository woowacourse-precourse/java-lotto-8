package lotto.application;

import lotto.domain.Lotto;

import java.util.ArrayList;
import java.util.List;

public final class LottoMachine {

    private static final int PRICE_PER_TICKET = 1_000;

    private LottoMachine() { }

    public static List<Lotto> generate(int purchaseAmount) {
        return generate(purchaseAmount, new RandomNumberGenerator());
    }

    public static List<Lotto> generate(int purchaseAmount, NumberGenerator generator) {
        validatePurchaseAmount(purchaseAmount);
        int count = purchaseAmount / PRICE_PER_TICKET;

        List<Lotto> result = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            result.add(new Lotto(generator.generate()));
        }
        return result;
    }

    private static void validatePurchaseAmount(int purchaseAmount) {
        if (purchaseAmount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 이상의 양수여야 한다.");
        }
        if (purchaseAmount % PRICE_PER_TICKET != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 한다.");
        }
    }
}
