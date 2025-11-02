package lotto.service;

import lotto.domain.LottoTickets;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

public class LottoGenerateServiceTest {
    private final int GENERATOR_COUNT = 10;

    private final LottoGenerateService lottoGenerateService = new LottoGenerateService();

    @Test
    @DisplayName("요청한 개수만큼 로또가 생성된다.")
    void lotto_generateCountIsN_returnsN() {
        // given / when
        LottoTickets tickets = lottoGenerateService.fromRandom(GENERATOR_COUNT);
        // then
        assertThat(tickets.getTickets())
                .hasSize(GENERATOR_COUNT);
    }
}
