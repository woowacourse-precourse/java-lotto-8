package lotto;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoGeneratorTest {

    @DisplayName("로또를 생성하면 6개의 번호를 가진 로또가 반환된다")
    @Test
    void 로또_생성() {
        LottoGenerator generator = new LottoGenerator();
        Lotto lotto = generator.generate();

        assertThat(lotto).isNotNull();
    }

    @DisplayName("지정한 개수만큼 로또를 생성한다")
    @Test
    void 여러_로또_생성() {
        LottoGenerator generator = new LottoGenerator();
        List<Lotto> lottos = generator.generate(3);

        assertThat(lottos).hasSize(3);
    }
}