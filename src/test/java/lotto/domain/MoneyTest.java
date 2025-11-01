package lotto.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class MoneyTest {

    @ParameterizedTest
    @ValueSource(ints = {-1000, -1, 0})
    void 양수가_아니면_예외_발생(int invalidNumber) {
        // when & then
        Assertions.assertThatThrownBy(() -> new Money(invalidNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 10, 100, 1001})
    void 천원_단위가_아니면_예외_발생(int invalidNumber) {
        // when & then
        Assertions.assertThatThrownBy(() -> new Money(invalidNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
