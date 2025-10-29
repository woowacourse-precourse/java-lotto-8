package lotto.converter;

import java.util.List;
import lotto.domain.PurchaseAmount;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;

public class InputConverter {

    public PurchaseAmount toPurchaseAmount(int purchaseAmount) {
        return new PurchaseAmount(purchaseAmount);
    }

    public Lotto toLotto(List<Integer> lotto) {
        return new Lotto(lotto);
    }

    public BonusNumber toBonusNumber(int bonusNumber) {
        return new BonusNumber(bonusNumber);
    }
}
