package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class WinningNumbersTest {

    @Test
    @DisplayName("보너스가 1~45 범위를 벗어나면 예외")
    void bonus_out_of_range_throws() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6), 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45");
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6), 46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45");
    }

    @Test
    @DisplayName("보너스가 당첨 번호와 중복이면 예외")
    void bonus_duplicates_numbers_throws() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }

    @Test
    @DisplayName("contains는 당첨 번호 포함 여부를 반환")
    void contains() {
        WinningNumbers w = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
        assertThat(w.contains(4)).isTrue();
        assertThat(w.contains(10)).isFalse();
    }
}