package lotto.controller;

import lotto.domain.Lottos;
import lotto.service.LottoService;
import lotto.view.InputView;

public class LottoController {
    private final InputView inputView = new InputView();
    private final LottoService lottoService = new LottoService();

    public void run() {
        int purchaseAmount = inputView.getPurchaseAmount();
        Lottos lottos = lottoService.createLottos(purchaseAmount);
    }
}
