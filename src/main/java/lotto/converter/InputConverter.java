package lotto.converter;

import java.util.List;
import lotto.domain.Amount;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;

public class InputConverter {

    public Amount toAmount(int amount) {
        return new Amount(amount);
    }

    public Lotto toLotto(List<Integer> lotto) {
        return new Lotto(lotto);
    }

    public BonusNumber toBonusNumber(int bonusNumber) {
        return new BonusNumber(bonusNumber);
    }
}
