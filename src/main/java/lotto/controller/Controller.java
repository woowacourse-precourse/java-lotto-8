package lotto.controller;

import lotto.dto.request.PurchaseMoneyDto;
import lotto.dto.request.RegisterWinningLottoNumberDto;
import lotto.dto.response.LottoResultDto;
import lotto.dto.response.PurchaseResultResponseDto;
import lotto.presentation.view.View;
import lotto.service.LottoFacade;

public class Controller {
    private final View view;
    private final LottoFacade lottoFacade;

    public Controller(View view, LottoFacade lottoFacade) {
        this.view = view;
        this.lottoFacade = lottoFacade;
    }

    public void run() {
        buyLotto();
        registerWinningLottoNumber();
        showLottoResult();
    }

    private void showLottoResult() {
        LottoResultDto lottoResult = lottoFacade.getLottoResult();
        view.displayResult(lottoResult);
    }

    private void registerWinningLottoNumber() {
        boolean success = false;
        while (!success) {
            try {
                String winningNumbers = view.requestWinningNumbers();
                String bonusNumber = view.requestBonusNumbers();

                var registerWinningLottoNumberDto = RegisterWinningLottoNumberDto.of(winningNumbers, bonusNumber);
                lottoFacade.registerWinningLotto(registerWinningLottoNumberDto);
                
                success = true;
            } catch (IllegalArgumentException e) {
                view.displayError(e.getMessage());
            }
        }
    }

    public void buyLotto() {
        boolean success = false;
        while (!success) {
            try {
                String purchaseMoney = view.requestPurchaseMoney();
                PurchaseMoneyDto purchaseMoneyDto = PurchaseMoneyDto.from(purchaseMoney);

                PurchaseResultResponseDto purchaseResultResponseDto = lottoFacade.purchaseLotto(purchaseMoneyDto);
                view.displayPurchaseLotto(purchaseResultResponseDto);

                success = true;
            } catch (IllegalArgumentException e) {
                view.displayError(e.getMessage());
            }
        }
    }
}
