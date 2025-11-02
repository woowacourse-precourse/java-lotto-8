package lotto;

import lotto.service.LottoIssueService;
import lotto.service.LottoIssueServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoIssueServiceTest {

    @DisplayName("로또를 발행한다.")
    @Test
    void 로또를_발행한다() {
        Payment payment = new Payment(3000);
        LottoIssueService service = new LottoIssueServiceImpl();
        
        List<Lotto> lottos = service.issueLottos(payment);
        
        assertThat(lottos).hasSize(3);
    }

    @DisplayName("구입 금액으로 로또 발행 개수를 계산한다.")
    @Test
    void 구입_금액으로_로또_발행_개수를_계산한다() {
        Payment payment = new Payment(20000);
        LottoIssueService service = new LottoIssueServiceImpl();
        
        int count = service.calculateLottoCount(payment);
        
        assertThat(count).isEqualTo(20);
    }
}
