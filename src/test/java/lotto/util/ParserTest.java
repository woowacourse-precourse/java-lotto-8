package lotto.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.error.UtilException;
import lotto.game.Money;
import lotto.lotto.WinningLotto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ParserTest {

    private Parser parser;

    @BeforeEach
    void setUp() {
        parser = new Parser();
    }

    @Nested
    @DisplayName("parseWinningTicket() 테스트")
    class ParseWinningLottoTest {
        @Test
        @DisplayName("유효한 당첨번호와 보너스번호 일때 WinningTicket 반환한다")
        void shouldReturnWinningLottoWhenValidInput() {
            // given
            String winningNumbers = "1,2,3,4,5,6";
            String bonusNumber = "7";

            // when
            WinningLotto result = parser.parseWinningLotto(winningNumbers, bonusNumber);

            // then
            assertThat(result).isNotNull();
            assertThat(result.getWinningNumberList())
                    .containsExactly(1, 2, 3, 4, 5, 6);
            assertThat(result.getBonusNumber())
                    .isEqualTo(7);
        }

        @ParameterizedTest
        @ValueSource(strings = {"1,2,3,4,5,abc", "a,b,c,d,e,f", "1,2,3,4,5,10.5"})
        @DisplayName("유효하지 않은 당첨번호 일때 예외를 던진다")
        void shouldThrowExceptionWhenInvalidWinningNumbers(String winningNumbers) {
            // given
            String bonusNumber = "7";

            // when
            // then
            assertThatThrownBy(() -> parser.parseWinningLotto(winningNumbers, bonusNumber))
                    .isInstanceOf(UtilException.class);
        }

        @ParameterizedTest
        @ValueSource(strings = {"abc", "1.5", "test"})
        @DisplayName("유효하지 않은 보너스번호 일때 예외를 던진다")
        void shouldThrowExceptionWhenInvalidBonusNumber(String bonusNumber) {
            // given
            String winningNumbers = "1,2,3,4,5,6";

            // when
            // then
            assertThatThrownBy(() -> parser.parseWinningLotto(winningNumbers, bonusNumber))
                    .isInstanceOf(UtilException.class);
        }
    }

    @Nested
    @DisplayName("parseMoney() 테스트")
    class ParseMoneyTest {
        @ParameterizedTest
        @ValueSource(strings = {"1000", "10000", "100000", "1000000", "0", "9223372036854775000"})
        @DisplayName("유효한 값일때 Money를 반환한다")
        void shouldReturnMoneyWhenValidInput(String input) {
            // given
            // when
            Money result = parser.parseMoney(input);

            // then
            Money expetedMoney = new Money(Long.parseLong(input));

            assertThat(result).isNotNull();
            assertThat(result)
                    .isEqualTo(expetedMoney);
        }

        @ParameterizedTest
        @ValueSource(strings = {"abc", "1000.5", "1,000", " ", "9223372036854776000"})
        @DisplayName("유효하지 않는 값일때 예외를 던진다")
        void shouldThrowExceptionWhenInvalidInput(String input) {
            // given
            // when
            // then
            assertThatThrownBy(() -> parser.parseMoney(input))
                    .isInstanceOf(UtilException.class);
        }
    }

}
