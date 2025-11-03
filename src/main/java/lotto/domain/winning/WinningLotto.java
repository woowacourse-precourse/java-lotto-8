package lotto.domain.winning;

import java.util.List;
import lotto.domain.bounsball.BonusBall;
import lotto.domain.lotto.Lotto;

public class WinningLotto {
    public final Lotto winningLotto;
    private final BonusBall bonusBall;

    public WinningLotto(final Lotto winningLotto, final BonusBall bonusBall) {
        validate(winningLotto, bonusBall);
        this.winningLotto = winningLotto;
        this.bonusBall = bonusBall;
    }

    private void validate(Lotto winningLotto, BonusBall bonusBall) {
        validateLottoNull(winningLotto);
        validateBonusBallNull(bonusBall);
        validateDuplicate(winningLotto, bonusBall);
    }

    public boolean isMatchBonusBall() {
        List<Integer> winningNumbers = winningLotto.getNumbers();
        return winningNumbers.contains(bonusBall.getNumber());
    }

    private void validateLottoNull(Lotto winningLotto) {
        if (winningLotto == null) {
            throw new WinningLottoError(WinningLottoError.NULL_MESSAGE, WinningLottoError.LOTTO);
        }
    }

    private void validateBonusBallNull(BonusBall bonusBall) {
        if (bonusBall == null) {
            throw new WinningLottoError(WinningLottoError.NULL_MESSAGE, WinningLottoError.BONUS_BALL);
        }
    }

    private void validateDuplicate(Lotto winningLotto, BonusBall bonusBall) {
        List<Integer> lottoNumbers = winningLotto.getNumbers();
        int bonusNumber = bonusBall.getNumber();

        if (lottoNumbers.contains(bonusNumber)) {
            throw new WinningLottoError(WinningLottoError.DUPLICATE_LOTTO_AND_BONUS_NUM_MESSAGE);
        }
    }


}
