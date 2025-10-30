package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.Prize;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningNumber;

public class LottoMatcher {
    public LottoResult match(Lottos lottos, WinningNumber winningNumber) {
        LottoResult result = new LottoResult();

        for (Lotto userLotto : lottos.getLottos()) {
            Prize prize = winningNumber.match(userLotto);
            result.addPrize(prize);
        }

        return result;
    }
}
