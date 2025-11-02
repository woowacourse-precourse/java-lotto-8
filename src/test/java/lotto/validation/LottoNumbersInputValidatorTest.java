package lotto.validation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottoNumbersInputValidatorTest {

    // 예외 케이스
    @Test
    @DisplayName("로또 번호 입력에 null이 들어오면 예외가 발생한다.")
    void numbersInput_null_throwsException() {
        // when & then
        assertThatThrownBy(() -> LottoNumbersInputValidator.validate(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 번호 입력에 빈 문자열이 들어오면 예외가 발생한다.")
    void numbersInput_empty_throwsException() {
        assertThatThrownBy(() -> LottoNumbersInputValidator.validate(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {" ", "  ", "   ", "\t", "\n"})
    @DisplayName("로또 번호 입력에 공백만 있는 문자열이 들어오면 예외가 발생한다.")
    void numbersInput_blank_throwsException(String numbersInput) {
        assertThatThrownBy(() -> LottoNumbersInputValidator.validate(numbersInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "1, 2,3,4,5,6",
            "1,2, 3,4,5,6",
            "1,2,3, 4,5,6",
            " 1,2,3,4,5,6",
            "1,2,3,4,5,6 "
    })
    @DisplayName("로또 번호 입력에 공백이 섞여 있으면 예외가 발생한다.")
    void numbersInput_containsSpace_throwsException(String numbersInput) {
        assertThatThrownBy(() -> LottoNumbersInputValidator.validate(numbersInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "1,a,3,4,5,6",
            "1,2,b,4,5,6",
            "x,2,3,4,5,6",
            "1,2,3,4,5,6a",
            "1,2,3,4,5,"
    })
    @DisplayName("로또 번호 입력에 숫자가 아닌 값이 들어오면 예외가 발생한다.")
    void numbersInput_notNumber_throwsException(String numbersInput) {
        assertThatThrownBy(() -> LottoNumbersInputValidator.validate(numbersInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "1,2,3,4,5",
            "1,2,3,4,5,6,7",
            "1,2,3,4",
            "1,2,3,4,5,6,7,8,9",
            "1"
    })
    @DisplayName("로또 번호 입력에 6개가 아닌 개수가 들어오면 예외가 발생한다.")
    void numbersInput_lessThanSix_throwsException(String numbersInput) {
        assertThatThrownBy(() -> LottoNumbersInputValidator.validate(numbersInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "0,2,3,4,5,6",
            "1,46,3,4,5,6",
            "1,2,3,4,5,99",
            "50,2,3,4,5,6",
            "1,2,3,4,5,0"
    })
    @DisplayName("로또 번호 입력에 1 이상 45 이하가 아닌 값이 들어오면 예외가 발생한다.")
    void numbersInput_outOfRangeOneToFortyFive_throwsException(String numbersInput) {
        assertThatThrownBy(() -> LottoNumbersInputValidator.validate(numbersInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "1,1,3,4,5,6",
            "2,3,3,4,5,6",
            "1,2,3,4,4,6",
            "1,2,3,4,5,5",
            "6,6,6,6,6,6"
    })
    @DisplayName("로또 번호 입력에 중복된 번호가 들어오면 예외가 발생한다.")
    void numbersInput_duplicate_throwsException(String numbersInput) {
        assertThatThrownBy(() -> LottoNumbersInputValidator.validate(numbersInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 정상 케이스
    @ParameterizedTest
    @ValueSource(strings = {
            "1,2,3,4,5,6",
            "7,8,9,10,11,12",
            "13,14,15,16,17,18",
            "19,20,21,22,23,24",
            "25,26,27,28,29,30",
    })
    @DisplayName("로또 번호 입력이 정확히 6개면 통과된다")
    void numbersInput_sizeIsSix_passes(String numbersInput) {
        assertThatCode(() -> LottoNumbersInputValidator.validate(numbersInput))
                .doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "1,2,3,4,5,6",
            "7,8,9,10,11,12",
            "13,14,15,16,17,18",
            "19,20,21,22,23,24",
            "25,26,27,28,29,30",
    })
    @DisplayName("로또 번호 입력에 1 이상 45 이하의 값만 있으면 통과된다")
    void numbersInput_inRangeOneToFortyFive_passes(String numbersInput) {
        assertThatCode(() -> LottoNumbersInputValidator.validate(numbersInput))
                .doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "1,2,3,4,5,6",
            "7,8,9,10,11,12",
            "13,14,15,16,17,18",
            "19,20,21,22,23,24",
            "25,26,27,28,29,30",
    })
    @DisplayName("로또 번호 입력에 중복된 번호가 없으면 통과된다")
    void numbersInput_notDuplicate_passes(String numbersInput) {
        assertThatCode(() -> LottoNumbersInputValidator.validate(numbersInput))
                .doesNotThrowAnyException();
    }
}
