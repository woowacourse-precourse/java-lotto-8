package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class BonusNumberTest {

    @ParameterizedTest
    @ValueSource(ints = {1, 7, 45})
    @DisplayName("경계값을 테스트한다")
    void 경계값을_테스트한다(int number) {
        BonusNumber bonusNumber = new BonusNumber(number);

        assertThat(bonusNumber).isNotNull();
        assertThat(bonusNumber.number()).isEqualTo(number);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 46, -1})
    @DisplayName("범위를 벗어난 보너스 번호는 예외가 발생한다")
    void 범위를_벗어난_보너스_번호는_예외가_발생한다(int number) {
        assertThatThrownBy(() -> new BonusNumber(number))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
