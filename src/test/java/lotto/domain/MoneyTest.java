package lotto.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static lotto.constant.Constants.LOTTO_PRICE;
import static org.junit.jupiter.api.Assertions.*;

class MoneyTest {
    @ParameterizedTest
    @DisplayName("반복 구매 테스트")
    @CsvSource({"1000", "100000", "100000"})
    void costIterateTest(int costNumber) {
        //given
        int count = 0;
        Money money = new Money(costNumber);
        //when
        while (money.canBuyLotto()) {
            count++;
            money.buyLotto();
        }
        //then
        Assertions.assertThat(count).isEqualTo(costNumber / LOTTO_PRICE);
    }
}