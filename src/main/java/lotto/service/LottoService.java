package lotto.service;

import java.util.List;
import lotto.domain.LottoGenerator;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;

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
