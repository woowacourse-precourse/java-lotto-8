package lotto.domain.entity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import lotto.exception.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class WinningNumbersTest {

    @Test
    @DisplayName("보너스 번호가 메인 번호와 중복되면 예외가 발생한다")
    void 보너스_번호가_메인과_중복이면_예외() {
        // given
        Lotto main = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new WinningNumbers(main, 6))
                .withMessageStartingWith(ErrorMessage.INPUT_DUPLICATED.toString());
    }

    @ParameterizedTest(name = "보너스 번호 범위 밖: {0}")
    @ValueSource(ints = {0, 46, -1, 100})
    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다")
    void 보너스_번호가_범위를_벗어나면_예외(int bonus) {
        // given
        Lotto main = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new WinningNumbers(main, bonus))
                .withMessageStartingWith(ErrorMessage.INPUT_OUT_OF_RANGE.toString());
    }

    @Test
    @DisplayName("정상 입력 시 메인/보너스 값을 보관한다")
    void 정상_입력_보관() {
        // given
        Lotto main = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when
        WinningNumbers w = new WinningNumbers(main, 7);

        // then
        assertThat(w.getBonus()).isEqualTo(7);
        assertThat(w.getMainNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }
}