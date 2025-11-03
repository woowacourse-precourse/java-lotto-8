package lotto.service;

import lotto.model.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class BonusNumberValidatorTest {

    BonusNumberValidator bonusNumberValidator = new BonusNumberValidator();
    Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

    @Test
    @DisplayName("중복 테스트")
    public void duplicateTest() {
        String bonusNumber = "1";
        assertThatThrownBy(() -> {
            bonusNumberValidator.validateBonusNumber(bonusNumber, lotto);
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호가 당첨 번호와 중복됩니다.");
    }


    @Test
    @DisplayName("범위 테스트")
    public void rangeTest() {
        String bonusNumber = "46";
        assertThatThrownBy(() -> {
            bonusNumberValidator.validateBonusNumber(bonusNumber, lotto);
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 1~45 사이의 숫자여야 합니다.");
    }

    @Test
    @DisplayName("숫자여부 테스트")
    public void isNumberTest() {
        String bonusNumber = "1a";
        assertThatThrownBy(() -> {
            bonusNumberValidator.validateBonusNumber(bonusNumber, lotto);
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 숫자 형식이여야 합니다.");
    }

    @Test
    @DisplayName("빈값 테스트")
    public void emptyCheckTest() {
        String bonusNumber = "";
        assertThatThrownBy(() -> {
            bonusNumberValidator.validateBonusNumber(bonusNumber, lotto);
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 빈 문자열입니다.");
    }
}
