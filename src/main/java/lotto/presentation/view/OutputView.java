package lotto.presentation.view;

import lotto.dto.response.LottoResultDto;
import lotto.dto.response.PurchaseResultResponseDto;

public interface OutputView {
    void displayPurchaseLotto(PurchaseResultResponseDto purchaseResultResponseDto);

    void displayResult(LottoResultDto lottoResultDto);

    void displayError(String message);
}
