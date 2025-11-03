package lotto.presentation.controller;

import lotto.application.service.LottoService;
import lotto.domain.model.LottoResult;
import lotto.domain.model.PurchasedLotto;
import lotto.presentation.dto.LottoNumbersDTO;
import lotto.presentation.dto.PurchaseAmountDTO;
import lotto.presentation.view.LottoInputView;
import lotto.presentation.view.LottoOutputView;

public class LottoController {

    LottoService lottoService = new LottoService();

    // 로또 게임 시작
    public void start(){

        try{
            // 구입할 금액을 입력
            PurchaseAmountDTO purchaseAmount = LottoInputView.inputPurchaseAmount();

            // 구입한 금액대로 로또 티켓 구입 및 번호 지정
            lottoService.purchaseLotto(purchaseAmount);

            // 구입한 티켓을 반환 및 출력
            PurchasedLotto purchasedLotto = lottoService.getPurChasedLotto();
            LottoOutputView.printPurchasedLottos(purchasedLotto);

            // 당첨 번호 및 보너스 번호를 입력
            LottoNumbersDTO lottoNumbersDTO = LottoInputView.inputLottoNumbers();

            // 최종 결과 출력
            LottoResult lottoResult = lottoService.getLottoResult(lottoNumbersDTO);
            LottoOutputView.printStatistics(lottoResult);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

    }



}
