package lotto.domain;

public class WinningLotto {

    private final Lotto winningNumber;

    public WinningLotto(Lotto winningNumber) {
        this.winningNumber = winningNumber;
    }

    public Lotto getWinningNumber() {
        return winningNumber;
    }
}
