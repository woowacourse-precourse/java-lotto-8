package lotto.domain.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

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

    @Nested
    @DisplayName("생성 검증")
    class CreationValidation {

        @Test
        @DisplayName("번호 개수가 6개가 아니면 예외")
        void size_must_be_6() {
            assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                    .isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest(name = "[{index}] 범위 밖 번호: {0}")
        @ValueSource(ints = {0, 46, -1, 100})
        @DisplayName("각 번호는 1~45 범위여야 한다")
        void number_must_be_in_range(int outOfRange) {
            List<Integer> base = List.of(1, 2, 3, 4, 5);
            List<Integer> withOut = new ArrayList<>(base);
            withOut.add(outOfRange);
            assertThatThrownBy(() -> new Lotto(withOut))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("번호는 중복될 수 없다")
        void numbers_must_be_unique() {
            assertThatThrownBy(() -> new Lotto(List.of(1, 1, 2, 3, 4, 5)))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }

    @Nested
    @DisplayName("정렬 및 방어적 복사")
    class OrderingAndDefensiveCopy {

        @Test
        @DisplayName("내부 보관은 오름차순 정렬을 보장")
        void numbers_are_sorted_ascending() {
            Lotto lotto = new Lotto(List.of(45, 1, 10, 7, 3, 20));
            assertThat(lotto.numbers()).isEqualTo(List.of(1, 3, 7, 10, 20, 45));
        }

        @Test
        @DisplayName("생성 후 원본 리스트를 변경해도 내부 상태는 불변")
        void constructor_defensive_copy() {
            List<Integer> original = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
            Lotto lotto = new Lotto(original);

            original.set(0, 45);

            assertThat(lotto.numbers()).isEqualTo(List.of(1, 2, 3, 4, 5, 6));
        }

        @Test
        @DisplayName("외부에 노출되는 컬렉션은 변경 불가능해야 한다(불변/방어적 복사)")
        void exposed_collection_is_unmodifiable() {
            Lotto lotto = new Lotto(List.of(3, 1, 2, 5, 4, 6));
            List<Integer> view = lotto.numbers();

            assertThatThrownBy(() -> view.add(7))
                    .isInstanceOf(UnsupportedOperationException.class);
        }
    }
}
