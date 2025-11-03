package lotto.domain;

import java.util.List;
import java.util.stream.IntStream;
import lotto.exception.ExceptionMessage;

public class LottoStore {

    public static final int LOTTO_PRICE = 1_000;
    private static final int LOTTO_PRICE_MIN_RANGE = 1_000;
    private static final int LOTTO_PRICE_MAX_RANGE = 100_000;

    private final LottoGenerator lottoGenerator;

    public LottoStore(LottoGenerator lottoGenerator) {
        this.lottoGenerator = lottoGenerator;
    }

    public Lottos issueTickets(int purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);
        int lottoQuantity = purchaseAmount / LOTTO_PRICE;
        return createLottos(lottoQuantity);
    }

    private void validatePurchaseAmount(int purchaseAmount) {
        validateUnit(purchaseAmount);
        validateRange(purchaseAmount);
    }

    private void validateUnit(int purchaseAmount) {
        if (hasRemainder(purchaseAmount)) {
            throw new IllegalArgumentException(ExceptionMessage.WRONG_PURCHASE_AMOUNT_UNIT.getMessage());
        }
    }

    private boolean hasRemainder(int purchaseAmount) {
        return purchaseAmount % LOTTO_PRICE != 0;
    }

    private void validateRange(int purchaseAmount) {
        if (isOutOfRange(purchaseAmount)) {
            throw new IllegalArgumentException(ExceptionMessage.PURCHASE_AMOUNT_OUT_OF_RANGE.getMessage());
        }
    }

    private boolean isOutOfRange(int purchaseAmount) {
        return purchaseAmount < LOTTO_PRICE_MIN_RANGE || purchaseAmount > LOTTO_PRICE_MAX_RANGE;
    }

    private Lottos createLottos(int lottoQuantity) {
        List<Lotto> lottos = IntStream.range(0, lottoQuantity)
                .mapToObj(quantity -> lottoGenerator.generate())
                .toList();
        return new Lottos(lottos);
    }
}
