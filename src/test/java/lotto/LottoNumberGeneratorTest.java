package lotto;

import lotto.domain.LottoNumberGenerator;
import lotto.domain.Lotto;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoNumberGeneratorTest {

    @Test
    void 여러_장_로또_생성_테스트() {
        int count = 5;
        List<Lotto> lottos = LottoNumberGenerator.generateLottos(count);

        // 로또 장 수 확인
        assertThat(lottos).hasSize(count);

        // 각 로또 번호 검증
        for (Lotto lotto : lottos) {
            List<Integer> numbers = lotto.getNumbers();
            assertThat(numbers).hasSize(6);
            assertThat(numbers).doesNotHaveDuplicates();
            assertThat(numbers).allMatch(n -> n >= 1 && n <= 45);
        }
    }
}
