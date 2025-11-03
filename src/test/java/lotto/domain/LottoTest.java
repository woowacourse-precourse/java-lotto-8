package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoTest {

    @Test
    @DisplayName("로또 번호의 개수가 6개가 넘어가면 예외가 발생한다")
    void size_over_6_throws() {
        assertThatThrownBy(() -> new Lotto(List.of(1,2,3,4,5,6,7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("6개");
    }

    @Test
    @DisplayName("로또 번호에 중복이 있으면 예외가 발생한다")
    void duplicated_number_throws() {
        assertThatThrownBy(() -> new Lotto(List.of(1,2,3,4,5,5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }

    @Test
    @DisplayName("로또 번호의 개수가 6개 미만이면 예외가 발생한다")
    void size_under_6_throws() {
        assertThatThrownBy(() -> new Lotto(List.of(1,2,3,4,5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("6개");
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 46})
    @DisplayName("로또 번호가 1~45 범위를 벗어나면 예외가 발생한다")
    void out_of_range_throws(int n) {
        assertThatThrownBy(() -> new Lotto(List.of(n,2,3,4,5,6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45");
    }

    @Test
    @DisplayName("로또는 정렬된 불변 리스트를 보관한다")
    void numbers_sorted_and_immutable() {
        Lotto lotto = new Lotto(List.of(6,1,4,2,5,3));
        assertThat(lotto.getNumbers()).containsExactly(1,2,3,4,5,6);
        assertThatThrownBy(() -> lotto.getNumbers().add(7)).isInstanceOf(UnsupportedOperationException.class);
    }
}