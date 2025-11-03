package lotto.domain;

public class LottoTicket {
    private final Lotto lotto;

    public LottoTicket(Lotto lotto) { this.lotto = lotto; }
    public Lotto lotto() { return lotto; }
}
