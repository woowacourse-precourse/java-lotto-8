package lotto.application.service;

import lotto.application.port.inbound.WinningLottoUseCase;
import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.WinningLottoRow;
import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.WinningLotto;

import java.util.List;

public class WinningLottoService implements WinningLottoUseCase {
    @Override
    public LottoRow validateWinningNumbers(List<Integer> numbers) {
        Lotto lotto = new Lotto(numbers);
        return toRow(lotto.value());
    }

    @Override
    public WinningLottoRow validateBonusAndCompose(LottoRow lottoRow, int bonusNumber) {
        WinningLotto.of(lottoRow.numbers(), bonusNumber);
        return new WinningLottoRow(lottoRow.numbers(), bonusNumber);
    }

    private LottoRow toRow(List<Integer> numbers) {
        return new LottoRow(numbers);
    }
}
