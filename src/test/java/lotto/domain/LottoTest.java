package lotto.domain;

import static lotto.constant.ErrorMessage.DUPLICATE_NUMBER;
import static lotto.constant.ErrorMessage.INVALID_LOTTO_COUNT;
import static lotto.constant.ErrorMessage.OUT_OF_RANGE_NUMBER;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.List;
import lotto.constant.LottoPolicy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoTest {

    @DisplayName("로또 번호의 개수가 6개를 넘어가면 예외가 발생한다.")
    @Test
    void 로또_번호의_개수가_6개를_넘어가면_예외가_발생한다() {
        // act & assert
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_LOTTO_COUNT.getMessage(LottoPolicy.LOTTO_COUNT));
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        // act & assert
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(DUPLICATE_NUMBER.getMessage());
    }

    @DisplayName("각 숫자가 1 ~ 45 범위를 벗어나면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {0, 46})
    void 로또_번호가_1부터_45_범위를_벗어나면_예외가_발생한다(int invalidNumber) {
        // act & assert
        assertThatThrownBy(() -> new Lotto(List.of(invalidNumber, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(OUT_OF_RANGE_NUMBER.getMessage(LottoPolicy.MIN_NUMBER, LottoPolicy.MAX_NUMBER));
    }


    @DisplayName("모든 조건을 만족하면 예외가 발생하지 않는다")
    @Test
    void 모든_조건을_만족하면_예외가_발생하지_않는다() {
        // act & assert
        assertDoesNotThrow(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6)));
    }
}
