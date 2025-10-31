package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LottoPurchasePolicyTest {

    @ParameterizedTest
    @CsvSource(value = {"1000,1","10000,10"})
    void 금액을_천원단위로_나눈다(int amount,int expected) {
        LottoPurchasePolicy lottoPurchasePolicy = new LottoPurchasePolicy(1000);

        int count = lottoPurchasePolicy.calculatePurchasableCount(amount);

        assertThat(count).isEqualTo(expected);
    }
}
