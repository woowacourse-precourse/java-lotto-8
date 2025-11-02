package lotto.Model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

class WinningNumberTest {

    @Test
    void 당첨번호_정상_입력(){
        assertThatNoException().isThrownBy(() -> new WinningNumber("1,2,3,4,5,6"));
    }

    @Test
    void 당첨번호에_아무것도_입력하지_않으면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("입력해야 합니다.");
    }

    @Test
    void 당첨번호를_6개_입력하지_않으면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("6개여야 합니다.");
    }

    @Test
    void 당첨번호에_숫자_쉼표_외에_다른_문자를_입력하면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber("1,2,3,4,5,jk"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("다른 문자를 입력할 수 없습니다.");
    }

    @Test
    void 당첨번호에_공백을_넣으면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber("1,2,3, ,5,6"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("다른 문자를 입력할 수 없습니다.");
    }

    @Test
    void 당첨번호가_1부터_45까지의_숫자가_아니면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber("1,2,3,100,5,6"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45까지의 숫자여야 합니다.");
    }

    @Test
    void 당첨번호에_중복된_숫자가_있으면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber("1,2,3,4,5,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복된 숫자를 입력할 수 없습니다.");
    }

    @Test
    void 당첨번호가_쉼표로_시작하면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber(",1,2,3,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자로 시작하고");
    }

    @Test
    void 당첨번호가_쉼표로_끝나면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber("1,2,3,4,5,6,"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자로 끝나게 입력해야 합니다.");
    }

    @Test
    void 당첨번호_입력하면_정상_저장(){
        // given
        WinningNumber winningNumber = new WinningNumber("1,2,3,4,5,6");

        // when
        List<Integer> numbers = winningNumber.getWinningNumbers();

        // then
        assertThat(numbers).hasSize(6);
    }
}