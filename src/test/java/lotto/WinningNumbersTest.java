package lotto;

import lotto.Validate.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class WinningNumbersTest {
    @DisplayName("당첨번호에 문자가 들어가면 예외가 발생한다.")
    @Test
    void 당첨번호에_문자가_들어가면_예외가_발생한다() {
        assertThatThrownBy(() -> WinningNumbers.validate("1,2,3,4,a,6"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @DisplayName("당첨번호의 개수가 6개가 아니면 예외가 발생한다.")
    @Test
    void 당첨번호의_개수가_6개가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> WinningNumbers.validate("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 당첨번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> WinningNumbers.validate("1,1,3,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨번호의 범위가 1부터 45 사이가 아니면 예외가 발생한다.")
    @Test
    void 당첨번호의_범위가_1부터_45_사이가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> WinningNumbers.validate("0,1,3,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨번호가 비어있으면 예외가 발생한다.")
    @Test
    void 당첨번호가_비어있으면_예외가_발생한다() {
        assertThatThrownBy(() -> WinningNumbers.validate(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨번호가 쉼표 외의 문자가 들어가면 예외가 발생한다.")
    @Test
    void 당첨번호가_쉼표_외의_문자가_들어가면_예외가_발생한다() {
        assertThatThrownBy(() -> WinningNumbers.validate("1,2,3,4,5.6"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}


