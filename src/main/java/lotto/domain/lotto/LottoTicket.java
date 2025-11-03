package lotto.domain.lotto;

public class LottoTicket {
    private final Lotto lotto;

    public LottoTicket(Lotto lotto) {
        this.lotto = lotto;
    }

    public Lotto value() {
        return lotto;
    }
}
