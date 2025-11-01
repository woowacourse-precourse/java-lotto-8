package lotto.controller;

import lotto.model.*;
import lotto.util.LottoGenerator;

import java.util.List;

public class LottoGame {
    private static final int LOTTO_PRICE = 1000;
    
    private final LottoGenerator lottoGenerator;

    public LottoGame() {
        this.lottoGenerator = new LottoGenerator();
    }

    // 구입 금액으로 로또를 구매
    public List<Lotto> purchaseLottos(int amount) {
        PurchaseAmount purchaseAmount = new PurchaseAmount(amount);
        int lottoCount = purchaseAmount.getLottoCount();
        
        return lottoGenerator.generate(lottoCount);
    }

    // 당첨 결과 계산
    public LottoResult calculateResult(List<Lotto> lottos, WinningNumbers winningNumbers) {
        return new LottoResult(lottos, winningNumbers);
    }

    // 수익률 계산
    public double calculateProfitRate(List<Lotto> lottos, WinningNumbers winningNumbers, int purchaseAmount) {
        LottoResult result = calculateResult(lottos, winningNumbers);
        return result.calculateProfitRate(purchaseAmount);
    }
}