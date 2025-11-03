package lotto.domain.GamePack;

import lotto.domain.LottoPredictor;
import lotto.domain.LottoSeller;
import lotto.domain.Lottos;
import lotto.domain.Result;
import lotto.factory.Factory;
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
        viewer.printLottos(lottos);
        predictResults(lottos);
    }

    private Lottos purchaseLottos() {
        int money = viewer.readPurchaseAmount();
        return lottoSeller.sellLottos(money);
    }

    private void predictResults(Lottos lottos) {
        // 로또 결과 예측 로직 구현
        Result result = lottoPredictor.predict(lottos, Factory.customStrategy());
        viewer.printResult(result);
    }

}
