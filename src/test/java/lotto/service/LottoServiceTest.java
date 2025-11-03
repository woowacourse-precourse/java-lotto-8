package lotto.service;

import lotto.domain.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class LottoServiceTest {

    private final LottoService service = new LottoService();

    @Test
    @DisplayName("purchase는 Money 티켓 수만큼 Lotto 객체를 생성한다")
    void purchase_size() {
        Money money = new Money(5000);
        Lottos lottos = service.purchase(money);
        assertThat(lottos.size()).isEqualTo(5);
    }

    @Test
    @DisplayName("evaluate는 Lottos에 위임된 결과를 반환한다")
    void evaluate_delegation() {
        Lottos lottos = new Lottos(java.util.List.of(
                new Lotto(java.util.List.of(1,2,3,4,5,6)),
                new Lotto(java.util.List.of(1,2,3,4,5,7))
        ));
        WinningNumbers winning = new WinningNumbers(java.util.List.of(1,2,3,4,5,6), 7);

        Result result = service.evaluate(lottos, winning);

        assertThat(result.getCount(Rank.FIRST)).isEqualTo(1);
        assertThat(result.getCount(Rank.SECOND)).isEqualTo(1);
    }
}