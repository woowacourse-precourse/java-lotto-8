package lotto.domain;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MoneyTest {

    @Test
    void money_Success() {
        assertThatCode(() -> new Money(1_000L))
                .doesNotThrowAnyException();
    }

    @Test
    void money_FailMinimum() {
        assertThatThrownBy(() -> new Money(999L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 최소 1,000원 이상이어야 합니다");
    }

    @Test
    void money_FailThousandUnit() {
        assertThatThrownBy(() -> new Money(1_999L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 1,000원 단위여야 한다");
    }

    @Test
    void subtract() {
        Money money7000 = new Money(7_000L);
        Money money3000 = new Money(3_000L);

        Money subtractResult = money7000.subtract(money3000);

        assertThat(subtractResult.getAmount()).isEqualByComparingTo("4000");
    }

    @Test
    void multiply() {
        Money money7000 = new Money(7_000L);

        Money multiplyResult = money7000.multiply(5L);

        assertThat(multiplyResult.getAmount()).isEqualByComparingTo("35000");
    }

    @Test
    void divide() {
        Money money7000 = new Money(7_000L);

        long divideResult = money7000.divide(7L);

        assertThat(divideResult).isEqualTo(1_000L);
    }

    @Test
    void test() {
        Money money7000 = new Money(7_000L);

        assertThatThrownBy(() -> money7000.divide(0L))
                .isInstanceOf(ArithmeticException.class)
                .hasMessageContaining("[ERROR] 0으로는 나눌 수 없습니다");
    }
}