package lotto;

import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningNumbersTest {

    @DisplayName("당첨 번호는 정확히 6개여야 한다")
    @Test
    void 당첨번호_6개_검증() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5), 7))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호는 1~45 범위를 벗어나면 예외")
    @Test
    void 당첨번호_범위_검증() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(0,2,3,4,5,6), 7))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new WinningNumbers(List.of(46,2,3,4,5,6), 7))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호 중복 불가")
    @Test
    void 당첨번호_중복_검증() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,3,4,5), 7))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호는 1~45 범위이며, 당첨 번호와 중복 불가")
    @Test
    void 보너스_범위_및_중복_검증() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6), 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6), 46))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6), 6))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
