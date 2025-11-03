package lotto.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoPurchaseAmountTest {


    @DisplayName("constructor(): 사용자가 로또 구입 금액을 입력한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1000", "5000", "10000"})
    void constructor_lotto_purchase_amount_success(String input) throws Exception {
        //given
        LottoPurchaseAmount lottoPurchaseAmount = new LottoPurchaseAmount(input);
        int expected = Integer.parseInt(input.trim());

        //when && then
        assertThat(lottoPurchaseAmount.getAmount()).isEqualTo(expected);
    }

    @DisplayName("validatePurchaseAmountNonBlank() : 로또 구입 금액에 빈 문자열이 들어가는 경우")
    @ParameterizedTest
    @ValueSource(strings = {"", "    "})
    void validatePurchaseAmountNonBlank_lotto_purchase_amount_fail(String amount) throws Exception {
        //given
        String exceptionMessage = "[ERROR] 구입금액은 비어있거나 공백일 수 없습니다.";

        //when && then
        assertThatThrownBy(() -> new LottoPurchaseAmount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(exceptionMessage);
    }

    @DisplayName("validatePurchaseAmountDigits() : 구입 금액에 문자가 들어가는 경우")
    @ParameterizedTest
    @ValueSource(strings = {"1,000", "1,000,000", "1000e", "dollar", "e1000"})
    void validatePurchaseAmountDigits_lotto_purchase_amount_fail(String amount) throws Exception {
        //given
        String exceptionMessage = "[ERROR] 구입금액에 문자를 입력할 수 없습니다.";

        //when //then
        assertThatThrownBy(() -> new LottoPurchaseAmount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(exceptionMessage);
    }

    @DisplayName("validateRange() : 구입 금액이 1,000원 이하, 10,000,000원 이상인 경우")
    @ParameterizedTest
    @ValueSource(strings = {"0", "0100", "999", "100000000"})
    void validateRange_lotto_purchase_amount_fail(String amount) throws Exception {
        //given
        String exceptionMessage = "[ERROR] 구입 금액 범위를 벗어났습니다. 1,000원 ~ 10,000,000원 내 금액을 입력해주세요.";

        //when //then
        assertThatThrownBy(() -> new LottoPurchaseAmount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(exceptionMessage);
    }

    @DisplayName("validateUnitFromAmount() : 구입 금액이 1,000원 단위가 아닌 경우")
    @ParameterizedTest
    @ValueSource(strings = {"1001", "1004","369369"})
    void validateUnitFromAmount_lotto_purchase_amount_fail(String amount) throws Exception {
        //given
        String exceptionMessage = "[ERROR] 구입 금액은 1,000원 단위로 입력해주세요.";

        //when //then
        assertThatThrownBy(() -> new LottoPurchaseAmount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(exceptionMessage);
    }
}