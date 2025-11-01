package lotto;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class BonusNumberInputFormatUtilTest {

    @Nested
    class 보너스_번호는 {

        @Test
        void 올바른_값이_들어오면_true를_반환한다() {
            //given
            String bonusNumber = "14";
            BonusNumberInputFormatUtil bonusNumberInputFormatUtil = new BonusNumberInputFormatUtil();

            //when
            boolean result = bonusNumberInputFormatUtil.checkValidation(bonusNumber);

            //then
            assertThat(result).isTrue();
        }

        @ParameterizedTest
        @MethodSource("provideInvalidBonusNumber")
        void 잘못된_값이_들어오면_예외를_반환한다(String input) {
            //given
            BonusNumberInputFormatUtil bonusNumberInputFormatUtil = new BonusNumberInputFormatUtil();


            //expected
            Assertions.assertThrows(IllegalArgumentException.class, () -> bonusNumberInputFormatUtil.checkValidation(input));
        }

        private static Stream<Arguments> provideInvalidBonusNumber() {
            return Stream.of(
                    Arguments.of((String) null),
                    Arguments.of(""),
                    Arguments.of(" "),
                    Arguments.of("90"),
                    Arguments.of("0"),
                    Arguments.of("fdj")
            );
        }

    }

}