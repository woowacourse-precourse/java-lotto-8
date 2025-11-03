package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class MoneyTest {
    private static final int VALID_AMOUNT = 1_000;


    @Test
    @DisplayName("정상 생성 테스트")
    void create() {
        Money money = Money.from(VALID_AMOUNT);
        assertThat(money).isEqualTo(Money.from(VALID_AMOUNT));
    }

}