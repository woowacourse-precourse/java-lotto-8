package lotto.domain;

public class LottoTicket {

    private final Lotto lotto;
    private final BonusNumber bonusNumber;

    public LottoTicket(Lotto lotto, BonusNumber bonusNmumber) {
        this.lotto = lotto;
        this.bonusNumber = bonusNmumber;
    }

    public Lotto getLotto() {
        return lotto;
    }

    public BonusNumber getBonusNumber() {
        return bonusNumber;
    }
}
