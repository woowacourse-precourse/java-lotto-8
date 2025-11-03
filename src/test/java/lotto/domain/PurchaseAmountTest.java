package lotto.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PurchaseAmountTest {


    @DisplayName("constructor(): 사용자가 로또 구입 금액을 입력한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1000", "5000", "10000"})
    void constructor_purchase_amount_success(String input) throws Exception {
        //given
        PurchaseAmount purchaseAmount = new PurchaseAmount(input);
        int expected = Integer.parseInt(input.trim());

        //when && then
        assertThat(purchaseAmount.getAmount()).isEqualTo(expected);
    }
}