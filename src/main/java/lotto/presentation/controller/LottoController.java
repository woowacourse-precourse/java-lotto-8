package lotto.presentation.controller;

import lotto.application.service.LottoService;
import lotto.presentation.dto.PurchaseAmountDTO;
import lotto.presentation.view.LottoInputView;
import lotto.presentation.view.LottoOutputView;

public class LottoController {

    LottoService lottoService = new LottoService();

    // 로또 게임 시작
    public void play(){

        // 구입할 금액을 입력
        PurchaseAmountDTO purchaseAmount = LottoInputView.inputPurchaseAmount();

        lottoService.purchaseLotto(purchaseAmount);

        LottoOutputView lottoOutputView = new LottoOutputView();


    }



}
