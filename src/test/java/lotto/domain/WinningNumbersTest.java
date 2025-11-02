package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.List;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class WinningNumbersTest {

    @Nested
    class 기능_테스트 {

        @Test
        void 정상적인_당첨_번호는_예외가_발생하지_않는다() {
            assertDoesNotThrow(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7));
        }
    }

    @Nested
    class 예외_테스트 {

        @Test
        void 당첨_번호는_정확히_6개여야_한다() {
            assertAll(
                    () -> assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5), 7))
                            .isInstanceOf(IllegalArgumentException.class),
                    () -> assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6, 7), 8))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        void 당첨_번호는_1부터_45_사이여야_한다() {
            assertAll(
                    () -> assertThatThrownBy(() -> new WinningNumbers(List.of(0, 2, 3, 4, 5, 6), 7))
                            .isInstanceOf(IllegalArgumentException.class),
                    () -> assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 46), 7))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        void 당첨_번호는_중복될_수_없다() {
            assertThatThrownBy(() -> new WinningNumbers(List.of(1, 1, 2, 3, 4, 5), 7))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void 보너스_번호는_1부터_45_사이여야_한다() {
            assertAll(
                    () -> assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 0))
                            .isInstanceOf(IllegalArgumentException.class),
                    () -> assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 46))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        void 보너스_번호는_당첨_번호와_중복될_수_없다() {
            assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 6))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}
