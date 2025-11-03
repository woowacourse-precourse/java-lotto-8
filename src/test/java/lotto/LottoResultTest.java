package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    @DisplayName("3개 일치하면 5등이다.")
    @Test
    void 세개_일치하면_5등이다() {
        LottoResult result = LottoResult.findResult(3, false);

        assertThat(result).isEqualTo(LottoResult.FIFTH);
        assertThat(result.getPrize()).isEqualTo(5_000);
    }

    @DisplayName("4개 일치하면 4등이다.")
    @Test
    void 네개_일치하면_4등이다() {
        LottoResult result = LottoResult.findResult(4, false);

        assertThat(result).isEqualTo(LottoResult.FOURTH);
        assertThat(result.getPrize()).isEqualTo(50_000);
    }

    @DisplayName("5개 일치하면 3등이다.")
    @Test
    void 다섯개_일치하면_3등이다() {
        LottoResult result = LottoResult.findResult(5, false);

        assertThat(result).isEqualTo(LottoResult.THIRD);
        assertThat(result.getPrize()).isEqualTo(1_500_000);
    }

    @DisplayName("5개 일치하고 보너스 번호가 일치하면 2등이다.")
    @Test
    void 다섯개_일치하고_보너스_일치하면_2등이다() {
        LottoResult result = LottoResult.findResult(5, true);

        assertThat(result).isEqualTo(LottoResult.SECOND);
        assertThat(result.getPrize()).isEqualTo(30_000_000);
    }

    @DisplayName("6개 일치하면 1등이다.")
    @Test
    void 여섯개_일치하면_1등이다() {
        LottoResult result = LottoResult.findResult(6, false);

        assertThat(result).isEqualTo(LottoResult.FIRST);
        assertThat(result.getPrize()).isEqualTo(2_000_000_000);
    }

    @DisplayName("2개 이하 일치하면 당첨되지 않는다.")
    @Test
    void 두개_이하_일치하면_당첨되지_않는다() {
        LottoResult result = LottoResult.findResult(2, false);

        assertThat(result).isNull();
    }

    @DisplayName("일치 개수가 0개이면 당첨되지 않는다.")
    @Test
    void 일치_개수가_0개이면_당첨되지_않는다() {
        LottoResult result = LottoResult.findResult(0, false);

        assertThat(result).isNull();
    }
}
