package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoTest {

    @Test
    @DisplayName("로또 번호가 6개가 아니면 예외")
    void size_must_be_6() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("6개여야 합니다");
    }

    @Test
    @DisplayName("중복 번호가 있으면 예외")
    void duplicate_numbers_not_allowed() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복된 숫자");
    }

    @Test
    @DisplayName("범위(1~45) 밖의 번호가 있으면 예외")
    void number_out_of_range() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45 사이");
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45 사이");
    }

    @Test
    @DisplayName("생성 시 오름차순 정렬 및 불변 리스트 반환")
    void sorted_and_unmodifiable() {
        Lotto lotto = new Lotto(List.of(6, 1, 3, 2, 5, 4));
        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
        assertThatThrownBy(() -> lotto.getNumbers().add(7))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("contains 및 countMatches 동작 확인")
    void contains_and_countMatches() {
        Lotto a = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto b = new Lotto(List.of(1, 2, 7, 8, 9, 10));
        assertThat(a.contains(3)).isTrue();
        assertThat(a.contains(11)).isFalse();
        assertThat(a.countMatches(b)).isEqualTo(2);
    }
}
