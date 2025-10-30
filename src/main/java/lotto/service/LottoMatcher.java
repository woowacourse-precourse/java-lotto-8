package lotto.service;

import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.Prize;
import lotto.domain.WinningNumber;

public class LottoMatcher {
    public LottoResult match(Lottos lottos, WinningNumber winningNumber) {
        LottoResult result = new LottoResult();

        lottos.forEach(userNumber -> {
            Prize prize = winningNumber.match(userNumber);
            result.addPrize(prize);
        });

        return result;
    }
}
