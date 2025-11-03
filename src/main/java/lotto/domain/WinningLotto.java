package lotto.domain;

import lotto.constant.LottoMessages;

public class WinningLotto {
    private final Lotto winninglotto;
    private final LottoNumber bonusNumber;

    private WinningLotto(Lotto winninglotto, LottoNumber bonusNumber) {
        validDuplicateBonus(winninglotto, bonusNumber);
        this.winninglotto = winninglotto;
        this.bonusNumber = bonusNumber;
    }

    private static void validDuplicateBonus(Lotto winninglotto, LottoNumber bonusNumber) {
        if (winninglotto.contains(bonusNumber)) {
            throw new IllegalArgumentException(LottoMessages.duplicateBonusNumberError());
        }
    }

    public static WinningLotto of(Lotto lotto, int bonusNumber) {
        return new WinningLotto(lotto, LottoNumber.from(bonusNumber));
    }
}
