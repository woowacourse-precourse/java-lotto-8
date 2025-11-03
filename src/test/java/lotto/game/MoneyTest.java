package lotto.game;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.error.MoneyException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class MoneyTest {

    @Nested
    @DisplayName("생성자 테스트")
    class ConstructorTest {
        @Test
        @DisplayName("화폐는 음수가 들어올때 예외를 발생한다")
        void shouldThrowExceptionWhenInputIsNegative() {
            // given
            long amount = -1;

            // when
            // then
            assertThatThrownBy(() -> new Money(amount))
                    .isInstanceOf(MoneyException.class)
                    .hasMessage("[ERROR] 돈은 양수여야 합니다.");
        }

        @Test
        @DisplayName("화폐는 단위가 맞지 않을때 예외를 발생한다")
        void shouldThrowExceptionWhenInvalidMoneyUnit() {
            // given
            long amount = 1999;

            // when
            // then
            assertThatThrownBy(() -> new Money(amount))
                    .isInstanceOf(MoneyException.class)
                    .hasMessage("[ERROR] 화폐 단위에 맞지 않습니다.");
        }
    }

    @Test
    @DisplayName("유효한 금액이 주어질 때 합계를 반환한다")
    void shouldReturnSumValueWhenValidMoneyAdded() {
        // given
        Money money1 = new Money(1000);
        Money money2 = new Money(2000);

        // when
        Money result = money1.add(money2);

        // then
        assertThat(result).isEqualTo(new Money(3000));
    }

    @Test
    @DisplayName("유효한 값이 주어질때 곱해진 금액이 반환된다.")
    void shouldReturnMultipliedAmountWhenValidValueProvided() {
        // given
        Money money = new Money(1000);
        long value = 3;

        // when
        Money result = money.multiply(value);
        // then
        assertThat(result).isEqualTo(new Money(3000));
    }

    @Test
    @DisplayName("유효한 금액이 주어질때 정확한 값이 반환된다.")
    void shouldReturnCorrectValueWhenValidMoneyDivided() {
        // given
        Money money1 = new Money(10000);
        Money money2 = new Money(2000);

        // when
        Long result = money1.divideBy(money2);

        // then
        assertThat(result).isEqualTo(5L);
    }

    @Nested
    @DisplayName("isLessThan() 테스트")
    class IsLessThanTest {
        @Test
        @DisplayName("첫 번째 금액이 두 번째보다 작을 때 true를 반환한다")
        void shouldReturnTrueWhenFirstMoneyIsLessThanSecond() {
            // given
            Money money1 = new Money(5000);
            Money money2 = new Money(10000);

            // when
            boolean result = money1.isLessThan(money2);

            // then
            assertThat(result).isTrue();
        }

        @Test
        @DisplayName("첫 번째 금액이 두 번째와 같을 때 false를 반환한다")
        void shouldReturnFalseWhenFirstMoneyIsEqualToSecond() {
            // given
            Money money1 = new Money(5000);
            Money money2 = new Money(5000);

            // when
            boolean result = money1.isLessThan(money2);

            // then
            assertThat(result).isFalse();
        }

        @DisplayName("첫 번째 금액이 두 번째보다 클 때 false를 반환한다")
        @Test
        void shouldReturnFalseWhenFirstMoneyIsGreaterThanSecond() {
            // given
            Money money1 = new Money(15000);
            Money money2 = new Money(10000);

            // when
            boolean result = money1.isLessThan(money2);

            // then
            assertThat(result).isFalse();
        }
    }

}
