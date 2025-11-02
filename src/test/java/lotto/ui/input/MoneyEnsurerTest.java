package lotto.ui.input;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.function.Supplier;
import lotto.exception.ErrorMessage;
import lotto.util.Converter;
import lotto.util.Validator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

class MoneyEnsurerTest {

    private final Converter converter = new Converter();
    private final Validator validator = new Validator();
    private final MoneyEnsurer moneyEnsurer = new MoneyEnsurer(converter, validator);

    @ParameterizedTest
    @CsvSource({
            "1000, 1000",
            "10000, 10000",
            "100000, 100000",
            "7000, 7000",
            "50000, 50000"
    })
    @DisplayName("정상적인 양 입력은 정상적인 숫자로 변환하여 반환한다.")
    void moneyEnsurerTest_executeWithRetry_success(String input, int expected) {
        Supplier<String> inputSupplier = () -> input;
        Integer output = moneyEnsurer.executeWithRetry(inputSupplier);
        Assertions.assertEquals(expected, output);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/util/validatorTest/validateMoneyFail.csv", numLinesToSkip = 1)
    void moneyEnsurerTest_doExecute_fail(String input, String errorTitle) {
        ErrorMessage errorMessage = ErrorMessage.valueOf(errorTitle);

        assertThatThrownBy(() -> moneyEnsurer.doExecute(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(errorMessage.toString());
    }
}