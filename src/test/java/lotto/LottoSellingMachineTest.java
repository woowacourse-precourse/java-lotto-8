package lotto;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class LottoSellingMachineTest {

    @Nested
    class 로또_발행_기계는 {

        @Test
        void 구매_금액이_들어오면_해당되는_수량만큼_로또를_반환해준다() {
            //given
            String moneyAmount = "4000";
            int expectedLottoSize = Integer.parseInt(moneyAmount) / 1000;

            //when
            List<Lotto> purchasedLotto = LottoSellingMachine.sell(moneyAmount);

            //then
            assertThat(purchasedLotto).hasSize(expectedLottoSize);
            assertThat(purchasedLotto).allMatch(Objects::nonNull);
        }
    }

    @ParameterizedTest
    @MethodSource("provideInvalidAmount")
    void 잘못된_금액을_입력하면_예외를_반환한다(String input) {
        //expected
        Assertions.assertThrows(IllegalArgumentException.class, () -> LottoSellingMachine.sell(input));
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