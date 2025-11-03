package lotto.service.calculator;

import java.math.BigDecimal;
import lotto.domain.money.Money;
import lotto.dto.response.LottoStatisticDto;
import lotto.dto.response.RateOfReturnDto;

public interface Calculator {
    RateOfReturnDto calculateReturn(Money purchaseMoney, BigDecimal bigDecimal);

    BigDecimal calculateTotalPrize(LottoStatisticDto lottoStatisticDto);
}
