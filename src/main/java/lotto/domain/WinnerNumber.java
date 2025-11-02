package lotto.domain;

public class WinnerNumber {
    private static final String DUPLICATED_ERROR = "[ERROR] 당첨번호와 보너스 번호는 중복될 수 없습니다.";

    private final Lotto winnerNumbers;
    private final LottoNumber bonusNumber;

    public WinnerNumber(Lotto winnerNumbers, LottoNumber bonusNumber) {
        validateDuplicated(winnerNumbers, bonusNumber);
        this.winnerNumbers = winnerNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validateDuplicated(Lotto winnerNumbers, LottoNumber bonusNumber) {
        if (winnerNumbers.hasNumber(bonusNumber)) {
            throw new IllegalArgumentException(DUPLICATED_ERROR);
        }
    }

    public LottoReward findLottoReward(Lotto lotto) {
        return LottoReward.of(lotto.countMatchNumber(winnerNumbers), hasBonusNumber(lotto));
    }

    public boolean hasBonusNumber(Lotto lotto) {
        return lotto.hasNumber(bonusNumber);
    }

    public Lotto getWinnerNumbers() {
        return winnerNumbers;
    }

    public LottoNumber getBonusNumber() {
        return bonusNumber;
    }
}
