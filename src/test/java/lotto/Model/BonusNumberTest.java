package lotto.Model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatNoException;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class BonusNumberTest {

    @Test
    void 보너스번호_정상_입력(){
        assertThatNoException().isThrownBy(() -> new BonusNumber("35"));
    }

    @Test
    void 보너스번호_입력하지_않으면_예외발생(){
        assertThatThrownBy(() -> new BonusNumber(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스번호_숫자가_아닌_다른문자_입력하면_예외발생(){
        assertThatThrownBy(() -> new BonusNumber("asdgadfg"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스번호에_공백을_넣으면_예외발생(){
        assertThatThrownBy(() -> new BonusNumber("1 2"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스번호가_1부터_45까지의_숫자가_아니면_예외발생(){
        assertThatThrownBy(() -> new BonusNumber("51"))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
