package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class BonusNumberTest {

    @DisplayName("보너스 번호의 숫자 범위가 1 ~ 45가 아니라면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {-1, 46, 47})
    void 보너스_번호가_숫자_범위를_넘어가면_예외가_발생한다(int number) {
        assertThatThrownBy(() -> new BonusNumber(number))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
