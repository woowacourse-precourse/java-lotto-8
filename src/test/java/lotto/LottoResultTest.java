package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class LottoResultTest {

    @DisplayName("등수별 결과 누적이 정상적인지 확인한다.")
    @Test
    void 등수별_결과_누적이_정상적으로_된다() {
        LottoResult result = new LottoResult();
        result.addResult(Rank.FIFTH);
        result.addResult(Rank.FIFTH);
        result.addResult(Rank.THIRD);

        double rate = result.calculateProfitRate(5000); // 총 상금: 5,000*2 + 1,500,000 = 1,510,000
        assertThat(rate).isEqualTo(30200.0); // 1,510,000 / 5000 * 100 = 30200%
    }
}
