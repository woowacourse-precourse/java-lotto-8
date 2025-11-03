package lotto.domain;

import static lotto.constant.ErrorMessage.INVALID_PURCHASE_AMOUNT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.stream.Stream;
import lotto.constant.LottoPolicy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("구매 금액 관련 테스트")
public class PurchaseAmountTest {

    @DisplayName("[예외] 양의 정수가 아니면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"하나", " -1  ", "0"})
    void 양의_정수가_아니면_예외가_발생한다(String input) {
        // act & assert
        assertThatThrownBy(() -> PurchaseAmount.of(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("[예외] 천으로 나누어 떨어지지 않으면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"2500", "3333"})
    void 천으로_나누어_떨어지지_않으면_예외가_발생한다(String input) {
        // act & assert
        assertThatThrownBy(() -> PurchaseAmount.of(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_PURCHASE_AMOUNT.getMessage(LottoPolicy.LOTTO_PRICE));
    }

    @DisplayName("[성공] 양의 정수이며 1000으로 나누어 떨어지는 경우 예외가 발생하지 않는다.")
    @ParameterizedTest
    @ValueSource(strings = {"1000", "10000  ", " 14000"})
    void 양의_정수이며_1000으로_나누어_떨어지는_경우_예외가_발생하지_않는다(String input) {
        // act & assert
        assertDoesNotThrow(() -> PurchaseAmount.of(input));
    }

    @DisplayName("[성공] 구입 금액에 맞는 발행할 로또 수량을 반환한다.")
    @ParameterizedTest
    @MethodSource("구입금액과_로또개수_쌍")
    void 구입금액에_맞는_발행할_로또_수량을_반환한다(String input, int expected) {
        // arrange
        PurchaseAmount purchaseAmount = PurchaseAmount.of(input);

        // act
        int ticketCount = purchaseAmount.getTicketCount();

        //assert
        assertThat(ticketCount).isEqualTo(expected);
    }

    static Stream<Arguments> 구입금액과_로또개수_쌍() {
        return Stream.of(
                Arguments.of("1000", 1),
                Arguments.of("10000  ", 10),
                Arguments.of(" 14000", 14),
                Arguments.of("1000000", 1000),
                Arguments.of("1000000000", 1000000)
        );
    }
}
