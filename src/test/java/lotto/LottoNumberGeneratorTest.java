package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.model.LottoNumberGenerator;
import org.junit.jupiter.api.Test;

class LottoNumberGeneratorTest {

    @Test
    void 로또_번호_생성_테스트() {
        assertThat(LottoNumberGenerator.generate())
                .hasSize(6)
                .doesNotHaveDuplicates()
                .allSatisfy(number -> assertThat(number).isBetween(1, 45));
    }
}
