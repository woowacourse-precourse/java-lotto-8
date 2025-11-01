package lotto.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.domain.generator.ManualNumberGenerator;
import lotto.domain.LottoBundle;
import lotto.domain.generator.NumberGenerator;
import lotto.domain.generator.RandomNumberGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

public class LottoGenerateServiceTest {
    private final NumberGenerator NUMBER_GENERATOR = new RandomNumberGenerator();
    private final LottoGenerateService LOTTO_GENERATOR_SERVICE = new LottoGenerateService(NUMBER_GENERATOR);
    private final int GENERATOR_COUNT = 10;

    @Test
    @DisplayName("요청한 개수만큼 로또가 생성된다.")
    void lotto_generateCountIsN_returnsN() {
        // given / when
        LottoBundle bundle = LOTTO_GENERATOR_SERVICE.generateLottos(GENERATOR_COUNT);
        // then
        assertThat(bundle.getLottoBundle())
                .hasSize(GENERATOR_COUNT);
    }
}
