package lotto.presentation.output;

import lotto.domain.lotto.Lottos;
import lotto.dto.response.LottoStatisticDto;
import lotto.dto.response.RateOfReturnDto;

public interface Output {
    void displayRequestMessage(String message);

    void showNumberOfLottoCount(long numberOfLottoCount);

    void showPurchaseLottoNumbers(Lottos lottos);

    void showLottoStatistic(LottoStatisticDto lottoStatisticDto);

    void showRateOfReturn(RateOfReturnDto rateOfReturnDto);
}
