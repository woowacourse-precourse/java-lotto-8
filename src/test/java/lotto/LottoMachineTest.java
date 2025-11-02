package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoMachineTest {

    @DisplayName("랜덤으로 6자리 로또번호를 생성한다")
    @Test
    void 랜덤으로_6자리_로또번호를_생성한다() {
        LottoMachine machine = new LottoMachine(5);

        List<Lotto> lottos = machine.getLottos();

        assertThat(lottos).hasSize(5);
    }

    @DisplayName("생성된 로또가 null이 아니다.")
    @Test
    void 생성된_로또는_null이_아니다() {
        LottoMachine machine = new LottoMachine(3);

        List<Lotto> lottos = machine.getLottos();

        assertThat(lottos).allMatch(lotto -> lotto != null);
    }

    @DisplayName("로또 개수가 0이면 빈 리스트를 반환한다.")
    @Test
    void 로또_개수가_0이면_빈_리스트를_반환한다() {
        LottoMachine machine = new LottoMachine(0);

        List<Lotto> lottos = machine.getLottos();

        assertThat(lottos).isEmpty();
    }
}