package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;

import lotto.service.LottoService;

// 비즈니스 로직 처리
public class LottoServiceTest {
    private final LottoService service = new LottoService();

    @Test
    void 금액이_1000이면_1개_구매() {
        assertThat(service.purchaseCountOf(1000)).isEqualTo(1);
    }

    @Test
    void 금액이_8000이면_8개_구매() {
        assertThat(service.purchaseCountOf(8000)).isEqualTo(8);
    }

    @Test
    void 금액이_0이면_예외() {
        assertThatThrownBy(() -> service.purchaseCountOf(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    void 금액이_음수면_예외() {
        assertThatThrownBy(() -> service.purchaseCountOf(-1000))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    void 금액이_1000단위가_아니면_예외() {
        assertThatThrownBy(() -> service.purchaseCountOf(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }
}
