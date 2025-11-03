package lotto.domain;

public class WinningLotto {
    private final Lotto winninglotto;
    private final LottoNumber bonusNumber;

    private WinningLotto(Lotto winninglotto, LottoNumber bonusNumber) {
        this.winninglotto = winninglotto;
        this.bonusNumber = bonusNumber;
    }

    public static WinningLotto of(Lotto lotto, int bonusNumber) {
        return new WinningLotto(lotto, LottoNumber.from(bonusNumber));
    }
}
