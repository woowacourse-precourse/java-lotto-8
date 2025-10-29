package lotto.domain;

public class WinningNumber {
    private final Lotto winningLotto;
    private final BonusNumber bonusNumber;

    public WinningNumber(Lotto winningLotto, BonusNumber bonusNumber) {
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    public Prize match(Lotto lotto) {
        int matchCount = winningLotto.matchWinningNumber(lotto);
        boolean matchBonus = winningLotto.hasBonusNumber(bonusNumber);

        return Prize.valueOf(matchCount, matchBonus);
    }
}
