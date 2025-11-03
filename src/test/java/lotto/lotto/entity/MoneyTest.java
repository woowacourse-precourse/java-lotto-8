package lotto.lotto.entity;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MoneyTest {
    @Test
    void 수익률_계산() {
        //given
        Money amount = Money.of(8000L);
        Money profit = Money.of(5000L);

        //when
        double returnOfRate = profit.calculateRateOfReturn(amount);

        //then
        assertThat(returnOfRate).isEqualTo(62.5);
    }

}