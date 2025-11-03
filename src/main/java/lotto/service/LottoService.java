package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.model.Lotto;
import lotto.domain.model.Lottos;
import lotto.domain.model.WinningLotto;
import lotto.domain.result.LottoResult;
import lotto.config.constants.ErrorMessage;
import lotto.config.constants.LottoConstants;

import java.util.List;

public class LottoService {

    public Lottos purchaseLottos(int purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);
        int count = purchaseAmount / LottoConstants.LOTTO_PRICE;

        List<Lotto> purchasedLottos = issueLottos(count);
        return new Lottos(purchasedLottos);
    }

    private void validatePurchaseAmount(int purchaseAmount) {
        validateAmountIsPositive(purchaseAmount);
        validateAmountIsDivisibleByPrice(purchaseAmount);
    }

    private void validateAmountIsPositive(int purchaseAmount) {
        if (purchaseAmount <= LottoConstants.ZERO_INT) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.ERROR_PURCHASE_AMOUNT_POSITIVE);
        }
    }

    private void validateAmountIsDivisibleByPrice(int purchaseAmount) {
        if (purchaseAmount % LottoConstants.LOTTO_PRICE != LottoConstants.ZERO_INT) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.ERROR_PURCHASE_AMOUNT_UNIT);
        }
    }

    private List<Lotto> issueLottos(int count) {
        List<Lotto> purchasedLottos = new java.util.ArrayList<>();
        for (int i = 0; i < count; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(LottoConstants.MIN_NUMBER, LottoConstants.MAX_NUMBER, LottoConstants.COUNT_OF_NUMBERS);
            Lotto lotto = new Lotto(numbers);
            purchasedLottos.add(lotto);
        }
        return purchasedLottos;
    }

    public LottoResult calculateResult(Lottos lottos, List<Integer> winningNumbers, int bonusNumber) {
        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);
        return new LottoResult(lottos, winningLotto);
    }
}
