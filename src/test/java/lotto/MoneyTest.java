package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.model.Money;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MoneyTest {

    @DisplayName("금액이 0 이하이면 예외가 발생한다")
    @Test
    void 금액이_0이하이면_예외() {
        assertThatThrownBy(() -> new Money(0L))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new Money(-1L))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("금액이 1,000원 단위가 아니면 예외가 발생한다")
    @Test
    void 금액이_천원단위가_아니면_예외() {
        assertThatThrownBy(() -> new Money(1500L))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new Money(999L))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("금액이 1,000원 단위이면 구입 장 수를 정확히 계산한다")
    @Test
    void 천원단위_정상입력시_티켓수_계산() {
        Money money = new Money(5_000L);
        assertThat(money.tickets()).isEqualTo(5L);

        Money money2 = new Money(123_000L);
        assertThat(money2.tickets()).isEqualTo(123L);
    }

    @DisplayName("1,000원이면 1장을 반환한다")
    @Test
    void 경계값_천원은_1장() {
        Money money = new Money(1_000L);
        assertThat(money.tickets()).isEqualTo(1L);
    }
}