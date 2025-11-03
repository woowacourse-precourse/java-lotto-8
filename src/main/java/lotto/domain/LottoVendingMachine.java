package lotto.domain;

import lotto.exception.ExceptionMessage;
import lotto.exception.LottoException;

import java.util.ArrayList;
import java.util.List;

import static lotto.constants.LottoConstants.LOTTO_UNIT_PRICE;

public class LottoVendingMachine {
    private static final int MAX_QUANTITY = 10;

    private final LottoGenerator lottoGenerator;

    public LottoVendingMachine(LottoGenerator lottoGenerator) {
        this.lottoGenerator = lottoGenerator;
    }

    public List<Lotto> buy(int amount) {
        validateAmount(amount);

        int quantity = amount / LOTTO_UNIT_PRICE;
        validateQuantity(quantity);

        return generateLotto(quantity);
    }

    private void validateAmount(int amount) {
        validateValue(amount);
        validateUnit(amount);
    }

    private void validateValue(int amount) {
        if (amount <= 0) {
            throw LottoException.from(ExceptionMessage.INVALID_AMOUNT_RANGE);
        }
    }

    private void validateUnit(int amount) {
        if (amount % LOTTO_UNIT_PRICE != 0) {
            throw LottoException.from(ExceptionMessage.INVALID_AMOUNT_UNIT, LOTTO_UNIT_PRICE);
        }
    }

    private void validateQuantity(int quantity) {
        if (quantity > MAX_QUANTITY) {
            throw LottoException.from(ExceptionMessage.INVALID_QUANTITY_RANGE, MAX_QUANTITY);
        }
    }

    private List<Lotto> generateLotto(int quantity) {
        List<Lotto> lottos = new ArrayList<>(quantity);
        for (int i = 0; i < quantity; i++) {
            lottos.add(lottoGenerator.generate());
        }
        return lottos;
    }
}
