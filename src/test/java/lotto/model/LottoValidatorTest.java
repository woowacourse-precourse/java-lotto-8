package lotto.model;

import lotto.model.validator.LottoValidator;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class LottoValidatorTest {

    @Test
    void 로또금액이_1000원으로_나누어_떨어지지_않으면_예외발생(){
        assertThatThrownBy(() -> LottoValidator.validateLottoPrice("1500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1,000원 단위로");
    }

    @Test
    void 로또금액이_숫자가_외에_다른문자가_포함되어있으면_예외발생(){
        assertThatThrownBy(() -> LottoValidator.validateLottoPrice("1500k"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자만 입력");
    }

    @Test
    void 로또금액이_비어있으면_예외발생(){
        assertThatThrownBy(() -> LottoValidator.validateLottoPrice(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("아무것도");
    }

    @Test
    void 로또금액이_0이면_예외발생(){
        assertThatThrownBy(() -> LottoValidator.validateLottoPrice("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("0보다");
    }

}
