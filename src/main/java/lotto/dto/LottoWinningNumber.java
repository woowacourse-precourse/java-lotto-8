package lotto.dto;

import lotto.domain.Lotto;

public record LottoWinningNumber(
        Lotto lotto,
        int bonusNumber
) {

}
