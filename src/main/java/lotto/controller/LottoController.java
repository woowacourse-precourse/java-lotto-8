package lotto.controller;

import lotto.service.LottoService;

public class LottoController {
    private final LottoService lottoService = new LottoService();

    public void run() {
        int purchaseAmount = lottoService.inputPurchaseAmount();
        int lottoCount = lottoService.calculateLottoCount(purchaseAmount);

    }
}
