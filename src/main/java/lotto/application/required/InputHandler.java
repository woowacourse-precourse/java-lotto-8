package lotto.application.required;

import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.PayAmount;

public interface InputHandler {
    public PayAmount readPayAmount();
    public Lotto readWinningLottoNumbers();
    public BonusNumber readBonusNumber(Lotto winningLotto);
}
