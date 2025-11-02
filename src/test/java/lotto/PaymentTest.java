package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PaymentTest {

    @DisplayName("구입 금액을 정상적으로 생성한다.")
    @Test
    void 구입_금액을_정상적으로_생성한다() {
        Payment payment = new Payment(8000);
        assertThat(payment.getAmount()).isEqualTo(8000);
    }

    @DisplayName("1000원 단위가 아니면 예외가 발생한다.")
    @Test
    void 천원_단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> new Payment(8500))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("1000원 미만이면 예외가 발생한다.")
    @Test
    void 천원_미만이면_예외가_발생한다() {
        assertThatThrownBy(() -> new Payment(500))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("0원이면 예외가 발생한다.")
    @Test
    void 영원이면_예외가_발생한다() {
        assertThatThrownBy(() -> new Payment(0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("음수이면 예외가 발생한다.")
    @Test
    void 음수이면_예외가_발생한다() {
        assertThatThrownBy(() -> new Payment(-1000))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 구매 개수를 계산한다.")
    @Test
    void 로또_구매_개수를_계산한다() {
        Payment payment = new Payment(8000);
        assertThat(payment.getLottoCount()).isEqualTo(8);
    }
}

