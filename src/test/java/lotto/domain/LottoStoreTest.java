package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@DisplayName("로또 상점 (LottoStore)")
class LottoStoreTest {

    @Test
    @DisplayName("구입 금액을 입력받으면, 1,000원당 한 장씩 로또를 발행한다")
    void shouldGenerateCorrectNumberOfLottosBasedOnPurchaseAmount() {
        // Given
        LottoStore store = new LottoStore();
        int purchaseAmount = 8000;

        // When
        List<Lotto> lottos = store.purchaseLottos(purchaseAmount);

        // Then
        assertThat(lottos)
                .as("8,000원을 입력했으므로 8개의 로또가 생성되어야 한다")
                .hasSize(8);

        assertThat(lottos)
                .as("모든 로또는 중복되지 않은 6개의 숫자를 가져야 한다")
                .allSatisfy(lotto -> {
                    assertThat(lotto.getNumbers()).hasSize(6);
                    assertThat(lotto.getNumbers()).doesNotHaveDuplicates();
                });
    }
}
