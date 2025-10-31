package lotto.domain;

import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoBonusNumber;

import java.util.Set;

import static lotto.domain.lotto.LottoErrorMessage.DUPLICATE_BONUS_NUMBER;

public class LottoWinnerNumber {

    private final Lotto mainLottoNumber;
    private final LottoBonusNumber bonusNumber;

    public LottoWinnerNumber(Lotto mainLottoNumber, LottoBonusNumber bonusNumber) {
        validate(mainLottoNumber.getNumbers(), bonusNumber.getBonusNumber());

        this.mainLottoNumber = mainLottoNumber;
        this.bonusNumber = bonusNumber;
    }

    private void validate(Set<Integer> mainNumbers, int bonusNumber) {
        if (mainNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(DUPLICATE_BONUS_NUMBER.getMessage());
        }
    }

    public int getLottoMatchRank(Lotto buyLotto) {

        int matchCount = mainLottoNumber.matchNumberCount(buyLotto);
        boolean isBonusNumber = bonusNumber.matchBonusNumberCheck(buyLotto.getNumbers());

        return calculateRank(matchCount, isBonusNumber);
    }
    private int calculateRank(int matchCount, boolean bonusCheck) {
        if (matchCount == 6) {
            return 1;
        }
        if (matchCount == 5 && bonusCheck) {
            return 2;
        }
        if (matchCount == 5) {
            return 3;
        }
        if (matchCount == 4) {
            return 4;
        }
        if (matchCount == 3) {
            return 5;
        }
        return 6;
    }
}
