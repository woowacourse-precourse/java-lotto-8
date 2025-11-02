package domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class LottoResultTest {

    @Test
    void 로또_결과에_추가_테스트_당첨시() {
        // given
        LottoResult result = new LottoResult();

        // when
        result.add(LottoRank.SIX);

        // then
        assertThat(result.yield(LottoRank.SIX.getWinnings())).isEqualTo(100.0d);
    }

    @Test
    void 로또_결과에_추가_테스트_여러개_당첨시() {
        // given
        LottoResult result = new LottoResult();

        // when
        result.add(LottoRank.THREE);
        result.add(LottoRank.FOUR);

        // then
        assertThat(result.yield(1000000)).isEqualTo(5.5d);
    }

    @Test
    void 로또_결과에_추가_테스트_미당첨시() {
        // given
        LottoResult result = new LottoResult();

        // when  // then
        assertThat(result.yield(1000)).isEqualTo(0.0d);
    }
}
