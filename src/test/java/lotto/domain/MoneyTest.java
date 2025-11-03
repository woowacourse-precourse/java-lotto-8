package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class MoneyTest {

    @ParameterizedTest
    @ValueSource(ints = {0, 1000, 10000})
    @DisplayName("경계값을 테스트한다")
    void 경계값을_테스트한다(int amount) {
        Money money = new Money(amount);

        assertThat(money).isNotNull();
        assertThat(money.won()).isEqualTo(amount);
    }

    @Test
    @DisplayName("음수 금액이면 예외가 발생한다")
    void 음수_금액이면_예외가_발생한다() {
        assertThatThrownBy(() -> new Money(-1000))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @MethodSource("divisionTestCases")
    @DisplayName("특정 단위로 나누어떨어지는지 확인한다")
    void 특정_단위로_나누어떨어지는지_확인한다(int amount, int unit, boolean expected) {
        Money money = new Money(amount);

        boolean canDivide = money.canDivideWith(unit);

        assertThat(canDivide).isEqualTo(expected);
    }

    static Stream<Arguments> divisionTestCases() {
        return Stream.of(
                Arguments.of(10000, 1000, true),
                Arguments.of(10500, 1000, false)
        );
    }

    @ParameterizedTest
    @MethodSource("comparisonTestCases")
    @DisplayName("다른 금액과 비교한다")
    void 다른_금액과_비교한다(int amount1, int amount2, boolean expected) {
        Money money1 = new Money(amount1);
        Money money2 = new Money(amount2);

        boolean lessThan = money1.lessThan(money2);

        assertThat(lessThan).isEqualTo(expected);
    }

    static Stream<Arguments> comparisonTestCases() {
        return Stream.of(
                Arguments.of(1000, 2000, true),
                Arguments.of(2000, 1000, false),
                Arguments.of(1000, 1000, false)
        );
    }
}