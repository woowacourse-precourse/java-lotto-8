package lotto;

import java.util.List;

public class LottoIssuer {

    private final LottoPurchasePolicy purchasePolicy;
    private final LottoFactory lottoFactory;

    public LottoIssuer(LottoPurchasePolicy purchasePolicy, LottoFactory lottoFactory) {
        this.purchasePolicy = purchasePolicy;
        this.lottoFactory = lottoFactory;
    }

    public List<Lotto> issue(int amount) {
        int count = purchasePolicy.calculatePurchasableCount(amount);
        return lottoFactory.createAuto(count);
    }
}
