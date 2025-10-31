package lotto.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class MoneyTest {
    @ParameterizedTest
    @ValueSource(ints = {0, -1, -1_000})
    void 구입_금액이_0_원_이하면_예외가_발생한다(int invalidAmount) {
        assertThatThrownBy(() -> new Money(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 999, 3_300, 5_001})
    void 구입_금액이_1000_원_단위가_아니면_예외가_발생한다(int invalidAmount) {
        assertThatThrownBy(() -> new Money(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class);

    }
}
