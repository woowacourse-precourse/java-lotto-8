package lotto.domain;

public class WinningLotto {
    private final Lotto winningLotto;
    private final Bonus bonusNumber;

    public WinningLotto(Lotto winningLotto, Bonus bonusNumber) {
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }
}
