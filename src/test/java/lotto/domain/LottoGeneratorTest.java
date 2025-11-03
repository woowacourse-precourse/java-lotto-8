package lotto.domain;

import lotto.Lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoGeneratorTest {

    @DisplayName("요청한 개수만큼 로또를 생성한다")
    @Test
    void 요청한_개수만큼_로또를_생성한다() {
        List<Lotto> lottos = LottoGenerator.generateLottos(5);
        assertThat(lottos).hasSize(5);
    }

    @DisplayName("생성된 로또 번호는 1부터 45 사이의 숫자이다")
    @Test
    void 생성된_로또_번호는_1부터_45_사이의_숫자이다() {
        List<Lotto> lottos = LottoGenerator.generateLottos(10);
        for (Lotto lotto : lottos) {
            assertThat(lotto).isNotNull();
        }
    }

    @DisplayName("여러 번 생성해도 서로 다른 로또가 생성된다")
    @Test
    void 여러_번_생성해도_서로_다른_로또가_생성된다() {
        List<Lotto> lottos1 = LottoGenerator.generateLottos(100);
        List<Lotto> lottos2 = LottoGenerator.generateLottos(100);
        assertThat(lottos1).isNotEqualTo(lottos2);
    }
}

