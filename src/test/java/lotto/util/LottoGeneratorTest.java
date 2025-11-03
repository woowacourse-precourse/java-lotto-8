package lotto.util;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.model.Lotto;
import org.junit.jupiter.api.Test;

public class LottoGeneratorTest {
    @Test
    void 구입_금액에_따른_로또_개수_생성() {
        List<Lotto> lottos = LottoGenerator.generate(5000);

        assertThat(lottos).hasSize(5);
    }

    @Test
    void 생성된_로또는_6개의_번호를_가짐() {
        List<Lotto> lottos = LottoGenerator.generate(1000);

        assertThat(lottos.get(0).getNumbers()).hasSize(6);
    }

    @Test
    void 생성된_로또_번호는_1부터_45_사이() {
        List<Lotto> lottos = LottoGenerator.generate(1000);
        List<Integer> numbers = lottos.get(0).getNumbers();

        assertThat(numbers).allMatch(num -> num >= 1 && num <= 45);
    }
}
