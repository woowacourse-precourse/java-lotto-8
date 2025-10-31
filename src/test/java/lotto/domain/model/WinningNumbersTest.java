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

class WinningNumbersTest {

    @Nested
    @DisplayName("생성 검증")
    class CreationValidation {

        @Test
        @DisplayName("당첨 번호는 정확히 6개여야 한다")
        void size_must_be_6() {
            assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5), 7))
                    .isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6, 7), 8))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest(name = "[{index}] 범위 밖 당첨 번호: {0}")
        @ValueSource(ints = {0, 46, -1, 100})
        @DisplayName("각 당첨 번호는 1~45 범위여야 한다")
        void numbers_must_be_in_range(int outOfRange) {
            List<Integer> base = List.of(1, 2, 3, 4, 5);
            List<Integer> withOut = new ArrayList<>(base);
            withOut.add(outOfRange);

            assertThatThrownBy(() -> new WinningNumbers(withOut, 7))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("당첨 번호는 중복될 수 없다")
        void numbers_must_be_unique() {
            assertThatThrownBy(() -> new WinningNumbers(List.of(1, 1, 2, 3, 4, 5), 7))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest(name = "[{index}] 범위 밖 보너스: {0}")
        @ValueSource(ints = {0, 46, -10, 100})
        @DisplayName("보너스 번호는 1~45 범위여야 한다")
        void bonus_must_be_in_range(int bonus) {
            assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), bonus))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("보너스 번호는 당첨 6개와 중복될 수 없다")
        void bonus_must_not_duplicate_main_numbers() {
            assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 6))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }

    @Nested
    @DisplayName("정렬 및 방어적 복사")
    class OrderingAndDefensiveCopy {

        @Test
        @DisplayName("당첨 번호 내부 보관은 오름차순 정렬을 보장")
        void numbers_are_sorted_ascending() {
            WinningNumbers wn = new WinningNumbers(List.of(45, 1, 10, 7, 3, 20), 6);
            assertThat(wn.numbersView()).isEqualTo(List.of(1, 3, 7, 10, 20, 45));
        }

        @Test
        @DisplayName("생성 후 원본 리스트를 변경해도 내부 상태는 불변")
        void constructor_defensive_copy() {
            List<Integer> original = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
            WinningNumbers wn = new WinningNumbers(original, 7);

            // 원본 변경 시도
            original.set(0, 45);

            // 내부는 변하지 않아야 함
            assertThat(wn.numbersView()).isEqualTo(List.of(1, 2, 3, 4, 5, 6));
        }

        @Test
        @DisplayName("외부에 노출되는 컬렉션은 변경 불가능해야 한다(불변/방어적 복사)")
        void exposed_collection_is_unmodifiable() {
            WinningNumbers wn = new WinningNumbers(List.of(3, 1, 2, 5, 4, 6), 7);
            List<Integer> view = wn.numbersView();

            assertThatThrownBy(() -> view.add(8))
                    .isInstanceOf(UnsupportedOperationException.class);
        }
    }

    @Nested
    @DisplayName("게터 동작")
    class GetterBehavior {

        @Test
        @DisplayName("보너스 번호를 그대로 반환한다")
        void bonus_getter() {
            WinningNumbers wn = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
            assertThat(wn.bonus()).isEqualTo(7);
        }
    }
}
