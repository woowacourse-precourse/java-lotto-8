package lotto.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class PurchaseInfoTest {
    @Test
    void 구입_금액이_로또_1장의_가격보다_적은_경우_예외_발생() {
        assertThatThrownBy(() -> new PurchaseInfo(990))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 구입_금액이_로또_가격으로_나눠떨어지지_않는_경우_예외_발생() {
        assertThatThrownBy(() -> new PurchaseInfo(12001))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 구입_금액에_따른_로또_개수_유효성_검증() {
        assertSimpleTest(() -> {
            PurchaseInfo purchaseInfo = new PurchaseInfo(3000);
            assertThat(purchaseInfo.getTicketCount()).isEqualTo(3);
        });
    }
}
