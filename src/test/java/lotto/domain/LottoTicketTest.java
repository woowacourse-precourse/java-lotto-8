package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoTicketTest {

    @DisplayName("로또 티켓 정상 생성한다")
    @Test
    void 로또_티켓_정상_생성() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12))
        );

        assertThatCode(() -> LottoTicket.of(lottos))
                .doesNotThrowAnyException();
    }

    @DisplayName("로또 1개로 로또 티켓 생성한다")
    @Test
    void 로또_1개로_티켓_생성() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6))
        );

        assertThatCode(() -> LottoTicket.of(lottos))
                .doesNotThrowAnyException();
    }

    @DisplayName("빈 리스트로 로또 티켓 생성시 예외 발생한다")
    @Test
    void 빈_리스트_예외() {
        assertThatThrownBy(() -> LottoTicket.of(List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}