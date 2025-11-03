package lotto.domain.model;

import lotto.constants.ErrorMessages;
import lotto.domain.model.support.TicketSupplier;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

public class TicketsTest {

    @DisplayName("전달 리스트를 방어적 복사하고 불변 뷰로 노출")
    @Test
    void of_whenGivenList_theHoldsUnmodifiableCopy() {
        // given
        Lotto a = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto b = new Lotto(List.of(7, 8, 9, 10, 11, 12));

        // when
        Tickets tickets = Tickets.from(List.of(a,b));

        // then
        assertThat(tickets.getTicketsSize()).isEqualTo(2);
        assertThatThrownBy(() -> tickets.asList().add(a))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @DisplayName("주입된 Supplier로 지정 개수만큼 로또를 발행")
    @Test
    void generate_whenUsingSupplier_thenGenerateGivenCount() {
        // given
        TicketSupplier fixed = () -> new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when
        Tickets tickets = Tickets.generate(3, fixed);

        // then
        assertThat(tickets.getTicketsSize()).isEqualTo(3);
    }

    @DisplayName("생성 개수가 음수면 IllegalArgumentException을 던진다")
    @Test
    void generate_whenNegativeCount_thenThrowsIllegalArgumentException() {
        // given
        TicketSupplier fixed = () -> new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThatThrownBy(() -> Tickets.generate(-1, fixed))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.COUNT_NEGATIVE);
    }

    @DisplayName("supplier가 null이면 IllegalArgumentException을 던진다")
    @Test
    void generate_whenSupplierNull_thenThrowsIllegalArgumentException() {
        // when & then
        assertThatThrownBy(() -> Tickets.generate(1, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.SUPPLIER_NULL);
    }
}
