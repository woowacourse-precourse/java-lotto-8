package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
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
}