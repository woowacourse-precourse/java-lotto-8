package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoPurchaseTest {

    @DisplayName("구입 금액에 맞춰 정확한 개수의 Lotto 객체를 발행한다.")
    @Test
    void buyLottos_correctCount() {
        LottoPurchase lottoPurchase = new LottoPurchase();
        int purchaseAmount = 8000; // 8개 구매 예상

        List<Lotto> lottos = lottoPurchase.buyLottos(purchaseAmount);

        assertThat(lottos).hasSize(8);
        assertThat(lottos.get(0)).isInstanceOf(Lotto.class);
    }

    @DisplayName("유효하지 않은 금액으로는 로또를 발행할 수 없다.")
    @Test
    void buyLottos_invalidAmount() {
        LottoPurchase lottoPurchase = new LottoPurchase();
        int invalidAmount = 8500;

        assertThatThrownBy(() -> lottoPurchase.buyLottos(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }
}