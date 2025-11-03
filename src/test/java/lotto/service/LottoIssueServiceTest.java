package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.domain.LottoTicket;
import lotto.domain.Money;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LottoIssueServiceTest {

    private final LottoIssueService lottoIssueService = new LottoIssueService();

    @DisplayName("금액에 맞는 개수로 로또 티켓을 발행한다")
    @ParameterizedTest
    @CsvSource({
            "1000, 1",
            "5000, 5",
            "8000, 8"
    })
    void 로또_티켓_발행(int amount, int expectedCount) {
        Money money = new Money(amount);

        LottoTicket ticket = lottoIssueService.issueLottoTicket(money);

        assertThat(ticket.getLottoCount()).isEqualTo(expectedCount);
    }

    @DisplayName("발행된 로또는 6개의 번호를 가진다")
    @Test
    void 발행된_로또_번호_개수() {
        Money money = new Money(1000);

        LottoTicket ticket = lottoIssueService.issueLottoTicket(money);

        assertThat(ticket.getLottos().get(0).getNumbers()).hasSize(6);
    }
}