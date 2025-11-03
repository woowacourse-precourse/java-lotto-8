package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoValidationTest {

    @Test
    @DisplayName("로또 번호는 6개여야 한다")
    void mustBeSixNumbers() {
        assertThatThrownBy(() -> new Lotto(Arrays.asList(1,2,3,4,5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("6개");
    }

    @Test
    @DisplayName("범위를 벗어나면 예외")
    void outOfRange() {
        assertThatThrownBy(() -> new Lotto(Arrays.asList(0,2,3,4,5,6)))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new Lotto(Arrays.asList(1,2,3,4,5,46)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("중복이 있으면 예외")
    void duplicated() {
        assertThatThrownBy(() -> new Lotto(Arrays.asList(1,1,2,3,4,5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }

    @Test
    @DisplayName("null 포함 시 예외")
    void nullIncluded() {
        assertThatThrownBy(() -> new Lotto(Arrays.asList(1,2,3,4,5,null)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("WinningNumbers에서 보너스가 메인과 중복되면 예외")
    void bonusDuplicated() {
        assertThatThrownBy(() -> new WinningNumbers(Arrays.asList(1,2,3,4,5,6), 6))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
