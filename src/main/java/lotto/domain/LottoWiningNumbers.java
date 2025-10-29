package lotto.domain;

import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoBonusNumber;

import java.util.List;

public class LottoWiningNumbers {

    private final Lotto mainLottoNumber;
    private final LottoBonusNumber bonusNumber;

    public LottoWiningNumbers(Lotto mainLottoNumber, LottoBonusNumber bonusNumber) {
        validate(mainLottoNumber.getNumbers(), bonusNumber.getBonusNumber());

        this.mainLottoNumber = mainLottoNumber;
        this.bonusNumber = bonusNumber;
    }

    private void validate(List<Integer> mainNumbers, int bonusNumber) {
        if (mainNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("보너스 번호는 최초 입력 6자리 번호와 겹칠수 없습니다");
        }
    }
}
