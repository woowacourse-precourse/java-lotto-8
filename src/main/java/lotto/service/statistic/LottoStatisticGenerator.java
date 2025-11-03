package lotto.service.statistic;

import lotto.domain.lotto.Lottos;
import lotto.domain.lotto.WinningLotto;
import lotto.dto.response.LottoStatisticDto;

public interface LottoStatisticGenerator {
    LottoStatisticDto createLottoStatistic(Lottos lottos, WinningLotto winningLotto);
}
