package lotto.domain;

public class WinningLotto {

    private final Lotto winningNumber;
    private final int bonusNumber;

    public WinningLotto(Lotto winningNumber, String bonusNumber) {
        this.winningNumber = winningNumber;
        this.bonusNumber = Integer.parseInt(bonusNumber);
    }

    public Lotto getWinningNumber() {
        return winningNumber;
    }

    public int getBonusNumber() {
        return bonusNumber;
    }
}
