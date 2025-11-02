package lotto.ui.input;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;
import lotto.exception.ErrorMessage;
import lotto.util.Converter;
import lotto.util.Validator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class BonusNumberEnsurerTest {

    private final Converter converter = new Converter();
    private final Validator validator = new Validator();
    private final BonusNumberEnsurer bonusNumberEnsurer = new BonusNumberEnsurer(converter, validator);

    @Test
    @DisplayName("정상적인 입력이 들어오면 보너스 번호를 정상적으로 반환한다")
    void BonusNumberEnsurerTest_executeWithRetry_success() {
        //given
        List<Integer> testWinningNumbers = List.of(1, 2, 3, 4, 5, 6);
        Supplier<String> inputSupplier = () -> "7";
        int expectedResult = 7;

        //when
        Integer ouput = bonusNumberEnsurer.executeWithRetry(inputSupplier, testWinningNumbers);

        //then
        Assertions.assertEquals(expectedResult, ouput);
    }

    @ParameterizedTest
    @MethodSource("badBonusNumberAndWinningNumbers")
    void bonusNumberEnsurerTest_doExecute_fail(String input, List<Integer> winningNumbers, String errorTitle) {
        ErrorMessage errorMessage = ErrorMessage.valueOf(errorTitle);

        assertThatThrownBy(
                () -> bonusNumberEnsurer.doExecute(input, winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(errorMessage.toString());
    }

    static Stream<Arguments> badBonusNumberAndWinningNumbers() {
        return Stream.of(
                // 보너스 넘버가 0 이하임. (String "0", "-100")
                Arguments.of(
                        "0",
                        List.of(1, 2, 3, 4, 5, 6),
                        "NOT_POSITIVE_NUMBER"
                ),
                Arguments.of(
                        "-100",
                        List.of(4, 9, 22, 25, 39, 42),
                        "NOT_POSITIVE_NUMBER"
                ),
                // 보너스 넘버가 유일성을 가지지 못함
                Arguments.of(
                        "1",
                        List.of(1, 2, 3, 4, 5, 6),
                        "BONUS_NUMBER_UNIQUENESS_ERROR"
                ),
                Arguments.of(
                        "25",
                        List.of(4, 9, 22, 25, 39, 42),
                        "BONUS_NUMBER_UNIQUENESS_ERROR"
                ),

                // 보너스 넘버가 로또 범위(1~45)를 벗어남
                Arguments.of(
                        "46",
                        List.of(1, 2, 3, 4, 5, 6),
                        "LOTTO_NUMBER_RANGE_ERROR"
                ),
                Arguments.of(
                        "100",
                        List.of(1, 2, 3, 4, 5, 6),
                        "LOTTO_NUMBER_RANGE_ERROR"
                )
        );
    }
}