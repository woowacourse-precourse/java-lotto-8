package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class BonusNumberTest {

    @Test
    void 팩토리메서드_from으로_인스턴스를_생성한다() {
        // given
        WinningNumber winningNumber = WinningNumber.from("1,2,3,4,5,6");
        String bonusNumberInput = "7";

        // when
        BonusNumber bonusNumber = BonusNumber.from(bonusNumberInput, winningNumber);

        // then
        assertThat(bonusNumber).isNotNull();
    }

    @Test
    void 당첨번호와_동일한_보너스번호가_입력되면_예외가_발생한다() {
        // given
        WinningNumber winningNumber = WinningNumber.from("1,2,3,4,5,6");
        String bonusNumberInput = "1";

        // when & then
        assertThatThrownBy(() -> BonusNumber.from(bonusNumberInput, winningNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"일", "이십5", "3.3"})
    void 보너스번호에_정수_외의_문자가_들어오면_예외가_발생한다(String bonusInput) {
        // given
        WinningNumber winningNumber = WinningNumber.from("1,2,3,4,5,6");

        // when & then
        assertThatThrownBy(() -> BonusNumber.from(bonusInput, winningNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자만 입력할 수 있습니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "46"})
    void 보너스번호에_로또번호_범위_외_숫자가_들어오면_예외가_발생한다(String bonusInput) {
        // given
        WinningNumber winningNumber = WinningNumber.from("1,2,3,4,5,6");

        // when & then
        assertThatThrownBy(() -> BonusNumber.from(bonusInput, winningNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자는 1부터 45 범위만 가능합니다.");
    }
}