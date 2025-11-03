package lotto;

import lotto.model.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }


    private java.util.List<Integer> numbers(int... ns) {
        java.util.List<Integer> list = new java.util.ArrayList<>(ns.length);
        for (int n : ns) list.add(n);
        return list;
    }

    @Test
    @DisplayName("정상 생성: 6개, 1~45, 중복 없음 → 내부는 오름차순 + 불변")
    void create_success_sorted_and_unmodifiable() {
        java.util.List<Integer> input = numbers(45, 1, 6, 3, 44, 2);
        Lotto lotto = new Lotto(input);
        org.assertj.core.api.Assertions.assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 6, 44, 45);
        org.assertj.core.api.Assertions.assertThatThrownBy(() -> lotto.getNumbers().add(99))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("방어적 복사: 입력 리스트 변경 시 내부 상태 불변")
    void defensive_copy() {
        java.util.List<Integer> input = numbers(1, 2, 3, 4, 5, 6);
        Lotto lotto = new Lotto(input);
        input.set(0, 45);
        org.assertj.core.api.Assertions.assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @ParameterizedTest
    @DisplayName("범위를 벗어난 숫자 {0} 포함 시 예외 발생")
    @ValueSource(ints = {0, -1, 46, 100})
    void out_of_range_throws(int bad) {
        java.util.List<Integer> base = numbers(1, 2, 3, 4, 5, 6);
        base.set(5, bad);
        org.assertj.core.api.Assertions.assertThatThrownBy(() -> new Lotto(base))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    @DisplayName("중복 숫자 시 예외 발생")
    void duplication_throws() {
        org.assertj.core.api.Assertions.assertThatThrownBy(() -> new Lotto(numbers(1, 2, 3, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    @DisplayName("contains: 번호 포함 여부 확인")
    void contains_checks_membership() {
        Lotto lotto = new Lotto(numbers(1, 3, 5, 7, 9, 11));
        org.assertj.core.api.Assertions.assertThat(lotto.contains(7)).isTrue();
        org.assertj.core.api.Assertions.assertThat(lotto.contains(8)).isFalse();
    }

    @Test
    @DisplayName("getNumbers: 불변 리스트 보장")
    void getNumbers_is_unmodifiable() {
        Lotto lotto = new Lotto(numbers(1, 2, 3, 4, 5, 6));
        org.assertj.core.api.Assertions.assertThatThrownBy(() -> lotto.getNumbers().remove(0))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
