package lotto;

import java.util.List;

public class LottoIssuerFactory {
    private LottoIssuerFactory() {
    }

    public static LottoIssuer create() {
        LottoPurchasePolicy lottoPurchasePolicy = createLottoPurchasePolicy();
        LottoFactory lottoFactory = createLottoFactory();
        return new LottoIssuer(lottoPurchasePolicy, lottoFactory);
    }

    private static LottoPurchasePolicy createLottoPurchasePolicy() {
        return new LottoPurchasePolicy(1000);
    }

    private static LottoFactory createLottoFactory() {
        return new LottoFactory(createLottoNumberGenerator());
    }

    private static LottoNumberGenerator createLottoNumberGenerator() {
        return new LottoNumberGenerator() {};
    }
}
