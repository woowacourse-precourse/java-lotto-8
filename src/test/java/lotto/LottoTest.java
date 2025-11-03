package lotto;

import lotto.domain.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    private static final String ERROR_PREFIX = "[ERROR]";

    @DisplayName("로또 번호로 1 또는 45가 포함된 경우, 정상 동작한다.")
    @Test
    void 로또_번호_경계_테스트() {
        assertThatCode(() -> new Lotto(List.of(1, 2, 3, 4, 5, 45)))
                .doesNotThrowAnyException();
    }

    @DisplayName("입력 로또 번호가 1~45 범위 밖인 경우, IllegalArgumentException이 발생한다.")
    @Test
    void 로또_번호_범위_예외_테스트() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 1, 2, 3, 4, 46)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ERROR_PREFIX);
    }

    @DisplayName("입력 로또 번호의 개수가 6개 미만인 경우, IllegalArgumentException이 발생한다.")
    @Test
    void 로또_번호_개수_6개_미만_테스트() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ERROR_PREFIX);
    }

    @DisplayName("입력 로또 번호의 개수가 6개 초과인 경우, IllegalArgumentException이 발생한다.")
    @Test
    void 로또_번호_개수_6개_초과_테스트() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ERROR_PREFIX);
    }

    @DisplayName("입력 로또 번호가 중복되는 경우, IllegalArgumentException이 발생한다.")
    @Test
    void 로또_번호_중복_숫자_테스트() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ERROR_PREFIX);
    }
}
