package lotto.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottosGeneratorTest {

    @Test
    @DisplayName("주어진 입력 금액에 알맞는 수량의 로또가 발행된다.")
    void generate_test() {

        PurchasePrice purchasePrice = PurchasePrice.of(10_000);
        Lottos lottos = LottosGenerator.generate(purchasePrice);

        assertThat(lottos.getSize())
                .isEqualTo(purchasePrice.calculateLottoCount());
    }

}