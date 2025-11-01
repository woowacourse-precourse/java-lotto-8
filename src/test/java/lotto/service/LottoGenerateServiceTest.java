package lotto.service;

import lotto.domain.LottoBundle;
import lotto.domain.generator.NumberGenerator;
import lotto.domain.generator.RandomNumberGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

public class LottoGenerateServiceTest {
    private final int GENERATOR_COUNT = 10;

    private final LottoGenerateService lottoGenerateService = new LottoGenerateService(new RandomNumberGenerator());

    @Test
    @DisplayName("요청한 개수만큼 로또가 생성된다.")
    void lotto_generateCountIsN_returnsN() {
        // given / when
        LottoBundle bundle = lottoGenerateService.generateLottoBundle(GENERATOR_COUNT);
        // then
        assertThat(bundle.getLottoBundle())
                .hasSize(GENERATOR_COUNT);
    }
}
