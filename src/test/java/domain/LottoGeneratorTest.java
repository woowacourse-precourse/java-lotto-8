package domain;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.*;

class LottoGeneratorTest {

    @Test
    void 로또_생성_테스트() {
        // given
        LottoGenerator generator = new LottoGenerator();
        int count = 5;

        // when
        Lottos lottos = generator.getLottos(count);

        // then
        assertThat(lottos.size()).isEqualTo(count);
    }

    @Test
    void 로또_번호_유효성_검증_테스트() {
        // given
        LottoGenerator generator = new LottoGenerator();
        int count = 5;
        List<Integer> list = IntStream.rangeClosed(1, 45).boxed().toList();

        // when
        Lottos lottos = generator.getLottos(count);

        // then
        for (Lotto lotto : lottos) {
            int cnt = 0;

            for (int n : list) {
                if (lotto.contains(n)) {
                    cnt++;
                }
            }

            assertThat(cnt).isEqualTo(6);
        }
    }
}
