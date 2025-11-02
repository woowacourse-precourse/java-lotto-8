package lotto.domain;

import java.util.stream.Collectors;
import lotto.config.LottoConfig;
import lotto.exception.ErrorMessage;

import java.util.stream.IntStream;

public class LottoStore {
    private static final int LOTTO_PRICE = LottoConfig.LOTTO_PRICE.getValue();

    private final LottoNumberGenerator lottoNumberGenerator;

    public LottoStore(LottoNumberGenerator lottoNumberGenerator) {
        this.lottoNumberGenerator = lottoNumberGenerator;
    }

    public Lottos purchaseLotto(int purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);
        int numberOfLotto = calculateLottoCount(purchaseAmount);

        return issueLotto(numberOfLotto);
    }

    private Lottos issueLotto(int count) {
        return IntStream.range(0, count)
                .mapToObj(i -> new Lotto(lottoNumberGenerator.generate()))
                .collect(Collectors.collectingAndThen(Collectors.toList(), Lottos::new));
    }

    private int calculateLottoCount(int purchaseAmount) {
        return purchaseAmount / LOTTO_PRICE;
    }

    private void validatePurchaseAmount(int purchaseAmount) {
        validateMinimumAmount(purchaseAmount);
        validateAmountUnit(purchaseAmount);
    }

    private void validateMinimumAmount(int purchaseAmount) {
        if (purchaseAmount < LOTTO_PRICE) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_PURCHASE_AMOUNT_MINIMUM.getMessage(LOTTO_PRICE)
            );
        }
    }

    private void validateAmountUnit(int purchaseAmount) {
        if (purchaseAmount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_PURCHASE_AMOUNT_UNIT.getMessage(LOTTO_PRICE)
            );
        }
    }
}

