package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningNumbersParserTest {

    @DisplayName("쉼표로 구분된 당첨 번호 문자열로 생성한다")
    @Test
    void 쉼표로_구분된_당첨_번호_문자열로_생성한다() {
        WinningNumbers winningNumbers = new WinningNumbers("1,2,3,4,5,6");
        assertThat(winningNumbers.getLotto().contains(1)).isTrue();
        assertThat(winningNumbers.getLotto().contains(6)).isTrue();
    }

    @DisplayName("공백이 포함된 당첨 번호 문자열로 생성한다")
    @Test
    void 공백이_포함된_당첨_번호_문자열로_생성한다() {
        WinningNumbers winningNumbers = new WinningNumbers("1, 2, 3, 4, 5, 6");
        assertThat(winningNumbers.getLotto().contains(1)).isTrue();
        assertThat(winningNumbers.getLotto().contains(6)).isTrue();
    }

    @DisplayName("숫자가 아닌 문자가 포함되면 예외가 발생한다")
    @Test
    void 숫자가_아닌_문자가_포함되면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningNumbers("1,2,3,4,5,a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}

