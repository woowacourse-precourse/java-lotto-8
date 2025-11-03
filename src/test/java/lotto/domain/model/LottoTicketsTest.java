package lotto.domain.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.util.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoTicketsTest {

    @DisplayName("올바른 Lotto 리스트로 LottoTickets 를 생성하면 정상적으로 저장된다")
    @Test
    void createLottoTickets_success() {
        List<Lotto> lottoList = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(10, 11, 12, 13, 14, 15))
        );

        LottoTickets lottoTickets = new LottoTickets(lottoList);

        assertThat(lottoTickets.getTickets()).hasSize(2);
        assertThat(lottoTickets.size()).isEqualTo(2);
    }

    @DisplayName("tickets가 null이면 예외가 발생한다")
    @Test
    void createLottoTickets_nullInput() {
        assertThatThrownBy(() -> new LottoTickets(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.LOTTO_TICKETS_EMPTY.getMessage());
    }

    @DisplayName("tickets 리스트가 비어 있으면 예외가 발생한다")
    @Test
    void createLottoTickets_emptyList() {
        assertThatThrownBy(() -> new LottoTickets(List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.LOTTO_TICKETS_EMPTY.getMessage());
    }
}
