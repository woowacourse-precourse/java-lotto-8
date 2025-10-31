package lotto.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.exception.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class InputParserTest {

    private final InputParser inputParser = new InputParser();

    @Test
    @DisplayName("공백 값 입력시 예외가 발생한다.")
    void occurExceptionWhenPurchaseAmountIsEmpty() throws Exception{
        assertThatThrownBy(() -> inputParser.parsePurchaseAmount(" "))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorMessage.EMPTY_INPUT.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"a", ",", "1.2"})
    @DisplayName("정수가 아닌 값 입력시 예외가 발생한다.")
    void occurExceptionWhenPurchaseAmountIsNotInteger(String invalidPurchaseAmount) throws Exception{
        assertThatThrownBy(() -> inputParser.parsePurchaseAmount(invalidPurchaseAmount))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
    }

    @Test
    @DisplayName("올바른 값 입력시 총액이 반환된다.")
    void returnPurchaseAmountWhenPurchaseAmountIsValid() throws Exception{
        // given
        String input = "1000";

        // when
        int amount = inputParser.parsePurchaseAmount(input);

        // then
        assertThat(amount).isEqualTo(1000);
    }

    @Test
    @DisplayName("공백 입력시 로또가 생성되지 않는다.")
    void occurExceptionWhenLottoIsEmpty() throws Exception{
        assertThatThrownBy(() -> inputParser.parseLotto(" "))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorMessage.EMPTY_INPUT.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"a", ",", "1.2"})
    @DisplayName("올바르지 않은 값 입력시 로또가 생성되지 않는다.")
    void occurExceptionWhenLottoNumberIsNotInteger(String invalidNumber) throws Exception{
        assertThatThrownBy(() -> inputParser.parseLotto("1, 2, 3, 4, 5, " + invalidNumber))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
    }

    @Test
    @DisplayName("올바른 값 입력시 로또가 생성된다.")
    void returnLottoWhenValidLotto() throws Exception{
        // given
        String input = "1, 2, 3, 4, 5, 6";

        // when
        List<Integer>  lotto = inputParser.parseLotto(input);

        // then
        assertThat(lotto).isEqualTo(List.of(1, 2, 3, 4, 5, 6));
    }

    @Test
    @DisplayName("공백 값 입력시 예외가 발생한다.")
    void occurExceptionWhenBonusNumberIsEmpty() throws Exception{
        assertThatThrownBy(() -> inputParser.parseBonusNumber(" "))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorMessage.EMPTY_INPUT.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"a", ",", "1.2"})
    @DisplayName("정수가 아닌 값 입력시 예외가 발생한다.")
    void occurExceptionWhenBonusNumberIsNotInteger(String invalidPurchaseAmount) throws Exception{
        assertThatThrownBy(() -> inputParser.parseBonusNumber(invalidPurchaseAmount))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
    }

    @Test
    @DisplayName("올바른 값 입력시 보너스 숫자가 반환된다.")
    void returnPurchaseAmountWhenBonusNumberIsValid() throws Exception{
        // given
        String input = "1";

        // when
        int bonusNumber = inputParser.parseBonusNumber(input);

        // then
        assertThat(bonusNumber).isEqualTo(1);
    }
}