package lotto.exception;

import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class WinningNumberException {


    @Test
    void 당첨번호가_6개가_아니면_예외_발생() {
        List<Integer> invalidNumbers = List.of(1, 2, 3, 4, 5);
        assertThatThrownBy(() -> new WinningNumbers(invalidNumbers, 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호는 6개여야 합니다.");
    }

    @Test
    void 당첨번호에_중복이_있으면_예외_발생() {
        List<Integer> duplicatedNumbers = List.of(1, 2, 3, 3, 4, 5);
        assertThatThrownBy(() -> new WinningNumbers(duplicatedNumbers, 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호에 중복이 있습니다.");
    }

    @Test
    void 보너스번호가_당첨번호와_중복이면_예외_발생() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        assertThatThrownBy(() -> new WinningNumbers(winningNumbers, 3))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }

    @Test
    void 보너스번호가_1보다_작거나_45보다_크면_예외_발생() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        assertThatThrownBy(() -> new WinningNumbers(winningNumbers, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 1부터 45 사이여야 합니다.");

        assertThatThrownBy(() -> new WinningNumbers(winningNumbers, 46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 1부터 45 사이여야 합니다.");
    }

    @Test
    void 정상적인_입력이면_예외_없이_생성된다() {
        List<Integer> validNumbers = List.of(1, 2, 3, 4, 5, 6);
        new WinningNumbers(validNumbers, 7); // 예외 발생 X
    }


}
