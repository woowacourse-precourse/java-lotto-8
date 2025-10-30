package lotto.validator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputValidatorTest {
    InputValidator validator;

    @Test
    void checkEmpty() {
        String input = "";
        validator = new InputValidator(input);
        assertThatThrownBy(() -> validator.checkEmpty())
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    void checkNumber1() {
        String input = "123";
        validator = new InputValidator(input);
        assertThat(validator.asInt()).isEqualTo(123);
    }

    @Test
    void checkNumber2() {
        String input = "1ab";
        validator = new InputValidator(input);
        assertThatThrownBy(() -> validator.checkNumeric(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("숫자를 나열했을 때 Integer리스트 반환")
    void checkNumberList() {
        String numbers = "1,2,3,4,5,6";
        validator = new InputValidator(numbers);
        assertThat(validator.checkNumeric()
                            .asListInt()).isEqualTo(List.of(1, 2, 3, 4, 5, 6));
    }

    @Test
    @DisplayName("숫자가아닌 문자가 섞여있을 때 예외가 터진다")
    void checkNumberListException() {
        String numbers = "a,2,3,4,5,6";
        validator = new InputValidator(numbers);
        assertThatThrownBy(() -> validator.checkNumeric("").asListInt())
                .isInstanceOf(IllegalArgumentException.class);
    }
}