package lotto.domain.lotto;

import static lotto.constant.ErrorMessage.DUPLICATE_BONUS_NUMBER;

import java.util.List;
import lotto.domain.number.Number;
import lotto.dto.request.RegisterWinningLottoNumberDto;

public class WinningLotto {

    private final Lotto lotto;
    private final Number bonusNumber;

    public WinningLotto(Lotto lotto, Integer bonusNumber) {
        this.lotto = lotto;
        this.bonusNumber = new Number(bonusNumber);
        validateDuplicate(lotto, this.bonusNumber);
    }

    private void validateDuplicate(Lotto lotto, Number bonusNumber) {
        if (lotto.contains(bonusNumber)) {
            throw new IllegalArgumentException(DUPLICATE_BONUS_NUMBER);
        }
    }

    public static WinningLotto from(RegisterWinningLottoNumberDto registerWinningLottoNumberDto) {
        Lotto lotto = new Lotto(registerWinningLottoNumberDto.numbers());
        return new WinningLotto(lotto, registerWinningLottoNumberDto.bonusNumber());
    }

    public LottoGrade calculateRank(List<Number> numbers) {
        int commonMatchCount = lotto.matchCount(numbers);
        boolean matchBonus = matchBonus(numbers);
        return LottoGrade.valueOf(commonMatchCount, matchBonus);
    }

    private boolean matchBonus(List<Number> numbers) {
        return numbers.contains(bonusNumber);
    }
}
