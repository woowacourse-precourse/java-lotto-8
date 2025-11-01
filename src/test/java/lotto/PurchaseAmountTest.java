package lotto;

import lotto.model.PurchaseAmount;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PurchaseAmountTest {

    @Test
    @DisplayName("구입 금액을 입력하면 로또 개수를 계산한다")
    void 구입_금액으로_로또_개수를_계산한다() {
        PurchaseAmount purchaseAmount = new PurchaseAmount(8000);
        
        int lottoCount = purchaseAmount.getLottoCount();
        
        assertThat(lottoCount).isEqualTo(8);
    }
    
    @DisplayName("구입 금액이 1,000원 단위가 아니면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {999, 1001, 1500, 2500})
    void 구입_금액이_천원_단위가_아니면_예외가_발생한다(int amount) {
        assertThatThrownBy(() -> new PurchaseAmount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
    
    @DisplayName("구입 금액이 0원 이하이면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {0, -1000, -5000})
    void 구입_금액이_0원_이하이면_예외가_발생한다(int amount) {
        assertThatThrownBy(() -> new PurchaseAmount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
    
    @Test
    @DisplayName("올바른 구입 금액으로 객체를 생성한다")
    void 올바른_구입_금액으로_객체를_생성한다() {
        assertThat(new PurchaseAmount(1000).getLottoCount()).isEqualTo(1);
        assertThat(new PurchaseAmount(5000).getLottoCount()).isEqualTo(5);
        assertThat(new PurchaseAmount(14000).getLottoCount()).isEqualTo(14);
    }
}