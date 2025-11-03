package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LottoPurchasePolicyTest {

    @ParameterizedTest
    @CsvSource(value = {"1000,1", "10000,10"})
    void 금액을_천원단위로_나눈다(int amount, int expected) {
        LottoPurchasePolicy lottoPurchasePolicy = new LottoPurchasePolicy(1000);

        int count = lottoPurchasePolicy.calculatePurchasableCount(amount);

        assertThat(count).isEqualTo(expected);
    }

    @ValueSource(ints = {999, 1001})
    @ParameterizedTest
    void 천운단위_검증(int amount) {
        LottoPurchasePolicy lottoPurchasePolicy = new LottoPurchasePolicy(1000);

        assertThatIllegalArgumentException().isThrownBy(() -> lottoPurchasePolicy.calculatePurchasableCount(amount));
    }

    @ValueSource(ints = {999, 0, -1})
    @ParameterizedTest
    void 천원미만_검증(int amount) {
        LottoPurchasePolicy lottoPurchasePolicy = new LottoPurchasePolicy(1000);

        assertThatIllegalArgumentException().isThrownBy(() -> lottoPurchasePolicy.calculatePurchasableCount(amount));
    }
}
