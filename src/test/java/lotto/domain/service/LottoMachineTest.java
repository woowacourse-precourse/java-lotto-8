package lotto.domain.service;

import lotto.domain.generator.FixedNumberGenerator;
import lotto.domain.ticket.Lotto;
import lotto.domain.ticket.Lottos;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoMachineTest {

    @Test
    @DisplayName("금액이 1,000원 단위가 아니면 예외 발생")
    void invalidAmount() {
        LottoMachine machine = new LottoMachine(new FixedNumberGenerator(List.of(1, 2, 3, 4, 5, 6)));
        assertThatIllegalArgumentException()
                .isThrownBy(() -> machine.purchase(1500))
                .withMessageContaining("1,000원 단위");
    }

    @Test
    @DisplayName("정상 금액 입력 시 구매 수량만큼 로또가 생성된다")
    void validPurchase() {
        LottoMachine machine = new LottoMachine(new FixedNumberGenerator(List.of(1, 2, 3, 4, 5, 6)));

        Lottos lottos = machine.purchase(3000);

        assertThat(lottos.size()).isEqualTo(3);
        assertThat(lottos.tickets())
                .allSatisfy(lotto ->
                        assertThat(lotto.getNumbers()).isEqualTo(List.of(1, 2, 3, 4, 5, 6))
                );
    }

    @Test
    @DisplayName("로또 발행 시 generator.generate()를 사용한다")
    void generatorIsUsed() {
        FixedNumberGenerator generator = new FixedNumberGenerator(List.of(7, 8, 9, 10, 11, 12));
        LottoMachine machine = new LottoMachine(generator);
        Lotto lotto = machine.purchase(1000).tickets().get(0);

        assertThat(lotto.getNumbers()).containsExactly(7, 8, 9, 10, 11, 12);
    }
}
