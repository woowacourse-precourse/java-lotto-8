package lotto.service;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

public class LottoGenerateServiceTest {
    private final LottoGenerateService lottoGenerateService = new LottoGenerateService();

    @Test
    void 로또_생성_개수만큼_로또가_만들어져야_한다() {
        int generateAmount = 2;
        Assertions.assertThat(lottoGenerateService.generateLottos(generateAmount))
                .hasSize(generateAmount);
    }
}
