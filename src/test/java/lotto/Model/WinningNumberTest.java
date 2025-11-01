package lotto.Model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.*;
import static org.junit.jupiter.api.Assertions.*;

class WinningNumberTest {

    @Test
    void 당첨번호_정상_입력(){
        assertThatNoException().isThrownBy(() -> new WinningNumber("1,2,3,4,5,6"));
    }

    @Test
    void 당첨번호에_아무것도_입력하지_않으면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨번호를_6개_입력하지_않으면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨번호에_숫자_쉼표_외에_다른_문자를_입력하면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber("1,2,3,4,5,jk"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨번호에_공백을_넣으면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber("1,2,3, ,5,6"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨번호가_1부터_45까지의_숫자가_아니면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber("1,2,3,100,5,6"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨번호에_중복된_숫자가_있으면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber("1,2,3,4,5,5"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨번호가_쉼표로_시작하면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber(",1,2,3,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨번호가_쉼표로_끝나면_예외발생(){
        assertThatThrownBy(() -> new WinningNumber("1,2,3,4,5,6,"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}