package lotto.util;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.exception.ErrorMessage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ConverterTest {

    private final Converter converter = new Converter();

    @ParameterizedTest
    @CsvSource(value = {
            "1000, 1000",
            "1500, 1500",
            "17000 , 17000",
            "   18000, 18000",
            "-5000, -5000",
            "0, 0"
    })
    void convert_success(String input, int expected) {
        int converted = converter.convertToInteger(input);
        Assertions.assertEquals(expected, converted);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "text",
            "1%",
            "1two3four"
    })
    void convert_fail(String input) {
        assertThatThrownBy(() -> converter.convertToInteger(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INPUT_ERROR.toString());
    }
}