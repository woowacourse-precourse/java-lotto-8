package lotto.domain;

public class WinningLotto {

    private final Lotto winnningLotto;
    private final Integer bonusNumber;

    public WinningLotto(Lotto winnningLotto, Integer bonusNumber) {
        validate(winnningLotto, bonusNumber);
        this.winnningLotto = winnningLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validate(Lotto winningLotto, Integer bonusNumber) {
        validateBonusNumber(bonusNumber);
        validateWinningLottoContainsBonus(winningLotto, bonusNumber);
    }

    private void validateBonusNumber(Integer bonusNumber) {
    }

    private void validateWinningLottoContainsBonus(Lotto winningLotto, Integer bonusNumber) {

    }

    public LottoResult judge(Lotto lotto) {
        int correctCount = lotto.compare(winnningLotto);
        boolean bonus = lotto.contains(bonusNumber);
        return new LottoResult(correctCount, bonus);
    }
}
