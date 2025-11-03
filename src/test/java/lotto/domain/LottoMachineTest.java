package lotto.domain;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

class LottoMachineTest {

    private final LottoMachine lottoMachine = new LottoMachine();

    @DisplayName("구입 금액에 해당하는 만큼 로또를 발행한다.")
    @Test
    void issueLottosByAmount() {
        // given
        int purchaseAmount = 8000;

        // when
        List<Lotto> lottos = lottoMachine.issueLottos(purchaseAmount);

        // then
        assertThat(lottos).isNotNull();
        assertThat(lottos.size()).isEqualTo(8);
    }

    @DisplayName("발행된 로또 번호는 오름차순으로 정렬되어 있다.")
    @RepeatedTest(5) // 랜덤 로직이므로 여러 번 테스트
    void issuedLottosAreSorted() {
        // given
        int purchaseAmount = 1000; // 1개만 발행

        // when
        List<Lotto> lottos = lottoMachine.issueLottos(purchaseAmount);
        Lotto issuedLotto = lottos.get(0);

        // then
        List<Integer> numbers = issuedLotto.getNumbers();
        assertThat(numbers).isSorted();
    }

    @DisplayName("구입 금액이 0원일 경우 빈 리스트를 반환한다.")
    @Test
    void issueLottosWithZeroAmount() {
        // given
        int purchaseAmount = 0;

        // when
        List<Lotto> lottos = lottoMachine.issueLottos(purchaseAmount);

        // then
        assertThat(lottos).isNotNull();
        assertThat(lottos.isEmpty()).isTrue();
    }
}