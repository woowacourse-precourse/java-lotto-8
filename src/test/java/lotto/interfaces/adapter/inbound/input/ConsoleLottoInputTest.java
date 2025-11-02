package lotto.interfaces.adapter.inbound.input;

import lotto.interfaces.adapter.inbound.exception.IntegerNumberException;
import lotto.interfaces.adapter.inbound.exception.NumberOutOfRangeException;
import lotto.interfaces.adapter.inbound.parse.LottoNumberParser;
import lotto.interfaces.adapter.inbound.reader.RequestReader;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ConsoleLottoInputTest {

    @ParameterizedTest
    @DisplayName("로또번호가_정수가 아닐 경우 예외")
    @ValueSource(strings = {"1,2,3,4,5,6,,", "1,2,34, 5,6", ",,,,,1,2,3,4,5,6", "+1,+2,+3,+4,+5,+6", "-1,-2,-3,-4,-5,-6"})
    void 로또번호가_정수가_아닐_경우_예외(String s) {
        // give
        ConsoleLottoInput consoleLottoInput = new ConsoleLottoInput(new MockRequestReader(s), new LottoNumberParser());

        // when && then
        assertThatThrownBy(consoleLottoInput::askNumbers)
                .isInstanceOf(IntegerNumberException.class);
    }

    @ParameterizedTest
    @DisplayName("로또번호가_정수가 맞을 경우")
    @ValueSource(strings = {"1,2,3,4,5,6"})
    void 로또번호가_정수가_맞을_경우(String s) {
        // give
        ConsoleLottoInput consoleLottoInput = new ConsoleLottoInput(new MockRequestReader(s), new LottoNumberParser());

        // when
        List<Integer> numbers = consoleLottoInput.askNumbers();

        // then
        assertThat(numbers).isEqualTo(List.of(1, 2, 3, 4, 5, 6));
    }

    @ParameterizedTest
    @DisplayName("구입 금액이 정수가 아닐 경우 예외")
    @ValueSource(strings = {"4000,", "500_0", "8000i", "+1000", "-1000", "+8000"})
    void 구입_금액이_정수가_아닐_경우_예외(String s) {
        // give
        ConsoleLottoInput consoleLottoInput = new ConsoleLottoInput(new MockRequestReader(s), new LottoNumberParser());

        // when && then
        assertThatThrownBy(consoleLottoInput::askPurchaseMoney)
                .isInstanceOf(IntegerNumberException.class);
    }

    @ParameterizedTest
    @DisplayName("구입 금액이 정수가 맞을 경우")
    @ValueSource(strings = {"1000", "2000", "3000"})
    void 구입_금액이_정수가_맞을_경우(String s) {
        // give
        ConsoleLottoInput consoleLottoInput = new ConsoleLottoInput(new MockRequestReader(s), new LottoNumberParser());

        // when
        long money = consoleLottoInput.askPurchaseMoney();

        // then
        assertThat(money).isEqualTo(Integer.parseInt(s));
    }

    @ParameterizedTest
    @DisplayName("보너스 번호가 정수가 아닐 경우")
    @ValueSource(strings = {"", "123,43", "  ", "+1", "-1"})
    void 보너스_번호가_정수가_아닐_경우_예외(String s) {
        // give
        ConsoleLottoInput consoleLottoInput = new ConsoleLottoInput(new MockRequestReader(s), new LottoNumberParser());

        // when && then
        assertThatThrownBy(consoleLottoInput::askBonusNumber)
                .isInstanceOf(IntegerNumberException.class);
    }

    @ParameterizedTest
    @DisplayName("보너스 번호가 정수가 맞을 경우")
    @ValueSource(strings = {"1", "5", "10"})
    void 보너스_번호가_정수가_맞을_경우(String s) {
        // give
        ConsoleLottoInput consoleLottoInput = new ConsoleLottoInput(new MockRequestReader(s), new LottoNumberParser());

        // when
        int bonusNumber = consoleLottoInput.askBonusNumber();

        // then
        assertThat(bonusNumber).isEqualTo(Integer.parseInt(s));
    }

    @ParameterizedTest
    @DisplayName("숫자 범위를 초과 했을 경우 예외")
    @ValueSource(strings = {"2147483645675765765213213765768", "687687687687687686821321312321678687"})
    void 정수_범위를_초과_했을_경우_예외(String s) {
        // give
        ConsoleLottoInput consoleLottoInput = new ConsoleLottoInput(new MockRequestReader(s), new LottoNumberParser());

        // when && then
        assertThatThrownBy(consoleLottoInput::askBonusNumber)
                .isInstanceOf(NumberOutOfRangeException.class);

        assertThatThrownBy(consoleLottoInput::askPurchaseMoney)
                .isInstanceOf(NumberOutOfRangeException.class);
    }


    private static class MockRequestReader implements RequestReader {
        private final String message;

        private MockRequestReader(String message) {
            this.message = message;
        }

        @Override
        public String prompt() {
            return message;
        }
    }

}
