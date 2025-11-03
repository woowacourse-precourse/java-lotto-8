package lotto.service.calculator;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import lotto.domain.lotto.LottoGrade;
import lotto.domain.money.Money;
import lotto.dto.response.LottoStatisticDto;
import lotto.dto.response.RateOfReturnDto;

public class CalculatorImpl implements Calculator {
    private static final int SCALE = 1;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

    @Override
    public RateOfReturnDto calculateReturn(Money purchaseMoney, BigDecimal totalPrize) {

        BigDecimal totalInvestment = new BigDecimal(purchaseMoney.money());

        BigDecimal hundred = new BigDecimal("100");
        BigDecimal rateOfReturn = totalPrize.multiply(hundred)
            .divide(totalInvestment,
                SCALE + 2,
                ROUNDING_MODE);
        BigDecimal finalRate = rateOfReturn.setScale(SCALE, ROUNDING_MODE);

        return new RateOfReturnDto(finalRate);
    }

    @Override
    public BigDecimal calculateTotalPrize(LottoStatisticDto lottoStatisticDto) {
        BigDecimal totalPrize = BigDecimal.ZERO;
        for (Map.Entry<LottoGrade, Integer> entry : lottoStatisticDto.lottoGradeIntegerMap().entrySet()) {
            LottoGrade grade = entry.getKey();
            Integer count = entry.getValue();
            BigDecimal gradePrize = grade.getGradePrice(count);
            totalPrize = totalPrize.add(gradePrize);
        }
        return totalPrize;
    }
}
