package lotto.util;

import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class InputValidatorTest {

    @Test
    void 범위_미만_테스트() {
        assertThatThrownBy(() -> InputValidator.validateRange(0, "범위"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 범위_초과_테스트() {
        assertThatThrownBy(() -> InputValidator.validateRange(46, "범위"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 경계값_테스트() {
        assertThatNoException().isThrownBy(() -> InputValidator.validateRange(1, "범위"));
        assertThatNoException().isThrownBy(() -> InputValidator.validateRange(45, "범위"));
    }

    @Test
    void 중복_예외_테스트() {
        assertThatThrownBy(() -> InputValidator.validateDuplicate(List.of(1, 2, 3, 4, 5, 5), "중복"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 개수_예외_테스트() {
        assertThatThrownBy(() -> InputValidator.validateCount(List.of(1, 2, 3, 4, 5), "개수"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}