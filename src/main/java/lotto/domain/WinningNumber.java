package lotto.domain;

public class WinningNumber {
    private final Lotto winningNumbers;
    private final BonusNumber bonusNumber;

    public WinningNumber(Lotto winningNumbers, BonusNumber bonusNumber) {
        // winningNumber != bonusNumber 검증로직
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public Prize match(Lotto userNumbers) {
        int matchCount = userNumbers.countMatches(winningNumbers);
        boolean matchBonus = bonusNumber.isMatching(userNumbers);

        return Prize.valueOf(matchCount, matchBonus);
    }

}
