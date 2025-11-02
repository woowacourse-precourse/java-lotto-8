package lotto.domain;

import static lotto.domain.Lottos.LOTTO_PRICE;
import static lotto.domain.Lottos.buy;
import static lotto.global.ValidateMessage.INVALID_LOTTO_AMOUNT;
import static lotto.global.ValidateMessage.INVALID_LOTTO_AMOUNT_MINIMUM;
import static lotto.global.ValidateMessage.INVALID_LOTTO_COUNT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottosTest {


    @DisplayName("구입하는 로또 개수가 0개 이하이면 예외가 발생한다.")
    @Test
    void validate() throws Exception {
        // expect
        assertThatThrownBy(() -> buy(0, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(INVALID_LOTTO_COUNT.toString());
    }

    @DisplayName("구입하는 로또 금액이 0원 이하이면 예외가 발생한다.")
    @Test
    void validateAmount() throws Exception {
        // expect
        assertThatThrownBy(() -> buy(-5, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(INVALID_LOTTO_AMOUNT_MINIMUM.toString());
    }

    @DisplayName("구입하는 로또 금액이 1000원 단위가 아니면 예외가 발생한다.")
    @Test
    void validateAmountNotShared() throws Exception {
        // expect
        assertThatThrownBy(() -> buy(1500, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(INVALID_LOTTO_AMOUNT.toString());
    }

    @DisplayName("금액만큼 로또를 구입한다.")
    @Test
    void buyLottos() throws Exception {
        // given
        int amount = 3000;
        NumberGenerator generator = () -> List.of(1, 2, 3, 4, 5, 6);

        // when
        Lottos lottos = buy(amount, generator);

        // then
        assertThat(lottos.getLottos().size()).isEqualTo(amount / LOTTO_PRICE);
    }

    @DisplayName("당첨 통계와 수익률을 계산한다.")
    @Test
    void calculate() throws Exception {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = WinningLotto.of(lotto, 7);

        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 10, 11, 12));
        Lotto lotto2 = new Lotto(List.of(1, 2, 3, 4, 11, 12));
        Lotto lotto3 = new Lotto(List.of(1, 2, 3, 4, 5, 7));

        Lottos lottos = Lottos.of(List.of(lotto1, lotto2, lotto3));

        // when
        LottoResult result = lottos.calculateResult(winningLotto);
        Map<Rank, Integer> winningCounts = result.winningCounts();
        double returnRate = (5000.0 + 50000.0 + 30000000.0) / 3000.0 * 100.0;

        // then
        assertThat(winningCounts.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(winningCounts.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(winningCounts.get(Rank.SECOND)).isEqualTo(1);
        assertThat(returnRate).isEqualTo(result.totalReturnRate());
    }


}
