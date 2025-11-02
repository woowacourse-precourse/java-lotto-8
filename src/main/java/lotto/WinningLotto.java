package lotto;

public class WinningLotto {
    private final Lotto winningLotto;
    private final int bonusNumber;

    public WinningLotto(Lotto winningLotto, int bonusNumber) {
        validateBonusNumber(winningLotto, bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(Lotto winningLotto, int bonusNumber) {
        // Lotto의 static 메서드로 범위 검증 수행
        Lotto.validateNumberRange(bonusNumber);

        if (winningLotto.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public Rank match(Lotto userLotto) {
        // Lotto의 countMatch()와 contains() 사용
        int matchCount = userLotto.countMatch(winningLotto);
        boolean bonusMatched = userLotto.contains(bonusNumber);
        return Rank.valueOf(matchCount, bonusMatched);
    }
}
