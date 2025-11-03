package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningNumbersTest {
    @Test
    @DisplayName("6개가 아니면 예외")
    void not_six_throw() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5), 7))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("중복 있으면 예외")
    void duplicate_throw() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,5), 7))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("보너스가 범위 밖이면 예외")
    void bonus_out_of_range_throw() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6), 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6), 46))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("보너스가 당첨 번호와 중복이면 예외")
    void bonus_duplicate_throw() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6), 6))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("정상 생성 시 오름차순 정렬 보장")
    void sorted_numbers() {
        WinningNumbers w = new WinningNumbers(List.of(6,5,4,3,2,1), 7);
        assertThat(w.numbers()).containsExactly(1,2,3,4,5,6);
        assertThat(w.bonus()).isEqualTo(7);
    }
}


