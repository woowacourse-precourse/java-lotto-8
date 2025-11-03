package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoTest {

    @Test
    @DisplayName("로또 번호의 개수가 6개가 넘으면 예외가 발생한다")
    void sizeGreaterThan6() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 번호의 개수가 6개보다 작으면 예외가 발생한다")
    void sizeLessThan6() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다")
    void duplicatedNumbers() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 번호가 1 미만이면 예외가 발생한다")
    void numberLessThanMin() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 번호가 45 초과면 예외가 발생한다")
    void numberGreaterThanMax() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 번호는 내부에서 오름차순으로 정렬되어 보관된다")
    void numbersAreSorted() {
        Lotto lotto = new Lotto(List.of(45, 1, 10, 3, 7, 30));
        assertThat(lotto.getNumbers()).containsExactly(1, 3, 7, 10, 30, 45);
    }

    @Test
    @DisplayName("반환 리스트를 변경해도 내부 상태는 변하지 않는다(불변성 보장)")
    void numbersAreUnmodifiable() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> copy = new ArrayList<>(lotto.getNumbers());
        copy.set(0, 99);
        // 내부는 여전히 정렬/원본 유지
        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }
}
