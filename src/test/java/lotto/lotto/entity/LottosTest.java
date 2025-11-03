package lotto.lotto.entity;

import java.util.List;
import lotto.lotto.response.AnswerResponse;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class LottosTest {
    static final Lotto A = new Lotto(List.of(1, 2, 3, 4, 5, 6));

    @Test
    void 로또_발행() {
        // given
        Money money = Money.of(2000L);
        LottoPurchaseResult predict = LottoPurchaseResult.of(List.of(A, A));

        // when
        Lottos lottos = Lottos.purchase(money, () -> List.of(1, 2, 3, 4, 5, 6));
        LottoPurchaseResult value = lottos.purchaseResult();

        // then
        Assertions.assertThat(value).isEqualTo(predict);
    }

    @Test
    void 당첨금_계산() {
        // given
        Money money = Money.of(2000L);
        Money predict = Money.of(LottoResult.FIRST.getPrize().multiply(2));

        // when
        Lottos lottos = Lottos.purchase(money, () -> List.of(1, 2, 3, 4, 5, 6));
        List<LottoResult> lottoResults = lottos.winningResults(new AnswerResponse(List.of(1, 2, 3, 4, 5, 6), 7));
        Money value = LottoWinningDetails.of(lottoResults).calculateProfit();

        // then
        Assertions.assertThat(value).isEqualTo(predict);
    }
}