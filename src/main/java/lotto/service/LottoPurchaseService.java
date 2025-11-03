package lotto.service;

import lotto.domain.Lotto;

import java.util.List;

import static lotto.LottoConstants.LOTTO_PRICE;

public class LottoPurchaseService {
    private final LottoGenerateService lottoGenerateService;

    public LottoPurchaseService(LottoGenerateService lottoGenerateService) {
        this.lottoGenerateService = lottoGenerateService;
    }

    public List<Lotto> purchase(int budget) {
        validatePurchaseCondition(budget);
        int amount = getPurchaseAmount(budget);
        return lottoGenerateService.generateLottos(amount);
    }

    private static void validatePurchaseCondition(int budget) {
        validateMinimumPurchaseAmount(budget);
        validateDivisibleByLottoPrice(budget);
    }

    private static void validateDivisibleByLottoPrice(int budget) {
        if(budget % LOTTO_PRICE != 0)
            throw new IllegalArgumentException(String.format("[ERROR] 구입 금액은 %,d원 단위로 입력해야 합니다.", LOTTO_PRICE));
    }

    private static void validateMinimumPurchaseAmount(int budget) {
        if(budget < LOTTO_PRICE)
            throw new IllegalArgumentException(String.format("[ERROR] 구입 금액은 %,d원 이상이여야 합니다.", LOTTO_PRICE));
    }

    private int getPurchaseAmount(int budget) {
        return budget / LOTTO_PRICE;
    }
}
