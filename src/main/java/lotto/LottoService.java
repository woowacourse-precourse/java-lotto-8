package lotto;

import java.util.List;

public class LottoService {
    private final LottoGenerator lottoGenerator;

    public LottoService(LottoGenerator lottoGenerator) {
        this.lottoGenerator = lottoGenerator;
    }

    public Lottos generateLottos(PurchaseAmount purchaseAmount) {
        return lottoGenerator.generateLottos(purchaseAmount);
    }

    public LottoResult calculateResult(Lottos lottos, WinningNumbers winningNumbers, PurchaseAmount purchaseAmount) {
        List<Rank> ranks = lottos.compareLottos(winningNumbers);
        return new LottoResult(ranks, purchaseAmount);
    }
}
