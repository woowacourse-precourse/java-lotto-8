package lotto.interfaces.adapter.outbound.output;

import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.Result;

import java.util.List;

public interface LottoOutput {
    void askPurchaseMoneyPrompt();

    void purchaseLottoCountDisplay(long purchaseCount);

    void purchaseLottoTicketsDisplay(List<LottoRow> lottoRows);

    void askWinningLottoPrompt();

    void askBonusNumberPrompt();

    void resultDisplay(Result result);

    void exceptionDisplay(String message);
}
