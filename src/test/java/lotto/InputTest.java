package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.presentation.Input;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class InputTest {

    @AfterEach
    void tearDown() {
        Console.close(); // 테스트마다 Console 입력 닫기
    }

    @Test
    @DisplayName("정상적인 금액 입력 시 금액을 반환한다")
    void inputValidAmount() {
        // given
        System.setIn(new ByteArrayInputStream("5000\n".getBytes()));

        // when
        long result = Input.inputAmount();

        // then
        assertThat(result).isEqualTo(5000);
    }

    @Test
    @DisplayName("숫자가 아닌 값을 입력하면 예외가 발생한다")
    void inputInvalidNumber() {
        // given
        System.setIn(new ByteArrayInputStream("abcd\n".getBytes()));

        // expect
        assertThatThrownBy(Input::inputAmount)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 입력값은 숫자여야 합니다.");
    }

    @Test
    @DisplayName("1000원 단위가 아닌 금액을 입력하면 예외가 발생한다")
    void inputNotDivisibleByThousand() {
        // given
        System.setIn(new ByteArrayInputStream("4500\n".getBytes()));

        // expect
        assertThatThrownBy(Input::inputAmount)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입금액은 1000원 단위여야 합니다.");
    }

    @Test
    @DisplayName("0 이하의 금액 입력 시 예외 발생")
    void inputZeroOrNegative() {
        // given
        System.setIn(new ByteArrayInputStream("-1\n".getBytes()));

        // expect
        assertThatThrownBy(Input::inputAmount)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입금액은 0보다 커야 합니다.");
    }

    @Test
    @DisplayName("정상적인 당첨 번호 입력 시 WinningNumbers 객체를 반환한다")
    void inputValidWinningNumbers() {
        // given
        String input = "1,2,3,4,5,6\n7\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // when
        var winningNumbers = Input.inputWinningNumbers();

        // then
        assertThat(winningNumbers).isNotNull();
    }

    @Test
    @DisplayName("비정상적인 로또 당첨 번호 입력 시 예외를 반환한다.")
    void inputWinningNumbersContainsInvalidLotto() {
        // given
        String input = "1,2,3,46,5,6\n7\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // when
        assertThatThrownBy(Input::inputWinningNumbers)
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("비정상적인 보너스 번호 입력 시 예외를 반환한다.")
    void inputWinningNumbersContainsInvalidBonusNumber() {
        // given
        String input = "1,2,3,4,5,6\n46\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // when
        assertThatThrownBy(Input::inputWinningNumbers)
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("당첨 번호와 보너스 번호 중복 시 예외를 반환한다.")
    void inputWinningNumbersContainsDuplication() {
        // given
        String input = "1,2,3,4,5,6\n6\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // when
        assertThatThrownBy(Input::inputWinningNumbers)
                .isInstanceOf(IllegalArgumentException.class);
    }
}