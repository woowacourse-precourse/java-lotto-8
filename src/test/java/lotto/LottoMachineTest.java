package lotto;

import lotto.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import static org.assertj.core.api.Assertions.assertThat;

class LottoMachineTest {

    private LottoMachine lottoMachine;
    private Supplier<List<Integer>> fixedGenerator;

    @BeforeEach
    void setUp() {
        fixedGenerator = () -> List.of(1, 2, 3, 4, 5, 6);
        lottoMachine = new LottoMachine(fixedGenerator);
    }

    @Test
    void 구매금액만큼_정확한_개수의_로또를_발행한다() {
        // given
        int money = 3000;

        // when
        List<Lotto> lottos = lottoMachine.purchaseLottos(money);

        // then
        assertThat(lottos).hasSize(3);
    }

    @Test
    void 발행된_로또가_주입된_번호로_생성된다() {
        // given
        int money = 1000;

        // when
        List<Lotto> lottos = lottoMachine.purchaseLottos(money);

        // then
        assertThat(lottos.get(0).getNumbers()).isEqualTo(List.of(1, 2, 3, 4, 5, 6));
    }

    @Test
    void 당첨_결과를_정확히_계산한다_5등_1개() {
        // given
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 10, 11, 12), 13);

        List<Lotto> userLottos = List.of(
                new Lotto(List.of(1, 2, 3, 20, 21, 22))
        );

        // when
        LottoResult result = lottoMachine.calculateResult(userLottos, winningLotto);

        // then
        Map<Rank, Integer> statistics = result.getStatistics();
        assertThat(statistics.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(statistics.get(Rank.FOURTH)).isEqualTo(0);
    }

    @Test
    void 당첨_결과를_정확히_계산한다_2등과_3등_구분() {
        // given
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);

        List<Lotto> userLottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                new Lotto(List.of(1, 2, 3, 4, 5, 8))
        );

        // when
        LottoResult result = lottoMachine.calculateResult(userLottos, winningLotto);

        // then
        Map<Rank, Integer> statistics = result.getStatistics();
        assertThat(statistics.get(Rank.SECOND)).isEqualTo(1);
        assertThat(statistics.get(Rank.THIRD)).isEqualTo(1);
    }

    @Test
    void 당첨_결과를_정확히_계산한다_꽝() {
        // given
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);

        List<Lotto> userLottos = List.of(
                new Lotto(List.of(1, 2, 10, 11, 12, 13))
        );

        // when
        LottoResult result = lottoMachine.calculateResult(userLottos, winningLotto);

        // then
        Map<Rank, Integer> statistics = result.getStatistics();
        assertThat(statistics.get(Rank.FIFTH)).isEqualTo(0);
    }
}