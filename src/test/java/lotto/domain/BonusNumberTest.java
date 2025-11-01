package lotto.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BonusNumberTest {

    @Test
    @DisplayName("BonusNumber의 범위가 로또번호의 범위와 다르면 예외가 발생한다.")
    void range_fail_test() {

        assertThatThrownBy(() -> BonusNumber.of(Lotto.LOTTO_NUMBER_MIN - 1))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> BonusNumber.of(Lotto.LOTTO_NUMBER_MAX + 1))
                .isInstanceOf(IllegalArgumentException.class);
    }

}