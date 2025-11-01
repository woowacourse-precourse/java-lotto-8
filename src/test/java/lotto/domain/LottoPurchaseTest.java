package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoPurchaseTest {
    @Test
    void 로또_구입_객체_생성() {
        PurchasePrice lottoPurchase = new PurchasePrice(14000);
        assertThat(lottoPurchase.calculateLottoCount()).isEqualTo(14);
    }

    @ParameterizedTest
    @ValueSource(ints = {900, 1500})
    void 로또_구입_금액_검증(int price) {
        assertThatThrownBy(() -> new PurchasePrice(price))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
