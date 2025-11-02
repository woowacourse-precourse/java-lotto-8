package lotto.validation;

import lotto.io.validator.LottoInputValidator;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static lotto.io.constant.ErrorMessage.*;

public class BonusNumberInputTest {

    private final LottoInputValidator lottoInputValidator = new LottoInputValidator();

    @Test
    @DisplayName("보너스 번호가 입력받은 로또 번호에 포함되지 않은 1~45 사이의 숫자인 경우, 정상 처리")
    void validBonusNumber() {
        //given
        String bonusNumberInput = "10";
        Set<Integer> lottoNumbers = Set.of(1,2,3,4,5,6);
        //when
        int bonusNumber = lottoInputValidator.validateBonusNumber(bonusNumberInput, lottoNumbers);
        //then
        Assertions.assertThat(Integer.parseInt(bonusNumberInput)).isEqualTo(bonusNumber);
    }

    @Test
    @DisplayName("보너스 번호가 입력받은 로또 번호에 포함된 경우, IllegalArgumentException(INVALID_BONUS_NUMBER) 발생")
    void invalidBonusNumber_INVALID_BONUS_NUMBER() {
        // given
        String bonusNumberInput = "6";
        Set<Integer> lottoNumbers = Set.of(1,2,3,4,5,6);
        // expect
        Assertions.assertThatThrownBy(() -> lottoInputValidator.validateBonusNumber(bonusNumberInput, lottoNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_BONUS_NUMBER.getMessage());
    }

    @Test
    @DisplayName("보너스 번호가 양수가 아닌 경우, IllegalArgumentException(NON_POSITIVE_ERROR) 발생")
    void invalidBonusNumber_NON_POSITIVE_ERROR() {
        // given
        String bonusNumberInput = "-1";
        Set<Integer> lottoNumbers = Set.of(1,2,3,4,5,6);
        // expect
        Assertions.assertThatThrownBy(() -> lottoInputValidator.validateBonusNumber(bonusNumberInput, lottoNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NON_POSITIVE_ERROR.getMessage());
    }

    @Test
    @DisplayName("보너스 번호가 45를 초과하는 경우, IllegalArgumentException(RANGE_ERROR) 발생")
    void invalidBonusNumber_RANGE_ERROR() {
        // given
        String bonusNumberInput = "47";
        Set<Integer> lottoNumbers = Set.of(1,2,3,4,5,6);
        // expect
        Assertions.assertThatThrownBy(() -> lottoInputValidator.validateBonusNumber(bonusNumberInput, lottoNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(RANGE_ERROR.getMessage());
    }


}
