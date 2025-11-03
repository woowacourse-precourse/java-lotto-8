package lotto.application;

import lotto.Lotto;

import java.util.ArrayList;
import java.util.List;

import static lotto.support.Constants.PRICE_PER_TICKET;
import static lotto.support.Messages.ERR_AMOUNT_POSITIVE;
import static lotto.support.Messages.ERR_AMOUNT_UNIT;

public final class LottoMachine {

    private LottoMachine() { }

    public static void validatePurchaseAmount(int purchaseAmount) {
        if (purchaseAmount <= 0) throw new IllegalArgumentException(ERR_AMOUNT_POSITIVE);
        if (purchaseAmount % PRICE_PER_TICKET != 0) throw new IllegalArgumentException(ERR_AMOUNT_UNIT);
    }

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
}
