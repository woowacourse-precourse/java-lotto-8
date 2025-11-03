package lotto.Input;

import lotto.common.ErrorMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.*;

class WinningNumbersStrategyTest {
    private WinningNumbersStrategy winningNumbersStrategy;

    @BeforeEach
    void setUp() {
        winningNumbersStrategy = new WinningNumbersStrategy();
    }

    @Test
    void 쉼표_기준으로_문자열_숫자로_변환() {
        List<Integer> expect = List.of(1, 2, 3, 4, 5, 6);
        String input = "1,2,3,4,5,6";
        List<Integer> actual = winningNumbersStrategy.parseInput(input);
        assertThat(expect).isEqualTo(actual);
    }

    @Test
    void 잘못된_구분자_사용시_예외() {
        String input = "1.2.3.4.5.6";

        assertThatThrownBy(() -> winningNumbersStrategy.parseInput(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_WINNING_NUMBER_FORMAT.getMessage());
    }

    @Test
    void 숫자형태_아닐시_예외() {
        String input = "1,2,3,4,5,d";

        assertThatThrownBy(() -> winningNumbersStrategy.parseInput(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_WINNING_NUMBER_FORMAT.getMessage());
    }

    @Test
    void 개수가_6개_미만일경우_예외() {
        List<Integer> input = List.of(1, 2, 3, 4, 5);
        assertThatThrownBy(() -> winningNumbersStrategy.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.WINNING_COUNT.getMessage());
    }

    @Test
    void 개수가_6개_초과일경우_예외() {
        List<Integer> input = List.of(1, 2, 3, 4, 5, 6, 7);
        assertThatThrownBy(() -> winningNumbersStrategy.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.WINNING_COUNT.getMessage());
    }

    @Test
    void 로또당첨번호가_범위에서벗어날경우_예외() {
        List<Integer> input = List.of(1, 2, 3, 4, 5, 100);
        assertThatThrownBy(() -> winningNumbersStrategy.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.WINNING_RANGE.getMessage());
    }

    @Test
    void 로또당첨번호가_서로_중복일경우_예외() {
        List<Integer> input = List.of(1, 1, 2, 3, 4, 5);
        assertThatThrownBy(() -> winningNumbersStrategy.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.WINNING_DUPLICATED.getMessage());
    }
}