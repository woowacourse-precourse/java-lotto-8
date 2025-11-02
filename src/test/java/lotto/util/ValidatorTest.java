package lotto.util;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.List;
import java.util.stream.Stream;
import lotto.exception.ErrorMessage;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class ValidatorTest {
    private final Validator validator = new Validator();

    @ParameterizedTest
    @ValueSource(ints = {1_000, 10_000, 100_000, 7_000, 50_000})
    void validateMoney_success(int input) {
        assertDoesNotThrow(
                () -> validator.validateBuyingAmount(input)
        );
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/util/validatorTest/validateMoneyFail.csv", numLinesToSkip = 1)
    void validateMoney_fail(int input, String errorTitle) {
        ErrorMessage errorMessage = ErrorMessage.valueOf(errorTitle);

        Assertions.assertThatThrownBy(() -> validator.validateBuyingAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(errorMessage.toString());
    }

    @ParameterizedTest
    @MethodSource("goodWinningNumbers")
    void validateWinningNumber_success(List<Integer> winningNumbers) {
        assertDoesNotThrow(
                () -> validator.validateWinningNumber(winningNumbers)
        );
    }

    @ParameterizedTest
    @MethodSource("badWinningNumbers")
    void validateWinningNumber_fail(
            List<Integer> winningNumber,
            String errorTitle
    ) {
        ErrorMessage errorMessage = ErrorMessage.valueOf(errorTitle);
        Assertions.assertThatThrownBy(() -> validator.validateWinningNumber(winningNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(errorMessage.toString());
    }


    @ParameterizedTest
    @MethodSource("goodBonusNumberAndWinningNumbers")
    void validateBonusNumber_success(int bonusNumber, List<Integer> winningNumbers) {
        assertDoesNotThrow(
                () -> validator.validateBonusNumber(bonusNumber, winningNumbers)
        );
    }

    @ParameterizedTest
    @MethodSource("badBonusNumberAndWinningNumbers")
    void validateBonusNumber_fail(int bonusNumber, List<Integer> winningNumbers, String errorTitle) {
        ErrorMessage errorMessage = ErrorMessage.valueOf(errorTitle);

        Assertions.assertThatThrownBy(
                        () -> validator.validateBonusNumber(bonusNumber, winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(errorMessage.toString());
    }

    static Stream<List<Integer>> goodWinningNumbers() {
        return Stream.of(
                List.of(1, 2, 3, 4, 5, 6),
                List.of(10, 20, 30, 40, 41, 42),
                List.of(45, 44, 43, 42, 41, 40)
        );
    }

    static Stream<Arguments> badWinningNumbers() {
        return Stream.of(
                //개수 오류
                Arguments.of(
                        List.of(1, 2, 3, 4, 5), "LOTTO_SIZE_ERROR"
                ),
                Arguments.of(
                        List.of(1, 2), "LOTTO_SIZE_ERROR"
                ),
                Arguments.of(
                        List.of(1, 2, 3, 4, 5, 6, 7), "LOTTO_SIZE_ERROR"
                ),
                //범위 오류 테스트
                Arguments.of(
                        List.of(45, 46, 47, 48, 49, 50), "LOTTO_NUMBER_RANGE_ERROR"
                ),
                Arguments.of(
                        List.of(41, 42, 43, 44, 45, 46), "LOTTO_NUMBER_RANGE_ERROR"
                ),
                //중복 오류
                Arguments.of(
                        List.of(1, 2, 3, 4, 5, 1), "NUMBER_UNIQUENESS_ERROR"
                ),
                Arguments.of(
                        List.of(1, 1, 1, 1, 1, 1), "NUMBER_UNIQUENESS_ERROR"
                )
        );
    }

    static Stream<Arguments> goodBonusNumberAndWinningNumbers() {
        return Stream.of(
                Arguments.of(
                        7,
                        List.of(1, 2, 3, 4, 5, 6)
                ),
                Arguments.of(
                        45,
                        List.of(4, 9, 22, 25, 39, 42)
                )
        );
    }

    static Stream<Arguments> badBonusNumberAndWinningNumbers() {
        return Stream.of(
                //보너스 넘버가 0 이하임.
                Arguments.of(
                        0,
                        List.of(1, 2, 3, 4, 5, 6),
                        "NOT_POSITIVE_NUMBER"
                ),
                Arguments.of(
                        -100,
                        List.of(4, 9, 22, 25, 39, 42),
                        "NOT_POSITIVE_NUMBER"
                ),
                //보너스 넘버가 유일성을 가지지 못함
                Arguments.of(
                        1,
                        List.of(1, 2, 3, 4, 5, 6),
                        "BONUS_NUMBER_UNIQUENESS_ERROR"
                ),
                Arguments.of(
                        25,
                        List.of(4, 9, 22, 25, 39, 42),
                        "BONUS_NUMBER_UNIQUENESS_ERROR"
                )
        );
    }
}