package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.generator.RandomLottoGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoMachineTest {

    @Test
    @DisplayName("LottoMachine은 금액에 맞는 개수만큼 로또를 발행한다")
    void shouldIssueCorrectNumberOfLottos_whenMoneyIsProvided() {
        // given
        LottoMachine machine = new LottoMachine(new RandomLottoGenerator());
        Money money = new Money(15_000);

        // when
        PurchasedLottos purchasedLottos = machine.issue(money);

        // then
        assertThat(purchasedLottos.size()).isEqualTo(15);
    }
}
