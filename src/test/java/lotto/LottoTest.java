package lotto;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.List;
import lotto.model.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoTest {
    @Test
    @DisplayName("null 리스트는 예외 발생")
    void null_리스트는_예외_발생() {
        assertThatThrownBy(() -> Lotto.of(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("빈 리스트는 예외 발생")
    void 빈_리스트는_예외_발생() {
        assertThatThrownBy(() -> Lotto.of(List.of()))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("null 요소가 포함된 리스트는 예외 발생")
    void null_요소가_포함된_리스트는_예외_발생() {
        assertThatThrownBy(() -> Lotto.of(Arrays.asList(1, 2, 3, null, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 번호가 6개 미만이면 예외 발생")
    void 로또_번호가_6개_미만이면_예외_발생() {
        assertThatThrownBy(() -> Lotto.of(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 번호의 개수가 6개가 넘어가면 예외 발생")
    void 로또_번호의_개수가_6개가_넘어가면_예외_발생() {
        assertThatThrownBy(() -> Lotto.of(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외 발생")
    void 로또_번호에_중복된_숫자가_있으면_예외_발생() {
        assertThatThrownBy(() -> Lotto.of(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("범위를 벗어난 번호는 예외 발생 - 최소값")
    void 범위를_벗어난_번호는_예외_발생_최소값() {
        assertThatThrownBy(() -> Lotto.of(List.of(0, 1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("범위를 벗어난 번호는 예외 발생 - 최대값")
    void 범위를_벗어난_번호는_예외_발생_최대값() {
        assertThatThrownBy(() -> Lotto.of(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
