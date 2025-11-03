package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningLottoTest {

    @DisplayName("당첨 번호가 6개가 아니면 예외가 발생한다.")
    @Test
    void createByInvalidNumberCount() {
        assertThatThrownBy(() -> new WinningLotto("1,2,3,4,5", "7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호에 숫자가 아닌 문자가 포함되어 있으면 예외가 발생한다.")
    @Test
    void createByNonNumeric() {
        assertThatThrownBy(() -> new WinningLotto("1,2,3,4,5,a", "7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호에 1~45 범위를 벗어나는 숫자가 있으면 예외가 발생한다.")
    @Test
    void createByOutOfRangeNumber() {
        assertThatThrownBy(() -> new WinningLotto("1,2,3,4,5,46", "7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void createByDuplicateNumbers() {
        assertThatThrownBy(() -> new WinningLotto("1,2,3,4,5,5", "7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void createWithBonusNumberDuplicate() {
        // given
        String mainNumbers = "1,2,3,4,5,6";
        String bonusNumber = "6";

        // when & then
        assertThatThrownBy(() -> new WinningLotto(mainNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }
}