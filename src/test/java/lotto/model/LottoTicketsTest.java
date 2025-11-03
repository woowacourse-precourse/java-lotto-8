package lotto.model;

import lotto.error.ErrorMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoTicketsTest {

    @Test
    @DisplayName("정상 생성: 로또 리스트가 비어 있지 않으면 성공적으로 생성된다")
    void create_success() {
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(7, 8, 9, 10, 11, 12));

        LottoTickets tickets = new LottoTickets(List.of(lotto1, lotto2));

        assertThat(tickets.asList()).hasSize(2);
        assertThat(tickets.size()).isEqualTo(2);
    }

    @Test
    @DisplayName("빈 리스트로 생성 시 예외 발생")
    void empty_list_throws_exception() {
        assertThatThrownBy(() -> new LottoTickets(Collections.emptyList()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessage(ErrorMessages.EMPTY_LOTTO_TICKET_LIST);
    }

    @Test
    @SuppressWarnings("DataFlowIssue")
    @DisplayName("null 리스트로 생성 시 예외 발생")
    void null_list_throws_exception() {
        assertThatThrownBy(() -> new LottoTickets(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessage(ErrorMessages.EMPTY_LOTTO_TICKET_LIST);
    }

    @Test
    @DisplayName("asList()는 불변 리스트를 반환한다")
    void asList_returns_unmodifiable_list() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoTickets tickets = new LottoTickets(List.of(lotto));

        assertThatThrownBy(() -> tickets.asList().add(new Lotto(List.of(7, 8, 9, 10, 11, 12))))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("size()는 티켓 개수를 정확히 반환한다")
    void size_returns_ticket_count() {
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(7, 8, 9, 10, 11, 12));
        Lotto lotto3 = new Lotto(List.of(13, 14, 15, 16, 17, 18));

        LottoTickets tickets = new LottoTickets(List.of(lotto1, lotto2, lotto3));

        assertThat(tickets.size()).isEqualTo(3);
    }
}
