package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class LottoTest {

    @Nested
    class 기능_테스트 {

        @Test
        void 유효한_번호로_로또를_생성하면_정상적으로_생성된다() {
            assertDoesNotThrow(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6)));
        }

        @Test
        void 로또_번호는_6개이고_유효한_범위에_존재해야_하며_중복되지_않는다() {
            Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

            assertAll(
                    () -> assertThat(lotto.matchCountWith(new LottoNumbers(List.of(1, 2, 3, 4, 5, 6)))).isEqualTo(6),
                    () -> assertThat(lotto.toString()).isEqualTo("[1, 2, 3, 4, 5, 6]"),
                    () -> assertThat(lotto.contains(3)).isTrue(),
                    () -> assertThat(lotto.contains(46)).isFalse()
            );
        }
    }

    @Nested
    class 예외_테스트 {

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

        @Test
        void 로또_번호의_개수가_6개_미만이라면_예외가_발생한다() {
            assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void 유효한_로또_번호가_아니면_예외가_발생한다() {
            assertAll(
                    () -> assertThatThrownBy(() -> new Lotto(List.of(0, 2, 3, 4, 5, 6)))
                            .isInstanceOf(IllegalArgumentException.class),
                    () -> assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }
    }
}
