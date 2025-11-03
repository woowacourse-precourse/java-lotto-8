package lotto.service;

import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class IssueServiceTest {
    private IssueService issueService;

    @BeforeEach
    void setIssueService() {
        issueService = new IssueService();
    }

    @DisplayName("로또를 구입금액에 따른 수량만큼 정상 발행한다")
    @ParameterizedTest
    @ValueSource(ints = {1000, 10000})
    void 로또를_구입금액에_따른_수량만큼_발행한다(int amountValue) {
        PurchaseAmount amount = PurchaseAmount.of(amountValue);

        Lottos lottos = issueService.issueByAmount(amount);

        Assertions.assertThat(lottos.getLottoCount())
                .isEqualTo(amountValue / 1000);
    }

}
