package lotto;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class WinningNumberInputFormatUtilTest {

    @Nested
    class 로또_당첨_번호는 {

        @Test
        void 올바른_번호를_입력하면_로또번호를_반환한다() {
            //given
            String lottoNumber = "12, 4, 23, 6, 39, 40";

            //when
            List<Integer> lottoNumbers = WinningNumberInputFormatUtil.parseLottoNumber(lottoNumber);

            //then
            assertThat(lottoNumbers).hasSize(6);
            assertThat(lottoNumbers).containsExactlyInAnyOrder(12, 4, 23, 6, 39, 40);
            assertThat(lottoNumbers).allMatch(number -> number >=1 && number <=45);
        }

        @ParameterizedTest
        @MethodSource("provideInvalidLottoNumbers")
        void 잘못된_번호를_입력하면_예외를_반환한다(String lottoNumbers) {
            //expected
            Assertions.assertThrows(IllegalArgumentException.class, () -> WinningNumberInputFormatUtil.parseLottoNumber(lottoNumbers));
        }

        private static Stream<Arguments> provideInvalidLottoNumbers() {
            return Stream.of(
                    Arguments.of(""),
                    Arguments.of((String)null),
                    Arguments.of(" "),
                    Arguments.of("12, 13, 14, 15, 16, 17, 18"),
                    Arguments.of("12, 13, 14, 15, 16, 77"),
                    Arguments.of("0, 13, 14, 15, 16, 19"),
                    Arguments.of("fdf"),
                    Arguments.of("12, 13, 14, 15, 16, 16")
            );
        }
    }
}