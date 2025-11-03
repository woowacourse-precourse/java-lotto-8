package lotto.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class LottoValidatorTest {

    LottoValidator lottoValidator = new LottoValidator();

    @Test
    @DisplayName("중복 테스트")
    public void distinctTest() {
        assertThatThrownBy(() -> {
            lottoValidator.validateLottoNumber("1,2,3,4,5,5");
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 중복된 숫자가 있습니다.");
    }

    @Test
    @DisplayName("길이 테스트")
    public void lengthTest() {
        assertThatThrownBy(() -> {
            lottoValidator.validateLottoNumber("1,2,3,4,5");
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 요소의 개수는 6개여야 합니다.");
    }

    @Test
    @DisplayName("숫자검증 테스트")
    public void validateNumberTest() {
        assertThatThrownBy(() -> {
            lottoValidator.validateLottoNumber("1,2,3,4,5,a");
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 숫자가 아닌 형식이 있습니다.");
    }

    @Test
    @DisplayName("범위 테스트")
    public void rangeTest() {
        assertThatThrownBy(() -> {
            lottoValidator.validateLottoNumber("1,2,3,4,5,46");
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호의 숫자 범위는 1~45까지입니다.");
    }

    @Test
    @DisplayName("쉼표1 테스트")
    public void commaTest1() {
        assertThatThrownBy(() -> {
            lottoValidator.validateLottoNumber("1,,2,3,4,5");
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 쉼표(,)는 연속으로 올 수 없습니다.");
    }

    @Test
    @DisplayName("쉼표2 테스트")
    public void commaTest() {
        assertThatThrownBy(() -> {
            lottoValidator.validateLottoNumber(",1,2,3,4,5");
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 쉼표(,)는 처음이나 끝에 올 수 없습니다.");
    }
}
