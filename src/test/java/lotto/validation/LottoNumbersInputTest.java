package lotto.validation;

import lotto.io.constant.ErrorMessage;
import lotto.io.validator.LottoInputValidator;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import static lotto.io.constant.ErrorMessage.*;

public class LottoNumbersInputTest {

    private final LottoInputValidator lottoInputValidator = new LottoInputValidator();

    @Test
    @DisplayName("쉼표 구분자로 1~45 사이의 중복되지 않는 6개의 숫자를 입력받은 경우, 정상 처리")
    void validLottoNumbers(){
        //given
        String lottoNumbersInput = "4,5,6,1,2,3";
        Set<Integer> expectedLottoNumbers = Arrays.stream(lottoNumbersInput.split(","))
                .map(Integer::parseInt)
                .collect(Collectors.toSet());

        //when
        Set<Integer> lottoNumbers = lottoInputValidator.validateLottoNumbers(lottoNumbersInput);

        //then
        Assertions.assertThat(lottoNumbers).containsExactlyInAnyOrderElementsOf(expectedLottoNumbers);

    }

    @Test
    @DisplayName("6개의 숫자가 쉼표 구분자로 구분되지 않는 경우, IllegalArgumentException(SEPARATOR_ERROR) 발생")
    void invalidLottoNumbers_SEPARATOR_ERROR_1(){
        //given
        String lottoNumbersInput = "3,4,5,6/7,8";

        // expect
        Assertions.assertThatThrownBy(() -> lottoInputValidator.validateLottoNumbers(lottoNumbersInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(SEPARATOR_ERROR.getMessage());
    }

    @Test
    @DisplayName("5개의 숫자를 입력받은 경우, IllegalArgumentException(SEPARATOR_ERROR) 발생")
    void invalidLottoNumbers_SEPARATOR_ERROR_2(){
        //given
        String lottoNumbersInput = "1,2,3,4,5";

        // expect
        Assertions.assertThatThrownBy(() -> lottoInputValidator.validateLottoNumbers(lottoNumbersInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(SEPARATOR_ERROR.getMessage());
    }

    @Test
    @DisplayName("숫자가 아닌 입력을 받은 경우, IllegalArgumentException(NON_POSITIVE_ERROR) 발생")
    void invalidLottoNumbers_NON_POSITIVE_ERROR_1(){
        //given
        String lottoNumbersInput = "s,4,5,6,7,8";

        // expect
        Assertions.assertThatThrownBy(() -> lottoInputValidator.validateLottoNumbers(lottoNumbersInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NON_POSITIVE_ERROR.getMessage());
    }

    @Test
    @DisplayName("하나의 숫자라도 양수가 아닌 경우, IllegalArgumentException(NON_POSITIVE_ERROR) 발생")
    void invalidLottoNumbers_NON_POSITIVE_ERROR_2(){
        //given
        String lottoNumbersInput = "-1,4,5,6,7,8";

        // expect
        Assertions.assertThatThrownBy(() -> lottoInputValidator.validateLottoNumbers(lottoNumbersInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NON_POSITIVE_ERROR.getMessage());
    }

    @Test
    @DisplayName("하나의 숫자라도 45를 초과하는 경우, IllegalArgumentException(RANGE_ERROR) 발생")
    void invalidLottoNumbers_RANGE_ERROR(){
        //given
        String lottoNumbersInput = "47,4,5,6,7,8";

        // expect
        Assertions.assertThatThrownBy(() -> lottoInputValidator.validateLottoNumbers(lottoNumbersInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(RANGE_ERROR.getMessage());
    }

    @Test
    @DisplayName("중복된 숫자가 존재하는 경우, IllegalArgumentException(NUMBER_DUPLICATED_ERROR) 발생")
    void invalidLottoNumbers_NUMBER_DUPLICATED_ERROR(){
        //given
        String lottoNumbersInput = "1,2,2,3,4,5";

        // expect
        Assertions.assertThatThrownBy(() -> lottoInputValidator.validateLottoNumbers(lottoNumbersInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NUMBER_DUPLICATED_ERROR.getMessage());
    }

}
