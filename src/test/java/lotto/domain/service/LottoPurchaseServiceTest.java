package lotto.domain.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.domain.model.Lotto;
import lotto.domain.model.LottoPurchaseAmount;
import lotto.domain.model.LottoTickets;
import lotto.util.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoPurchaseServiceTest {

    // stub: 항상 같은 숫자 로또를 반환하는 생성기
    static class FixedLottoGenerator extends LottoGenerator {
        @Override
        public Lotto generate() {
            return new Lotto(List.of(1, 2, 3, 4, 5, 6));
        }
    }

    @DisplayName("올바른 금액 / 1000 만큼 로또가 발행")
    @Test
    void purchase_success() {
        LottoGenerator generator = new FixedLottoGenerator();
        LottoPurchaseService service = new LottoPurchaseService(generator);

        LottoTickets tickets = service.purchase(new LottoPurchaseAmount(5000));

        assertThat(tickets.size()).isEqualTo(5);
        assertThat(tickets.getTickets())
                .allMatch(lotto -> lotto.getNumbers().equals(List.of(1, 2, 3, 4, 5, 6)));
    }

    @DisplayName("구입 금액이 1000원 미만이면 예외 발생")
    @Test
    void purchase_lessThanMinimum() {
        LottoPurchaseService service = new LottoPurchaseService(new FixedLottoGenerator());

        assertThatThrownBy(() -> service.purchase(new LottoPurchaseAmount(500)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_PURCHASE_MINIMUM.getMessage());
    }

    @DisplayName("구입 금액이 1000원 단위가 아니라면 예외 발생")
    @Test
    void purchase_notDivisibleByUnit() {
        LottoPurchaseService service = new LottoPurchaseService(new FixedLottoGenerator());

        assertThatThrownBy(() -> service.purchase(new LottoPurchaseAmount(3500)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_PURCHASE_UNIT.getMessage());
    }
}
