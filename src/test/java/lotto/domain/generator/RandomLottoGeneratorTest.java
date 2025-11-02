package lotto.domain.generator;

import lotto.domain.Lotto;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RandomLottoGeneratorTest {
    @Test
    void 지정한_개수만큼_로또를_생성한다() {
        RandomLottoGenerator generator = new RandomLottoGenerator();
        List<Lotto> lottos = generator.generate(3);

        assertThat(lottos).hasSize(3);
    }
}