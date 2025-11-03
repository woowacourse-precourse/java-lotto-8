package lotto.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class WinningNumbersTest {

    @Nested
    @DisplayName("WinningNumber 생성 시 ")
    class WinningNumberCreationTest {

        @Test
        @DisplayName("로또 번호 범위에 포함되지 않는 숫자가 주어지면 예외가 발생한다.")
        void range_fail_test() {

            List<Integer> overNumbers = List.of(1, 2, 3, 4, 5, 6, 55);
            assertThatThrownBy(() -> WinningNumbers.from(overNumbers))
                    .isInstanceOf(IllegalArgumentException.class);

            List<Integer> underNumbers = List.of(1, 2, 3, 4, 5, 0);
            assertThatThrownBy(() -> WinningNumbers.from(underNumbers))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("로또 번호가 6개가 아니라면 예외가 발생한다.")
        void size_fail_test() {

            List<Integer> shortNumbers = List.of(1, 2, 3, 4, 5);
            assertThatThrownBy(() -> WinningNumbers.from(shortNumbers))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("로또 번호간 중복이 있다면 예외가 발생한다.")
        void unique_fail_test() {
            List<Integer> duplicateNumbers = List.of(1, 2, 3, 4, 5, 1);
            assertThatThrownBy(() -> WinningNumbers.from(duplicateNumbers))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}