package lotto.service;

import lotto.Lotto;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoServiceTest {
    private final LottoService lottoService = new LottoService();

    @Test
    void 구입_금액에_따라_로또_개수를_계산한다() {
        assertThat(lottoService.calculateLottoCount(1000)).isEqualTo(1);
        assertThat(lottoService.calculateLottoCount(5000)).isEqualTo(5);
        assertThat(lottoService.calculateLottoCount(10000)).isEqualTo(10);
    }

    @Test
    void 요청한_개수만큼_로또를_생성한다() {
        List<Lotto> lottos = lottoService.generateLottos(5);
        
        assertThat(lottos).hasSize(5);
    }

    @Test
    void 생성된_로또는_모두_유효한_형태이다() {
        List<Lotto> lottos = lottoService.generateLottos(3);
        
        for (Lotto lotto : lottos) {
            assertThat(lotto.getNumbers()).hasSize(6);
            for (Integer number : lotto.getNumbers()) {
                assertThat(number).isBetween(1, 45);
            }
        }
    }

    @Test
    void 생성된_로또는_중복되지_않는다() {
        List<Lotto> lottos = lottoService.generateLottos(10);
        
        for (Lotto lotto : lottos) {
            assertThat(lotto.getNumbers().stream().distinct().count()).isEqualTo(6);
        }
    }
}
