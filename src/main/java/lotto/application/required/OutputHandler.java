package lotto.application.required;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.PayAmount;

import java.util.List;

public interface OutputHandler {
    public void showPurchasedLotteries(List<Lotto> allLottos);
    public void showResult(LottoResult result, PayAmount payAmount);
}
