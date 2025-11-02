package lotto.service.resultcalculator;

import java.util.List;
import lotto.domain.Lotto;
import lotto.dto.LottoResult;

public interface LottoResultCalculator {
    LottoResult calculate(List<Lotto> purchasedLottos, List<Integer> winningNumbers, int bonusNumber);
}
