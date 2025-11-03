package lotto.util;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import lotto.error.UtilException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ReaderRuleTest {

    @Nested
    @DisplayName("PURCHASE_AMOUNT 테스트")
    class PurchaseAmountTest {
        @ParameterizedTest
        @ValueSource(strings = {"1000", "10000", "100000", "0"})
        @DisplayName("유효한 값일때 예외를 던지지 않는다.")
        void shouldNotThrowExceptionWhenValidInput(String input) {
            // given
            // when
            // then
            assertDoesNotThrow(() -> ReaderRule.PURCHASE_AMOUNT.validate(input));
        }

        @ParameterizedTest
        @ValueSource(strings = {"100", "1001", "999", "12345", "abc", "1000.5"})
        @DisplayName("유효하지 않은 값일때 예외를 던진다.")
        void shouldThrowExceptionWhenInvalidInput(String input) {
            // given
            // when
            // then
            assertThatThrownBy(() -> ReaderRule.PURCHASE_AMOUNT.validate(input))
                    .isInstanceOf(UtilException.class)
                    .hasMessage("[ERROR] 입력 형식에 맞지 않습니다. : 구매비용");
        }
    }

    @Nested
    @DisplayName("WINNING_NUMBER 테스트")
    class WinningNumberTest {
        @ParameterizedTest
        @ValueSource(strings = {"1,2,3,4,5,6", "10,20,30,40,45,45", "1,1,1,1,1,1", "45,44,43,42,41,40"})
        @DisplayName("유효한 값일때 예외를 던지지 않는다.")
        void shouldNotThrowExceptionWhenValidInput(String input) {
            // given
            // when
            // then
            assertDoesNotThrow(() -> ReaderRule.WINNING_NUMBER.validate(input));
        }

        @ParameterizedTest
        @ValueSource(strings = {
                "1,2,3,4,5",        // 5개만 입력
                "1,2,3,4,5,6,7",    // 7개 입력
                "1, 2, 3, 4, 5, 6", // 공백 포함
                "1,2,3,4,5,",       // 끝에 쉼표
                ",1,2,3,4,5",       // 앞에 쉼표
                "1,2,3,4,5,abc",    // 숫자가 아닌 값
                "1-2-3-4-5-6",      // 쉼표가 아닌 다른 구분자
                ""                  // 빈 문자열
        })
        @DisplayName("유효하지 않은 값일때 예외를 던진다.")
        void shouldThrowExceptionWhenInvalidInput(String input) {
            // given
            // when
            // then
            assertThatThrownBy(() -> ReaderRule.WINNING_NUMBER.validate(input))
                    .isInstanceOf(UtilException.class)
                    .hasMessage("[ERROR] 입력 형식에 맞지 않습니다. : 당첨번호");
        }
    }

    @Nested
    @DisplayName("BONUS_NUMBER 테스트")
    class BonusNumberTest {
        @ParameterizedTest
        @ValueSource(strings = {"0", "1", "9", "10", "45"})
        @DisplayName("유효한 값일때 예외를 던지지 않는다.")
        void shouldNotThrowExceptionWhenValidInput(String input) {
            // given
            // when
            // then
            assertDoesNotThrow(() -> ReaderRule.BONUS_NUMBER.validate(input));
        }

        @ParameterizedTest
        @ValueSource(strings = {
                "000",     // 3자리
                "1,2",     // 쉼표 포함
                "abc",     // 숫자 아님
                "-1",      // 음수
                "1.5",     // 소수
                "",        // 빈 문자열
                " 1"       // 공백 포함
        })
        @DisplayName("유효하지 않은 값일때 예외를 던진다.")
        void shouldThrowExceptionWhenInvalidInput(String input) {
            // given
            // when
            // then
            assertThatThrownBy(() -> ReaderRule.BONUS_NUMBER.validate(input))
                    .isInstanceOf(UtilException.class)
                    .hasMessage("[ERROR] 입력 형식에 맞지 않습니다. : 보너스번호");
        }
    }

}
