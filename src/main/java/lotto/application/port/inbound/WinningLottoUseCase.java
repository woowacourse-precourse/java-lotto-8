package lotto.application.port.inbound;

import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.WinningLottoRow;

import java.util.List;

public interface WinningLottoUseCase {
    LottoRow validateWinningNumbers(List<Integer> numbers);
    WinningLottoRow validateBonusAndCompose(LottoRow lottoRow, int bonusNumber);

}
