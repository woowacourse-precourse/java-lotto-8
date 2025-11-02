package lotto.domain.result;

import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoBonusNumber;

import java.util.List;

import static lotto.domain.lotto.LottoErrorMessage.DUPLICATE_BONUS_NUMBER;
import static lotto.domain.result.LottoRank.*;

public class LottoWinnerNumber {

    private final Lotto mainLottoNumber;
    private final LottoBonusNumber bonusNumber;

    public LottoWinnerNumber(Lotto mainLottoNumber, LottoBonusNumber bonusNumber) {
        validate(mainLottoNumber.getNumbers(), bonusNumber.getBonusNumber());

        this.mainLottoNumber = mainLottoNumber;
        this.bonusNumber = bonusNumber;
    }

    public LottoRank getLottoMatchRank(Lotto buyLotto) {

        int matchCount = mainLottoNumber.matchNumberCount(buyLotto);
        boolean isBonusNumber = bonusNumber.matchBonusNumberCheck(buyLotto.getNumbers());

        return calculateRank(matchCount, isBonusNumber);
    }

    private void validate(List<Integer> mainNumbers, int bonusNumber) {
        if (mainNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(DUPLICATE_BONUS_NUMBER.getMessage());
        }
    }

    private LottoRank calculateRank(int matchCount, boolean bonusCheck) {
        if (matchCount == 6) {
            return FIRST;
        }
        if (matchCount == 5) {
            return splitRankByBonus(matchCount, bonusCheck);
        }
        if (matchCount == 4) {
            return FOURTH;
        }
        if (matchCount == 3) {
            return FIFTH;
        }
        return NONE;
    }

    private LottoRank splitRankByBonus(int matchCount, boolean bonusCheck) {
        if (matchCount == 5 && bonusCheck) {
            return SECOND;
        }
        return THIRD;
    }
}
