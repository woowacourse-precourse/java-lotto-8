package lotto;

import lotto.model.Lotto;
import lotto.model.LottoMachine;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoMachineTest {

    @DisplayName("구입 금액에 따라 올바른 개수의 로또가 생성된다.")
    @Test
    void 구입금액에_따라_로또개수_생성() {
        LottoMachine machine = new LottoMachine();
        List<Lotto> lottos = machine.createLottos(5000); // 5장 예상
        assertThat(lottos).hasSize(5);
    }

    @DisplayName("각 로또는 6개의 번호로 구성되어 있다.")
    @Test
    void 각_로또는_6개의_번호로_구성() {
        LottoMachine machine = new LottoMachine();
        List<Lotto> lottos = machine.createLottos(1000);
        Lotto lotto = lottos.get(0);

        assertThat(lotto.getNumbers()).hasSize(6);
    }

    @DisplayName("각 로또 번호는 1부터 45 사이의 숫자여야 한다.")
    @Test
    void 로또번호는_1부터_45_사이() {
        LottoMachine machine = new LottoMachine();
        List<Lotto> lottos = machine.createLottos(1000);
        Lotto lotto = lottos.get(0);

        assertThat(lotto.getNumbers()).allMatch(num -> num >= 1 && num <= 45);
    }

    @DisplayName("각 로또 번호는 중복되지 않아야 한다.")
    @Test
    void 로또번호는_중복되지_않는다() {
        LottoMachine machine = new LottoMachine();
        List<Lotto> lottos = machine.createLottos(1000);
        Lotto lotto = lottos.get(0);

        long distinctCount = lotto.getNumbers().stream().distinct().count();
        assertThat(distinctCount).isEqualTo(6);
    }

    @DisplayName("구입 금액이 0원이면 로또가 생성되지 않는다.")
    @Test
    void 구입금액이_0원이면_로또_생성_안됨() {
        LottoMachine machine = new LottoMachine();
        List<Lotto> lottos = machine.createLottos(0);
        assertThat(lottos).isEmpty();
    }

    @DisplayName("구입 금액이 1000원 단위가 아니면 남은 금액은 무시되고 발행 수만큼만 생성된다.")
    @Test
    void 구입금액이_1000원단위가_아니면_남은금액은_무시() {
        LottoMachine machine = new LottoMachine();
        List<Lotto> lottos = machine.createLottos(5500); // 5장만 발행
        assertThat(lottos).hasSize(5);
    }
}
