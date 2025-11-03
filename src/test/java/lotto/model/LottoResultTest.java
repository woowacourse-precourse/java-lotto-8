package lotto.model;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.*;

class LottoResultTest {

    @Test
    void 수익률을_정확히_계산한다() {
        WinningLotto winning = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        List<Lotto> lottos = List.of(
                Lotto.from(List.of(1, 2, 3, 4, 5, 6)), // 1등
                Lotto.from(List.of(1, 2, 3, 4, 5, 7)), // 2등
                Lotto.from(List.of(1, 2, 3, 4, 5, 8))  // 3등
        );

        LottoResult result = new LottoResult(lottos, winning, 3000);
        double rate = result.getProfitRate();

        // 1등 2B + 2등 30M + 3등 1.5M = 2,031,500,000
        assertThat(rate).isEqualTo((2_031_500_000.0 / 3000) * 100);
    }
}
