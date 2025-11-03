package lotto.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LottoPurchaseAmountTest {


    @DisplayName("constructor(): 사용자가 로또 구입 금액을 입력한다.")
    @ParameterizedTest
    @ValueSource(ints = {1_000, 5_000, 10_000})
    void constructor_lotto_purchase_amount_success(int input) throws Exception {
        //given
        LottoPurchaseAmount lottoPurchaseAmount = LottoPurchaseAmount.of(input);

        //when && then
        assertThat(lottoPurchaseAmount.getAmount()).isEqualTo(input);
    }

    @DisplayName("validateNonBlank() : 로또 구입 금액에 빈 문자열이 들어가는 경우")
    @ParameterizedTest
    @ValueSource(strings = {"", "    "})
    void validateNonBlank_lotto_purchase_amount_fail(String amount) throws Exception {
        //given
        String exceptionMessage = "[ERROR] 구입금액은 비어있거나 공백일 수 없습니다.";

        //when && then
        assertThatThrownBy(() -> LottoPurchaseAmount.parse(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(exceptionMessage);
    }

    @DisplayName("validateDigits() : 구입 금액에 문자가 들어가는 경우")
    @ParameterizedTest
    @ValueSource(strings = {"1,000", "1,000,000", "1000e", "dollar", "e1000"})
    void validateDigits_lotto_purchase_amount_fail(String amount) throws Exception {
        //given
        String exceptionMessage = "[ERROR] 구입금액에 문자를 입력할 수 없습니다.";

        //when //then
        assertThatThrownBy(() -> LottoPurchaseAmount.parse(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(exceptionMessage);
    }

    @DisplayName("validateRange() : 구입 금액이 1,000원 이하, 10,000,000원 이상인 경우")
    @ParameterizedTest
    @ValueSource(ints = {0, 100, 999, 100000000})
    void validateRange_lotto_purchase_amount_fail(int amount) throws Exception {
        //given
        String exceptionMessage = "[ERROR] 구입금액 범위를 벗어났습니다. 1,000원 ~ 10,000,000원 내 금액을 입력해주세요.";

        //when //then
        assertThatThrownBy(() -> LottoPurchaseAmount.of(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(exceptionMessage);
    }

    @DisplayName("validateUnit() : 구입 금액이 1,000원 단위가 아닌 경우")
    @ParameterizedTest
    @ValueSource(ints = {1001, 1004, 369369})
    void validateUnit_lotto_purchase_amount_fail(int amount) throws Exception {
        //given
        String exceptionMessage = "[ERROR] 구입금액은 1,000원 단위로 입력해주세요.";

        //when //then
        assertThatThrownBy(() -> LottoPurchaseAmount.of(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(exceptionMessage);
    }

    @DisplayName("getTicketQuantity() : 구입 금액으로 발행할 로또 수량을 출력한다.")
    @ParameterizedTest
    @CsvSource({
            "1000,1",
            "5000,5",
            "10000,10",
    })
    void getTicketQuantity_lotto_purchase_amount_success(
            String purchaseAmount,
            String quantity
    ) throws Exception {
        //given
        LottoPurchaseAmount lottoPurchaseAmount = LottoPurchaseAmount.parse(purchaseAmount);

        //when && then
        assertThat(lottoPurchaseAmount.getTicketQuantity())
                .isEqualTo(Integer.parseInt(quantity));
    }
}