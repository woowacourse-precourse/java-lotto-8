package lotto.Utils;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class InputValidatorTest {
    InputValidator inputValidator;
    private static final String DELIMITER = ",";

    @BeforeEach
    void setUp() {
        inputValidator = new InputValidator();
    }

    @ParameterizedTest
    @ValueSource (strings = {
        "123",
        "001"
    })
    @DisplayName("정수형 문자가 입력되었을 때 예외가 발생하지 않는다.")
    void InputValidator_ValidateIntTest_Pass(String input) {
        assertDoesNotThrow(() -> {
            inputValidator.validateInt(input);
        });
    }

    @ParameterizedTest
    @ValueSource (strings = {
        "1,2",
        "abc",
        "0x7"
    })
    @DisplayName("정수형 문자가 아닌 값이 입력되었을 때 예외가 발생한다.")
    void InputValidator_ValidateIntTest_Fail(String input) {
        assertThrows(IllegalArgumentException.class, () -> {
            inputValidator.validateInt(input);
        });
    }

    @ParameterizedTest
    @ValueSource (strings = {
        "1",
        "42",
        "007"
    })
    @DisplayName("양의 정수형 문자가 입력되었을 때 예외가 발생하지 않는다.")
    void InputValidator_ValidatePositiveIntTest_Pass(String input) {
        assertDoesNotThrow(() -> {
            inputValidator.validatePositiveInt(input);
        });
    }

    @ParameterizedTest
    @ValueSource (strings = {
        "0",
        "-1",
        "abc"
    })
    @DisplayName("양의 정수형 문자가 아닌 값이 입력되었을 때 예외가 발생한다.")
    void InputValidator_ValidatePositiveIntTest_Fail(String input) {
        assertThrows(IllegalArgumentException.class, () -> {
            inputValidator.validatePositiveInt(input);
        });
    }

    @ParameterizedTest
    @ValueSource (strings = {
        "1,2,3,4,5,6",
        "10,20,30,40,50,60"
    })
    @DisplayName("쉼표로 구분된 정수 문자열이 입력되었을 때 예외가 발생하지 않는다.")
    void InputValidator_ValidateMultipleIntTest_Pass(String input) {
        assertDoesNotThrow(() -> {
            inputValidator.validateMultipleInt(input, DELIMITER);
        });
    }

    @ParameterizedTest
    @ValueSource (strings = {
        "1.2,3,4",
        "1,,3,4",
        "1, two, 3, 4"
    })
    @DisplayName("쉼표로 구분된 정수 문자열이 아닌 값이 입력되었을 때 예외가 발생한다.")
    void InputValidator_ValidateMultipleIntTest_Fail(String input) {
        assertThrows(IllegalArgumentException.class, () -> {
            inputValidator.validateMultipleInt(input, DELIMITER);
        });
    }

    @ParameterizedTest
    @ValueSource (strings = {
        "1,2,3,4,5,6",
        "10,20,30,40,50,60"
    })
    @DisplayName("쉼표로 구분된 양의 정수 문자열이 입력되었을 때 예외가 발생하지 않는다.")
    void InputValidator_ValidateMultiplePositiveIntTest_Pass(String input) {
        assertDoesNotThrow(() -> {
            inputValidator.validateMultiplePositiveInt(input, DELIMITER);
        });
    }

    @ParameterizedTest
    @ValueSource (strings = {
        "1,2,-3,4",
        "1,,3,4",
        "1, two, 3, 4"
    })
    @DisplayName("쉼표로 구분된 양의 정수 문자열이 아닌 값이 입력되었을 때 예외가 발생한다.")
    void InputValidator_ValidateMultiplePositiveIntTest_Fail(String input) {
        assertThrows(IllegalArgumentException.class, () -> {
            inputValidator.validateMultiplePositiveInt(input, DELIMITER);
        });
    }
}
