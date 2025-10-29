package lotto.service;

import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;

public interface LottoNumberGenerator {
    Lottos generate(PurchaseAmount purchaseAmount);
}
