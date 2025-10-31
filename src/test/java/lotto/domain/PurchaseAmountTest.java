package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class PurchaseAmountTest {

    @ParameterizedTest
    @ValueSource(strings = {"하나", " -1  ", "0"})
    void 양의_정수가_아니면_예외가_발생한다(String input) {
        // act & assert
        assertThatThrownBy(() -> PurchaseAmount.of(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
