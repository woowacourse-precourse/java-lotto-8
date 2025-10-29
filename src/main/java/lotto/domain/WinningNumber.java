package lotto.domain;

public class WinningNumber {
    private final Lotto winningLotto;
    private final BonusNumber bonusNumber;

    public WinningNumber(Lotto winningLotto, BonusNumber bonusNumber) {
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    public Prize match(Lotto userLotto) {
        int matchCount = winningLotto.matchWinningNumber(userLotto);
        boolean matchBonus = userLotto.matchBonusNumber(bonusNumber);

        return Prize.valueOf(matchCount, matchBonus);
    }
}
