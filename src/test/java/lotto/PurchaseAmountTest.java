package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


class PurchaseAmountTest {

    @DisplayName("금액이 1,000원 단위로 나누어떨어지는지 검증에 실패한다")
    @Test
    void 금액이_1000원_단위로_나누어떨어지는지_검증에_실패한다() {
        assertThatThrownBy(() -> new PurchaseAmount(2100))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("금액이 0원이면 예외가 발생한다.")
    @Test
    void 금액이_0원이면_예외가_발생한다() {
        assertThatThrownBy(() -> new PurchaseAmount(0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("금액이 음수이면 예외가 발생한다.")
    @Test
    void 금액이_음수이면_예외가_발생한다() {
        assertThatThrownBy(() -> new PurchaseAmount(-1000))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("금액이 정상적으로 생성된다.")
    @Test
    void 금액이_정상적으로_생성된다() {
        assertThatCode(() -> new PurchaseAmount(2000))
                .doesNotThrowAnyException();
    }

    @DisplayName("로또의 갯수를 반환한다.")
    @Test
    void 로또의_갯수를_반환한다() {
        // given
        PurchaseAmount purchaseAmount= new PurchaseAmount(3000);

        // when & then
        assertThat(purchaseAmount.getLottoCount()).isEqualTo(3);
    }

    @DisplayName("수익률을 소수점 둘째 자리에서 반올림하여 계산한다")
    @Test
    void 수익률을_계산한다() {
        PurchaseAmount amount = new PurchaseAmount(14000);
        int totalPrize = 5000;

        double profitRate = amount.calculateProfitRate(totalPrize);

        assertThat(profitRate).isEqualTo(35.7);
    }
}