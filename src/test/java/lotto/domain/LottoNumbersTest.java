package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.List;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class LottoNumbersTest {

    @Nested
    class 기능_테스트 {

        @Test
        void 정상적인_로또_번호는_예외가_발생하지_않는다() {
            assertDoesNotThrow(() -> new LottoNumbers(List.of(1, 2, 3, 4, 5, 6)));
        }

        @Test
        void 로또_번호는_정렬하여_보관한다() {
            LottoNumbers lottoNumbers = new LottoNumbers(List.of(6, 1, 3, 2, 5, 4));

            assertThat(lottoNumbers).isEqualTo(new LottoNumbers(List.of(1, 2, 3, 4, 5, 6)));
        }

        @Test
        void 번호_포함_여부를_확인할_수_있다() {
            LottoNumbers lottoNumbers = new LottoNumbers(List.of(1, 2, 3, 4, 5, 6));

            assertAll(
                    () -> assertThat(lottoNumbers.contains(3)).isTrue(),
                    () -> assertThat(lottoNumbers.contains(10)).isFalse()
            );
        }
    }

    @Nested
    class 예외_테스트 {

        @Test
        void 로또_번호의_개수는_정확히_6개여야_한다() {
            assertAll(
                    () -> assertThatThrownBy(() -> new LottoNumbers(List.of(1, 2, 3, 4, 5)))
                            .isInstanceOf(IllegalArgumentException.class),
                    () -> assertThatThrownBy(() -> new LottoNumbers(List.of(1, 2, 3, 4, 5, 6, 7)))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        void 로또_번호는_1부터_45_사이여야_한다() {
            assertAll(
                    () -> assertThatThrownBy(() -> new LottoNumbers(List.of(0, 2, 3, 4, 5, 6)))
                            .isInstanceOf(IllegalArgumentException.class),
                    () -> assertThatThrownBy(() -> new LottoNumbers(List.of(1, 2, 3, 4, 5, 46)))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        void 로또_번호는_중복될_수_없다() {
            assertThatThrownBy(() -> new LottoNumbers(List.of(1, 2, 3, 4, 5, 5)))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}
