package lotto.service;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoGenerator;
import lotto.domain.Lottos;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.domain.WinningResult;

public class LottoService {
    private static final int LOTTO_PRICE = 1000;
    private final LottoGenerator lottoGenerator = new LottoGenerator();

    public Lottos createLottos(int purchaseAmount) {
        int num = purchaseAmount / LOTTO_PRICE;
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            lottos.add(lottoGenerator.generate());
        }
        return new Lottos(lottos);
    }

    public WinningResult calculateResult(Lottos lottos, WinningLotto winningLotto) {
        WinningResult result = new WinningResult();
        for (Lotto lotto : lottos.getLottos()) {
            Rank rank = winningLotto.match(lotto);
            result.addRank(rank);
        }
        return result;
    }
}
