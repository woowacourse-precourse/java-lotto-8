package lotto.domain;

import lotto.dto.Lottos;
import lotto.view.Viewer;

public class LottoGame implements GamePack {

    private final LottoSeller lottoSeller;
    private final LottoPredictor lottoPredictor;
    private final Viewer viewer;

    public LottoGame(LottoSeller lottoSeller, LottoPredictor lottoPredictor, Viewer viewer) {
        this.lottoSeller = lottoSeller;
        this.lottoPredictor = lottoPredictor;
        this.viewer = viewer;
    }

    @Override
    public void start() {
        Lottos lottos = purchaseLottos();
        predictResults(lottos);
    }

    private Lottos purchaseLottos() {
        // 로또 구매 로직 구현
        int money = viewer.readPurchaseAmount();
        return lottoSeller.sellLottos(money);

    }

    private void predictResults(Lottos lottos) {
        // 로또 결과 예측 로직 구현
    }

}
