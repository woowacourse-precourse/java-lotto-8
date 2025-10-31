package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class WinningNumberTest {

    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5,6", "3,6,12,14,16,33"})
    void 팩토리메서드_from으로_인스턴스를_생성한다(String winningNumberInput) {
        // when
        WinningNumber winningNumber = WinningNumber.from(winningNumberInput);

        // then
        assertThat(winningNumber).isNotNull();
    }

    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5", "1,2,3", "1"})
    void 당첨번호를_6개_입력하지않으면_예외가_발생한다(String winningNumberInput) {
        assertThatThrownBy(() -> WinningNumber.from(winningNumberInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 6개여야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", ",", "일,이,삼,사,오,육", "1,2,3,4,5,칠"})
    void 입력을_쉼표로_구분한_문자가_숫자가_아닌경우_예외가_발생한다(String winningNumberInput) {
        assertThatThrownBy(() -> WinningNumber.from(winningNumberInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("숫자를 입력해야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5,5", "1,1,1,1,1,1"})
    void 당첨번호_입력에_중복이_있는경우_예외가_발생한다(String winningNumberInput) {
        assertThatThrownBy(() -> WinningNumber.from(winningNumberInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("로또 번호는 중복일 수 없습니다.");
    }

}