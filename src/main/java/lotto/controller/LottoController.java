package lotto.controller;

import lotto.domain.Lotto;
import lotto.service.LottoService;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {
    private final LottoService lottoService = new LottoService();

    public void run() {
        int purchaseAmount = lottoService.inputPurchaseAmount();
        List<Lotto> lottos = lottoService.createLottos(purchaseAmount);
        OutputView.printPurchasedLottos(lottos);

    }
}
