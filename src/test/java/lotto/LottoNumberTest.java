package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

class LottoNumberTest {

    @DisplayName("숫자가 같으면 동일하다")
    @Test
    void equal_test() {
        LottoNumber number1 = new LottoNumber(LottoNumberType.ORDINARY_NUMBER, 1);
        LottoNumber number2 = new LottoNumber(LottoNumberType.ORDINARY_NUMBER, 1);
        LottoNumber number3 = new LottoNumber(LottoNumberType.BONUS_NUMBER, 1);
        assertEquals(number1, number2);
        assertEquals(number1, number3);
    }

    @DisplayName("숫자는 1~45까지 숫자를 가질 수 있다.")
    @Test
    void validateNumberRange() {
        assertThatThrownBy(() -> new LottoNumber(99))
                .isInstanceOf(IllegalArgumentException.class);
    }

}