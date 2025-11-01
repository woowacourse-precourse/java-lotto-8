package lotto;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class AmountInputFormatUtilTest {

    @Nested
    class 금액_입력값은 {

        @Test
        void 올바른_금액을_입력하면_true를_반환한다() {
            //given
            String amount = "2000";
            AmountInputFormatUtil amountInputFormatUtil = new AmountInputFormatUtil();

            //when
            boolean validationResult = amountInputFormatUtil.checkValidation(amount);

            //then
            assertThat(validationResult).isTrue();
        }

        @ParameterizedTest
        @MethodSource("provideInvalidAmount")
        void 잘못된_금액을_입력하면_예외를_반환한다(String input) {
            //given
            AmountInputFormatUtil amountInputFormatUtil = new AmountInputFormatUtil();

            //expected
            Assertions.assertThrows(IllegalArgumentException.class, () -> amountInputFormatUtil.checkValidation(input));
        }

        private static Stream<Arguments> provideInvalidAmount() {
            return Stream.of(
                    Arguments.of("1200"),
                    Arguments.of((String) null),
                    Arguments.of("fdsd"),
                    Arguments.of(""),
                    Arguments.of(" ")
            );
        }
    }

}